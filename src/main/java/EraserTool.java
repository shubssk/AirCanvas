import org.opencv.core.Scalar;

public class EraserTool extends PenTool {
    public EraserTool() { super(40); }

    @Override
    protected Scalar color(DrawingBoard board) { return new Scalar(0, 0, 0); }
}
