import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

public class DrawingBoard {
    private Mat canvas;
    private final Mat gray = new Mat();
    private Scalar color = new Scalar(255, 0, 0);

    public void init(Mat frame) {
        if (canvas == null) canvas = Mat.zeros(frame.size(), frame.type());
    }

    public Mat canvas() { return canvas; }

    public Scalar getColor() { return color; }

    public void setColor(Scalar color) { this.color = color; }

    public void clear() { canvas.setTo(new Scalar(0, 0, 0)); }

    public void overlayOn(Mat frame) {
        Imgproc.cvtColor(canvas, gray, Imgproc.COLOR_BGR2GRAY);
        canvas.copyTo(frame, gray);
    }

    public void save() {
        String name = "drawing_" + System.currentTimeMillis() + ".png";
        boolean saved = Imgcodecs.imwrite(name, canvas);
        System.out.println(saved ? "Saved " + name : "Could not save the drawing");
    }
}
