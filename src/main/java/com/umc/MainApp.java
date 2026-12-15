
package com.umc;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        Label judul = new Label("Aplikasi Sapaan");
        judul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label labelNama = new Label("Masukkan nama Anda:");

        TextField inputNama = new TextField();
        inputNama.setPromptText("Contoh: Budi");

        Button tombolSapa = new Button("Sapa!");

        Label hasil = new Label();
        hasil.setStyle("-fx-font-size: 16px; -fx-text-fill: blue;");

        tombolSapa.setOnAction(event -> {
            String nama = inputNama.getText().trim();

            if (nama.isEmpty()) {
                hasil.setText("Nama tidak boleh kosong!");
                hasil.setStyle("-fx-font-size: 16px; -fx-text-fill: red;");
            } else {
                hasil.setText("Halo, " + nama +
                        "! Selamat datang di JavaFX.");
                hasil.setStyle("-fx-font-size: 16px; -fx-text-fill: blue;");
            }
        });

        VBox layout = new VBox(12);
        layout.setPadding(new Insets(24));
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
                judul,
                labelNama,
                inputNama,
                tombolSapa,
                hasil
        );

        Scene scene = new Scene(layout, 400, 320);

        stage.setTitle("Halo JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
