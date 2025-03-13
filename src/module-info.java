module TUMTriangle {
    requires javafx.controls;
    requires javafx.graphics;

    opens de.tum.cit.fop to javafx.graphics, javafx.controls;
    //ff

    exports de.tum.cit.fop;
}
