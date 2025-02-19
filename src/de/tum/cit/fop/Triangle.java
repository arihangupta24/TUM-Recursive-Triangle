package de.tum.cit.fop;

import javafx.scene.paint.Paint;

/**
 * Representation of a triangleee
 */
public class Triangle {

    private final Point p1;
    private final Point p2;
    private final Point p3;
    private final Paint paint;

    public Triangle(
            Point p1,
            Point p2,
            Point p3,
            Paint paint) {
        this.p1 = p1; //33
        this.p2 = p2;
        this.p3 = p3;
        this.paint = paint;
    }

    public Point getP1() {
        return p1;
    }

    public Point getP2() {
        return p2;
    }

    public Point getP3() {
        return p3;
    }

    public Paint getPaint() {
        return paint;
    }

    @Override
    public String toString() {
        return "Triangle{"
                + "p1=" + p1
                + ", p2=" + p2
                + ", p3=" + p3
                + ", paint=" + paint
                + '}';
    }
}
