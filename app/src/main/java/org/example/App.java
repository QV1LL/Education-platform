package org.example;

import org.example.dao.CourseDAO;
import org.example.dao.MaterialDAO;
import org.example.seeders.EducationPlatformSeeder;
import java.io.IOException;
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/main_view.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Courses");
        stage.setScene(scene);
        stage.show();
    }

    private static void seedDatabase() {
        CourseDAO courseDAO = new CourseDAO();
        MaterialDAO materialDAO = new MaterialDAO();

        new EducationPlatformSeeder(courseDAO, materialDAO).seed();
    }

    public static void main(String[] args) {
        seedDatabase();
        launch();
    }
}
