import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;

public class CircleTool extends ShapeTool {
    @Override
    protected void draw(Mat target, Point start, Point end, Scalar color) {
        int radius = (int) Math.hypot(end.x - start.x, end.y - start.y);
        Imgproc.circle(target, start, radius, color, 5);
    }
}
