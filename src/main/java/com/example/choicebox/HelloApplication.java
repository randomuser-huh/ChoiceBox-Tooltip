package com.example.choicebox;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // GridPane
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));
        Scene scene = new Scene(grid, 300, 275);
        stage.setScene(scene);

        // Opciones en inglés y español
        String[] engItems = {"New Document", "Open", "Save", "Save as", "Settings", "Help"};
        String[] espItems = {"Nuevo Documento", "Abrir", "Guardar", "Guardar como", "Ajustes", "Ayuda"};

        // ChoiceBox con opciones (inicialmente en inglés)
        ChoiceBox<Object> cb = new ChoiceBox<>();
        cb.setItems(FXCollections.observableArrayList(
                engItems[0], engItems[1],
                new Separator(), engItems[2], engItems[3],
                new Separator(), engItems[4], engItems[5])
        );
        cb.setTooltip(new Tooltip("File Options"));
        cb.getSelectionModel().selectFirst();

        // Label traducible
        Label lbl = new Label("Hello World!");

        // ChoiceBox para idioma (inicialmente en inglés)
        ChoiceBox<String> cb2 = new ChoiceBox<>(FXCollections.observableArrayList("English", "Español"));
        cb2.setTooltip(new Tooltip("Select the language"));
        cb2.getSelectionModel().selectFirst();

        // TextField con Tooltip condicional
        TextField txt = new TextField();
        Tooltip tooltip = new Tooltip();
        // Inicializa el Tooltip con el idioma inicial (inglés)
        tooltip.setText("\nYour text must be at" + "\n least 8 characters in length");
        txt.setTooltip(tooltip);

        // Listener del ChoiceBox para cambiar idioma
        cb2.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if ("Español".equals(newVal)) {
                // Actualiza primer ChoiceBox y Label al Español
                cb.setItems(FXCollections.observableArrayList(
                        espItems[0], espItems[1],
                        new Separator(), espItems[2], espItems[3],
                        new Separator(), espItems[4], espItems[5])
                );
                lbl.setText("¡Hola mundo!");
                cb.setTooltip(new Tooltip("Opciones de archivo"));
                cb2.setTooltip(new Tooltip("Selecciona el idioma"));
                tooltip.setText("\nTu texto debe tener al menos\n8 caracteres de longitud\n");
            } else {
                // Actualiza primer ChoiceBox y Label al inglés
                cb.setItems(FXCollections.observableArrayList(
                        engItems[0], engItems[1],
                        new Separator(), engItems[2], engItems[3],
                        new Separator(), engItems[4], engItems[5])
                );
                lbl.setText("Hello World!");
                cb.setTooltip(new Tooltip("File Options"));
                cb2.setTooltip(new Tooltip("Select the language"));
                tooltip.setText("\nYour text must be at" + "\nleast 8 characters in length\n");
            }
            cb.getSelectionModel().selectFirst(); // Siempre selecciona el primer ítem
        });

        // Listener del TextField para mostrar Tooltip (si txt < 8 caracteres)
        txt.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.length() < 8) {
                txt.setTooltip(tooltip); // Asigna
            } else {
                txt.setTooltip(null); // Oculta
            }
        });

        /*Image image = new Image(
                getClass().getResourceAsStream("warn.png")
        );
        tooltip.setGraphic(new ImageView(image));*/

        // Añadir todos los elementos al GridPane
        grid.add(cb, 0, 0, 2, 1);
        grid.add(cb2, 0, 1);
        grid.add(lbl, 0, 2);
        grid.add(txt, 0, 3);

        // Configuración del stage
        stage.setTitle("JavaFX Choice Box + Tooltips");
        stage.setScene(scene);
        stage.show();
    }
}
