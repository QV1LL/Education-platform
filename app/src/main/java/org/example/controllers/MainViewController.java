package org.example.controllers;

import java.util.UUID;
import org.example.cellfactory.CourseCellFactory;
import org.example.dao.CourseDAO;
import org.example.models.Course;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Scene;

import java.io.IOException;
import java.util.List;

public class MainViewController {

    @FXML
    private TextField titleField;

    @FXML
    private TextField descriptionField;

    @FXML
    private Button addButton;

    @FXML
    private Button deleteButton;

    @FXML
    private Button editButton;

    @FXML
    private Button openButton;

    @FXML
    private ListView<Course> courseListView;

    private final CourseDAO courseDAO = new CourseDAO();
    private ObservableList<Course> courseObservableList;

    @FXML
    public void initialize() {
        courseListView.setCellFactory(new CourseCellFactory());

        setupButtons();
        loadCoursesFromDB();
    }

    private void loadCoursesFromDB() {
        List<Course> courses = courseDAO.getAll();
        courseObservableList = FXCollections.observableArrayList(courses);
        courseListView.setItems(courseObservableList);
    }

    private void setupButtons() {
        deleteButton.setDisable(true);
        openButton.setDisable(true);
        editButton.setDisable(true);
        addButton.setDisable(true);

        titleField.textProperty().addListener((obs, oldText, newText) -> {
            boolean selected = courseListView.getSelectionModel().getSelectedItem() != null;

            addButton.setDisable(newText.trim().isEmpty());
            editButton.setDisable(newText.trim().isEmpty() || !selected);
        });

        courseListView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            boolean selected = newSelection != null;
            deleteButton.setDisable(!selected);
            openButton.setDisable(!selected);
            editButton.setDisable(!selected);

            updateInputFields(newSelection);
        });
    }

    private void updateInputFields(Course selectedCourse) {
        if (selectedCourse != null) {
            titleField.setText(selectedCourse.getTitle());
            descriptionField.setText(selectedCourse.getDescription());
        } else {
            titleField.clear();
            descriptionField.clear();
        }
    }

    @FXML
    private void onAddButtonClicked() {
        String title = titleField.getText().trim();
        String description = descriptionField.getText().trim();

        if (!title.isEmpty()) {
            Course newCourse = new Course(UUID.randomUUID(), title, description);

            courseDAO.add(newCourse);
            courseObservableList.add(newCourse);

            titleField.clear();
            descriptionField.clear();

            addButton.setDisable(true);
        }
    }

    @FXML
    private void onEditButtonClicked() {
        Course selectedCourse = courseListView.getSelectionModel().getSelectedItem();

        String title = titleField.getText().trim();

        if (!title.isEmpty()) {
            selectedCourse.setTitle(title);
            selectedCourse.setDescription(descriptionField.getText().trim());

            courseDAO.update(selectedCourse);

            int selectedIndex = courseListView.getSelectionModel().getSelectedIndex();
            courseObservableList.set(selectedIndex, selectedCourse);

            addButton.setDisable(true);
            deleteButton.setDisable(true);
            editButton.setDisable(true);
        }
    }

    @FXML
    private void onDeleteButtonClicked() {
        Course selectedCourse = courseListView.getSelectionModel().getSelectedItem();

        if (selectedCourse != null) {
            courseDAO.delete(selectedCourse);
            courseObservableList.remove(selectedCourse);
        }
    }

    @FXML
    private void onOpenButtonClicked() {
        Course selectedCourse = courseListView.getSelectionModel().getSelectedItem();

        if (selectedCourse != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/course_view.fxml"));
                Parent root = loader.load();

                CourseViewController controller = loader.getController();
                controller.setCourse(selectedCourse);

                Stage stage = (Stage) courseListView.getScene().getWindow();

                stage.setScene(new Scene(root));
                stage.setTitle("Course Details: " + selectedCourse.getTitle());
                stage.show();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
