import org.opencv.core.*;

public abstract class ShapeTool implements Tool {
    private Point start;
    private Point end;

    protected abstract void draw(Mat target, Point start, Point end, Scalar color);

    @Override
    public void move(Point point, DrawingBoard board) {
        if (start == null) start = point;
        end = point;
    }

    @Override
    public void finish(DrawingBoard board) {
        if (start != null) draw(board.canvas(), start, end, board.getColor());
        reset();
    }

    @Override
    public void preview(Mat frame, Scalar color) {
        if (start != null) draw(frame, start, end, color);
    }

    @Override
    public void reset() {
        start = null;
        end = null;
    }

    @Override
    public boolean needsLift() { return true; }
}
