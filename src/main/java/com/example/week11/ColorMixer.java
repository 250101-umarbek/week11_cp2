package com.example.week11;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ColorMixer extends Application {

    @Override
    public void start(Stage stage) {
        double r = 0.23;
        double g = 0.65;
        double b = 0.80;

        Rectangle colorBox = new Rectangle(200, 200);
        colorBox.setFill(new Color(r, g, b, 1));

        Text rLabel = new Text("R: " + r);
        Text gLabel = new Text("G: " + g);
        Text bLabel = new Text("B: " + b);

        String hexCode = String.format("#%02X%02X%02X",
                (int)(r * 255), (int)(g * 255), (int)(b * 255));
        Text hexLabel = new Text(hexCode);
        hexLabel.setFont(Font.font("System", FontWeight.BOLD, 18));

        VBox root = new VBox(8);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(colorBox, rLabel, gLabel, bLabel, hexLabel);

        Scene scene = new Scene(root);
        stage.setTitle("Color Mixer Preview");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}