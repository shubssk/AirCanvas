import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.videoio.VideoCapture;

public class Camera implements AutoCloseable {
    private final VideoCapture capture;

    public Camera(int index) {
        capture = new VideoCapture(index);
        if (!capture.isOpened()) {
            throw new IllegalStateException("Camera not found");
        }
    }

    public boolean read(Mat frame) {
        if (!capture.read(frame)) return false;
        Core.flip(frame, frame, 1); // mirror view
        return true;
    }

    @Override
    public void close() {
        capture.release();
    }
}
