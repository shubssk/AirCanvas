# Air Canvas (Java + OpenCV)

Draw in the air using a green object and a webcam.

## Features
- Real-time colour tracking
- Blue, red, yellow and white pens
- Eraser, rectangle and circle tools
- Clear and save as PNG

## Java Concepts Used
OOP, interfaces, abstract classes, inheritance, polymorphism,
try-with-resources

## Tech Stack
Java 17, OpenCV 4.9.0, Maven

## How to Run
1. Open the project in IntelliJ IDEA
2. Reload Maven
3. Run AirCanvas.java
4. Press S to save, Q to quit

## How It Works
Each frame is converted to HSV. A mask keeps only green pixels,
the largest shape is found and its centre is used as the pen tip.

## Future Improvements
Undo and redo, finger tracking, more line sizes
