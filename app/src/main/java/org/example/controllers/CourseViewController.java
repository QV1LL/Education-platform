package org.example.controllers;

import org.example.cellfactory.MaterialCellFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Scene;
import org.example.dao.MaterialDAO;
import org.example.models.Course;
import org.example.models.Material;

import java.io.IOException;
import java.util.List;

public class CourseViewController {

    @FXML
    private TextField courseTitleField;

    @FXML
    private ListView<Material> materialListView;

    @FXML
    private TextField materialTitleField;

    @FXML
    private TextArea materialContentArea;

    @FXML
    private Button addMaterialButton;

    @FXML
    private Button editMaterialButton;

    @FXML
    private Button deleteMaterialButton;

    @FXML
    private Button backButton;

    private final MaterialDAO materialDAO = new MaterialDAO();

    private ObservableList<Material> materialObservableList;

    private Course currentCourse;

    @FXML
    public void initialize() {
        materialListView.setCellFactory(new MaterialCellFactory());

        setupButtons();
    }

    private void setupButtons() {
        materialListView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            boolean selected = newSelection != null;
            editMaterialButton.setDisable(!selected);
            deleteMaterialButton.setDisable(!selected);

            if (selected) {
                materialTitleField.setText(newSelection.getTitle());
                materialContentArea.setText(newSelection.getContent());
            } else {
                clearMaterialInputFields();
            }
        });

        editMaterialButton.setDisable(true);
        deleteMaterialButton.setDisable(true);
    }

    public void setCourse(Course course) {
        this.currentCourse = course;
        courseTitleField.setText(course.getTitle());
        loadMaterials();
    }

    private void loadMaterials() {
        if (currentCourse != null) {
            List<Material> materials = materialDAO.getByCourseId(currentCourse.getId());
            materialObservableList = FXCollections.observableArrayList(materials);
            materialListView.setItems(materialObservableList);
        }
    }

    @FXML
    private void onAddMaterialClicked() {
        String title = materialTitleField.getText().trim();
        String content = materialContentArea.getText().trim();

        if (title.isEmpty()) {
            showAlert("Validation Error", "Material title cannot be empty.");
            return;
        }

        Material newMaterial = new Material();
        newMaterial.setTitle(title);
        newMaterial.setContent(content);
        newMaterial.setCourse(currentCourse);

        materialDAO.add(newMaterial);
        materialObservableList.add(newMaterial);

        clearMaterialInputFields();
    }

    @FXML
    private void onEditMaterialClicked() {
        Material selectedMaterial = materialListView.getSelectionModel().getSelectedItem();

        if (selectedMaterial == null) {
            showAlert("Selection Error", "No material selected to edit.");
            return;
        }

        String newTitle = materialTitleField.getText().trim();
        String newContent = materialContentArea.getText().trim();

        if (newTitle.isEmpty()) {
            showAlert("Validation Error", "Material title cannot be empty.");
            return;
        }

        selectedMaterial.setTitle(newTitle);
        selectedMaterial.setContent(newContent);

        materialDAO.update(selectedMaterial);

        materialListView.refresh();

        clearMaterialInputFields();
        materialListView.getSelectionModel().clearSelection();
    }

    @FXML
    private void onDeleteMaterialClicked() {
        Material selectedMaterial = materialListView.getSelectionModel().getSelectedItem();

        if (selectedMaterial == null) {
            showAlert("Selection Error", "No material selected to delete.");
            return;
        }

        materialDAO.delete(selectedMaterial);
        materialObservableList.remove(selectedMaterial);

        clearMaterialInputFields();
    }

    @FXML
    private void onBackClicked() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/main_view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Courses");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void clearMaterialInputFields() {
        materialTitleField.clear();
        materialContentArea.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
