# Air Canvas (Java + OpenCV)

Draw in the air using a green object and a webcam.

## Features
- Real-time colour tracking
- Blue, red, yellow and white pens
- Eraser and clear buttons
- Save drawing as PNG

## Tech Stack
Java 17, OpenCV 4.9.0, Maven

## How to Run
1. Open the project in IntelliJ IDEA
2. Reload Maven
3. Run AirCanvas.java
4. Press S to save, Q to quit

## How It Works
Each frame is converted to HSV. A mask keeps only green pixels,
the largest shape is found and a line follows its centre.

## Future Improvements
Finger tracking, shape correction, more line sizes