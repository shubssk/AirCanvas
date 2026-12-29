import org.opencv.core.*;

public interface Tool {
    void move(Point point, DrawingBoard board);

    void reset();

    default void finish(DrawingBoard board) { reset(); }

    default void preview(Mat frame, Scalar color) { }

    default boolean needsLift() { return false; }
}
