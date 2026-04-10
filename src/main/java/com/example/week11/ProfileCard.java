package com.example.week11;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ProfileCard extends Application {

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();

        HBox topBox = new HBox();
        topBox.setPadding(new Insets(12));
        topBox.setStyle("-fx-background-color: #2C3E50;");

        Label nameLabel = new Label("Umarbek Xaitov");
        nameLabel.setTextFill(Color.WHITE);
        nameLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
        topBox.getChildren().add(nameLabel);

        root.setTop(topBox);

        GridPane centerGrid = new GridPane();
        centerGrid.setHgap(10);
        centerGrid.setVgap(10);
        centerGrid.setPadding(new Insets(20));

        centerGrid.add(new Label("Department:"), 0, 0);
        centerGrid.add(new Label("AI & Robotics"), 1, 0);

        centerGrid.add(new Label("Year:"), 0, 1);
        centerGrid.add(new Label("1st Year"), 1, 1);

        centerGrid.add(new Label("GPA:"), 0, 2);
        centerGrid.add(new Label("3.85"), 1, 2);

        root.setCenter(centerGrid);

        Label bottomLabel = new Label("New Uzbekistan University");
        bottomLabel.setPadding(new Insets(8));
        bottomLabel.setMaxWidth(Double.MAX_VALUE);
        bottomLabel.setAlignment(Pos.CENTER);
        bottomLabel.setStyle("-fx-background-color: #ECF0F1; -fx-font-size: 13;");

        root.setBottom(bottomLabel);

        Scene scene = new Scene(root, 400, 250);
        stage.setTitle("Mini Profile Card");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}