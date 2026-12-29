import nu.pattern.OpenCV;
import org.opencv.core.Mat;
import org.opencv.core.Point;
import org.opencv.core.Scalar;
import org.opencv.highgui.HighGui;
import org.opencv.imgproc.Imgproc;

public class AirCanvas {
    private static final int LIFT_FRAMES = 8; // frames without the cap = pen lifted

    public static void main(String[] args) {
        OpenCV.loadLocally();

        Tracker tracker = new Tracker();
        Toolbar toolbar = new Toolbar();
        DrawingBoard board = new DrawingBoard();
        Mat frame = new Mat();
        int missing = 0;
        boolean waitForLift = false;

        try (Camera camera = new Camera(0)) {
            while (camera.read(frame)) {
                board.init(frame);
                Point center = tracker.find(frame);

                if (center == null) {
                    missing++;
                    if (missing == LIFT_FRAMES) {
                        toolbar.tool().finish(board);
                        waitForLift = false;
                    }
                } else {
                    missing = 0;
                    if (center.y < Toolbar.HEIGHT) {
                        toolbar.tool().reset();
                        toolbar.select(center, frame.cols(), board);
                        toolbar.tool().reset();
                        waitForLift = toolbar.tool().needsLift();
                    } else if (!waitForLift) {
                        toolbar.tool().move(center, board);
                    }
                }

                board.overlayOn(frame);
                toolbar.tool().preview(frame, board.getColor());
                toolbar.draw(frame);
                if (center != null) {
                    Imgproc.circle(frame, center, 10, new Scalar(0, 255, 0), -1);
                }

                HighGui.imshow("Air Canvas", frame);
                int key = HighGui.waitKey(20);
                if (key == 'Q') break;
                if (key == 'S') board.save();
            }
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        HighGui.destroyAllWindows();
        System.exit(0);
    }
}
