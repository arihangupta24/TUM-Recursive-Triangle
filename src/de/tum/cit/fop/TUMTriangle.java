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

    public void createTUMTriangle(double x, double y, double sideSize, int depth) {
        if(triangles.isEmpty()){
            Point p1 = new Point(x, y);
            Point p2 = new Point(x, y+sideSize);
            Point p3 = new Point(x +Math.sqrt(3)/2* sideSize, (y + sideSize/2));
            triangles.add(new Triangle(p1, p2, p3, PAINT_BLUE));
        }
        if (depth == 0) {
            return;
        }


        sideSize /= 2;


        // Calculate points for the white triangles
        Point p1 = new Point(x,y + sideSize);
        Point p2 = new Point(x + (Math.sqrt(3)/2)*sideSize, (y + sideSize/2));
        Point p3 = new Point(x + (Math.sqrt(3)/2)*sideSize, y+ sideSize * 3/2);
        triangles.add(new Triangle(p1, p2, p3, PAINT_WHITE));

        // Calculate side size for the white triangles


        // Top white triangle
        createTUMTriangle(y, x, sideSize, depth - 1);

        // Bottom-left white triangle
        createTUMTriangle(y+sideSize, x, sideSize, depth - 1);

        // Bottom-right white triangle
        createTUMTriangle((y + sideSize/2),x + (Math.sqrt(3)/2)*sideSize, sideSize, depth - 1);

    }






    @Override
    public void start(Stage stage) {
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


/*
Point p1 = new Point(0,0);
Point p2 = new Point(0,400);
Point p3 = new Point(400 * Math.sqrt(3) / 2, 400/2);
Triangle tri = new Triangle(p1,p2,p3,PAINT_BLUE);

        simplePad.drawTriangle(tri);*/
