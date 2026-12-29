import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;

public class RectangleTool extends ShapeTool {
    @Override
    protected void draw(Mat target, Point start, Point end, Scalar color) {
        Imgproc.rectangle(target, start, end, color, 5);
    }
}
