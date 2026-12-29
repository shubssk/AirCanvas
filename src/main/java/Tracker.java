import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;

import java.util.ArrayList;
import java.util.List;

public class Tracker {
    private static final double MIN_AREA = 500;
    private final Scalar lower = new Scalar(40, 70, 70);   // green
    private final Scalar upper = new Scalar(80, 255, 255);
    private final Mat hsv = new Mat();
    private final Mat mask = new Mat();

    public Point find(Mat frame) {
        Imgproc.cvtColor(frame, hsv, Imgproc.COLOR_BGR2HSV);
        Core.inRange(hsv, lower, upper, mask);

        List<MatOfPoint> shapes = new ArrayList<>();
        Imgproc.findContours(mask, shapes, new Mat(),
                Imgproc.RETR_EXTERNAL, Imgproc.CHAIN_APPROX_SIMPLE);

        Point center = null;
        double biggestArea = MIN_AREA;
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
