import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;

public class Toolbar {
    public static final int HEIGHT = 60;
    private static final String[] NAMES =
            {"BLUE", "RED", "YELLOW", "WHITE", "PEN", "ERASER", "RECT", "CIRCLE", "CLEAR"};
    private static final Scalar[] COLORS = {
            new Scalar(255, 0, 0), new Scalar(0, 0, 255),
            new Scalar(0, 255, 255), new Scalar(255, 255, 255)
    };
    private final Tool[] tools =
            {new PenTool(), new EraserTool(), new RectangleTool(), new CircleTool()};
    private int colorIndex = 0;
    private int toolIndex = 0;

    public Tool tool() { return tools[toolIndex]; }

    public void select(Point point, int frameWidth, DrawingBoard board) {
        int i = Math.min((int) (point.x / (frameWidth / NAMES.length)), NAMES.length - 1);
        if (i < COLORS.length) {
            colorIndex = i;
            board.setColor(COLORS[i]);
        } else if (i < COLORS.length + tools.length) {
            toolIndex = i - COLORS.length;
        } else {
            board.clear();
        }
    }

    public void draw(Mat frame) {
        int width = frame.cols() / NAMES.length;
        for (int i = 0; i < NAMES.length; i++) {
            Point topLeft = new Point(i * width, 0);
            Point bottomRight = new Point((i + 1) * width, HEIGHT);
            Scalar fill = i < COLORS.length ? COLORS[i] : new Scalar(80, 80, 80);
            boolean selected = i == colorIndex || i == COLORS.length + toolIndex;
            Scalar text = (i == 2 || i == 3) ? new Scalar(0, 0, 0) : new Scalar(255, 255, 255);

            Imgproc.rectangle(frame, topLeft, bottomRight, fill, -1);
            Imgproc.rectangle(frame, topLeft, bottomRight,
                    new Scalar(0, 255, 0), selected ? 4 : 1);
            Imgproc.putText(frame, NAMES[i], new Point(i * width + 8, 37),
                    Imgproc.FONT_HERSHEY_SIMPLEX, 0.4, text, 1);
        }
    }
}
