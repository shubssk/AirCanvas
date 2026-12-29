import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;

public class PenTool implements Tool {
    private final int thickness;
    private Point previous;

    public PenTool() { this(5); }

    protected PenTool(int thickness) { this.thickness = thickness; }

    protected Scalar color(DrawingBoard board) { return board.getColor(); }

    @Override
    public void move(Point point, DrawingBoard board) {
        if (previous != null) {
            Imgproc.line(board.canvas(), previous, point, color(board), thickness);
        }
        previous = point;
    }

    @Override
    public void reset() { previous = null; }
}
