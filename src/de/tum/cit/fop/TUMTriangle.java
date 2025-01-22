package de.tum.cit.fop;

import javafx.application.Application;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class TUMTriangle extends Application {

    private static final Color PAINT_BLUE = Color.valueOf("#316EB2");
    private static final Color PAINT_WHITE = Color.valueOf("#ffffff");

    private List<Triangle> triangles = new ArrayList<>();

    /**
     * Creates the TUM triangle recursively by adding the generated triangles to the triangles
     * to the triangles attribute in the object.
     *
     * @param y        The offset from the y
     * @param x        The offset from the x
     * @param sideSize The sideSize of the triangle
     * @param depth    The recursion depth
     */
    public void createTUMTriangle(double x, double y, double sideSize, int depth) {
        if (depth == 0) {
            // Base case: no triangles to draw
            return;
        }

        // Points of the main blue triangle
        Point p1 = new Point(x, y);
        Point p2 = new Point(x + sideSize, y);
        Point p3 = new Point(x + sideSize / 2, y + (Math.sqrt(3) / 2) * sideSize);

        // Add the main blue triangle
        triangles.add(new Triangle(p1, p2, p3, PAINT_BLUE));

        if (depth > 1) {
            double halfSide = sideSize / 2;

            // Add the smaller white triangle in the center of the current blue triangle
            Point whiteP1 = new Point(x + halfSide / 2, y);
            Point whiteP2 = new Point(x + 3 * halfSide / 2, y);
            Point whiteP3 = new Point(x + sideSize / 2, y + (Math.sqrt(3) / 2) * halfSide);

            triangles.add(new Triangle(whiteP1, whiteP2, whiteP3, PAINT_WHITE));

            // Recursive calls for the three smaller blue triangles
            // Top triangle
            createTUMTriangle(x + halfSide / 2, y, halfSide, depth - 1);

            // Bottom-left triangle
            createTUMTriangle(x, y + (Math.sqrt(3) / 2) * halfSide, halfSide, depth - 1);

            // Bottom-right triangle
            createTUMTriangle(x + halfSide, y + (Math.sqrt(3) / 2) * halfSide, halfSide, depth - 1);
        } else if (depth == 1) {
            // Add the single white triangle inside the blue triangle
            double halfSide = sideSize / 2;

            // Points for the white triangle
            Point whiteP1 = new Point(x + halfSide / 2, y);
            Point whiteP2 = new Point(x + 3 * halfSide / 2, y);
            Point whiteP3 = new Point(x + sideSize / 2, y + (Math.sqrt(3) / 2) * halfSide);

            triangles.add(new Triangle(whiteP1, whiteP2, whiteP3, PAINT_WHITE));
        }
    }




    @Override
    public void start(Stage stage) {
        this.triangles = new ArrayList<>();

        SimplePad simplePad = new SimplePad(400 * Math.sqrt(3) / 2, 400);
        stage.setTitle("TUM triangle");
        stage.setScene(simplePad);
        stage.setResizable(false);
        stage.show();

        createTUMTriangle(0, 0, 400, 4);

        for (Triangle triangle : triangles) {
            simplePad.drawTriangle(triangle);
        }
    }
}
