package com.example.week11;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.stage.Stage;

public class RotatingEllipses extends Application {

    @Override
    public void start(Stage stage) {
        EllipsePane root = new EllipsePane();
        Scene scene = new Scene(root, 500, 500);

        stage.setTitle("Challenge: Rotating Ellipses");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

class EllipsePane extends Pane {

    @Override
    public void setWidth(double width) {
        super.setWidth(width);
        paintEllipses();
    }

    @Override
    public void setHeight(double height) {
        super.setHeight(height);
        paintEllipses();
    }

    private void paintEllipses() {
        getChildren().clear();

        double w = getWidth();
        double h = getHeight();

        for (int i = 0; i < 16; i++) {
            Ellipse e = new Ellipse(w / 2, h / 2, w / 2 - 50, h / 2 - 50);

            e.setFill(Color.WHITE);
            e.setStroke(Color.color(Math.random(), Math.random(), Math.random()));
            e.setOpacity(0.5);

            e.setRotate(i * 180.0 / 16);

            getChildren().add(e);
        }
    }
}