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
    public void createTUMTriangle(double y, double x, double sideSize, int depth) {
        if (depth == 0) {
            return; // Base case: Stop recursion
        }

        // Points of the blue triangle
        Point p1 = new Point(x, y);
        Point p2 = new Point(x + sideSize, y);
        Point p3 = new Point(x + sideSize / 2, y + (Math.sqrt(3) / 2) * sideSize);

        // Add the blue triangle
        triangles.add(new Triangle(p1, p2, p3, PAINT_BLUE));

        // Calculate side length for the smaller white triangles
        double halfSide = sideSize / 2;

        // Top white triangle (smaller recursive triangle)
        createTUMTriangle(y, x + halfSide / 2, halfSide, depth - 1);

        // Bottom-left white triangle (smaller recursive triangle)
        createTUMTriangle(y, x, halfSide, depth - 1);

        // Bottom-right white triangle (smaller recursive triangle)
        createTUMTriangle(y, x + halfSide, halfSide, depth - 1);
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
