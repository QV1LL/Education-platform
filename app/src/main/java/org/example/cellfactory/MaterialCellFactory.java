package org.example.cellfactory;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Callback;
import org.example.models.Material;

public class MaterialCellFactory implements Callback<ListView<Material>, ListCell<Material>> {

    @Override
    public ListCell<Material> call(ListView<Material> listView) {
        return new ListCell<>() {
            @Override
            protected void updateItem(Material material, boolean empty) {
                super.updateItem(material, empty);

                if (empty || material == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    // Title label
                    Label titleLabel = new Label(material.getTitle());
                    titleLabel.setFont(Font.font("System", FontWeight.BOLD, 16));

                    // Content label
                    Label contentLabel = new Label(material.getContent());
                    contentLabel.setFont(Font.font("System", 13));
                    contentLabel.setWrapText(true);
                    contentLabel.setTextFill(Color.DARKGRAY);

                    // Card layout
                    VBox card = new VBox(5, titleLabel, contentLabel);
                    card.setPadding(new Insets(10));
                    card.setStyle(
                            "-fx-background-color: white; " +
                            "-fx-border-color: #ccc; " +
                            "-fx-border-radius: 8; " +
                            "-fx-background-radius: 8; " +
                            "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 1);"
                    );

                    setGraphic(card);
                }
            }
        };
    }
}