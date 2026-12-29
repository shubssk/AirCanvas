import org.opencv.imgcodecs.Imgcodecs;
import nu.pattern.OpenCV;
import org.opencv.core.*;
import org.opencv.highgui.HighGui;
import org.opencv.imgproc.Imgproc;
import org.opencv.videoio.VideoCapture;

import java.util.ArrayList;
import java.util.List;

public class AirCanvas {
    static final String[] NAMES = {"BLUE", "RED", "YELLOW", "WHITE", "ERASER", "CLEAR"};
    static final Scalar[] COLORS = {   // Blue, Green, Red order
            new Scalar(255, 0, 0), new Scalar(0, 0, 255), new Scalar(0, 255, 255),
            new Scalar(255, 255, 255), new Scalar(0, 0, 0), new Scalar(80, 80, 80)
    };
    static final int BAR_HEIGHT = 60;

    public static void main(String[] args) {
        OpenCV.loadLocally();

        VideoCapture camera = new VideoCapture(0);
        if (!camera.isOpened()) {
            System.out.println("Camera not found");
            return;
        }

        Mat frame = new Mat();
        Mat hsv = new Mat();
        Mat mask = new Mat();
        Mat gray = new Mat();
        Mat canvas = null;
        Point previous = null;
        int selected = 0; // starts with blue

        while (camera.read(frame)) {
            Core.flip(frame, frame, 1);
            if (canvas == null) {
                canvas = Mat.zeros(frame.size(), frame.type());
            }
            int buttonWidth = frame.cols() / NAMES.length;

            Point center = findGreen(frame, hsv, mask);

            if (center != null && center.y < BAR_HEIGHT) {
                // the cap is on a button
                int i = Math.min((int) (center.x / buttonWidth), NAMES.length - 1);
                if (NAMES[i].equals("CLEAR")) {
                    canvas.setTo(new Scalar(0, 0, 0));
                } else {
                    selected = i;
                }
                previous = null;
            } else {
                if (center != null && previous != null) {
                    int thickness = NAMES[selected].equals("ERASER") ? 40 : 5;
                    Imgproc.line(canvas, previous, center, COLORS[selected], thickness);
                }
                previous = center;
            }

            // put the drawing on top of the video
            Imgproc.cvtColor(canvas, gray, Imgproc.COLOR_BGR2GRAY);
            canvas.copyTo(frame, gray);

            // draw the buttons
            for (int i = 0; i < NAMES.length; i++) {
                Point topLeft = new Point(i * buttonWidth, 0);
                Point bottomRight = new Point((i + 1) * buttonWidth, BAR_HEIGHT);
                Imgproc.rectangle(frame, topLeft, bottomRight, COLORS[i], -1);
                Imgproc.rectangle(frame, topLeft, bottomRight,
                        new Scalar(255, 255, 255), i == selected ? 4 : 1);
                Imgproc.putText(frame, NAMES[i], new Point(i * buttonWidth + 10, 37),
                        Imgproc.FONT_HERSHEY_SIMPLEX, 0.5, new Scalar(128, 128, 128), 2);
            }

            if (center != null) {
                Imgproc.circle(frame, center, 10, new Scalar(0, 255, 0), -1);
            }

            HighGui.imshow("Air Canvas", frame);
            int key = HighGui.waitKey(20);
            if (key == 'Q') break;
            if (key == 'S') {
                String name = "drawing_" + System.currentTimeMillis() + ".png";
                Imgcodecs.imwrite(name, canvas);
                System.out.println("Saved " + name);
            }
        }

        camera.release();
        HighGui.destroyAllWindows();
        System.exit(0);
    }

    // returns the centre of the biggest green object, or null if none
    static Point findGreen(Mat frame, Mat hsv, Mat mask) {
        Imgproc.cvtColor(frame, hsv, Imgproc.COLOR_BGR2HSV);
        Core.inRange(hsv, new Scalar(40, 70, 70), new Scalar(80, 255, 255), mask);

        List<MatOfPoint> shapes = new ArrayList<>();
        Imgproc.findContours(mask, shapes, new Mat(),
                Imgproc.RETR_EXTERNAL, Imgproc.CHAIN_APPROX_SIMPLE);

        Point center = null;
        double biggestArea = 500;
        for (MatOfPoint shape : shapes) {
            double area = Imgproc.contourArea(shape);
            if (area > biggestArea) {
                biggestArea = area;
                Rect box = Imgproc.boundingRect(shape);
                center = new Point(box.x + box.width / 2.0, box.y + box.height / 2.0);
            }
        }
        return center;
    }
}