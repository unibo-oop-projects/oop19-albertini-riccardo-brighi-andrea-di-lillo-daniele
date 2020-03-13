package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;

/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {

    @Override
    public void start(final Stage stage) throws Exception {
        final int SceneWidth = (int)(Screen.getPrimary().getBounds().getWidth() / 5);
        final int SceneHeigth = (int)(Screen.getPrimary().getBounds().getHeight() / 2);
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
        final Scene scene = new Scene(root, SceneWidth, SceneHeigth);
        // Stage configuration
        stage.setTitle("JavaFX - Complete Example");
        stage.setScene(scene);

        stage.setResizable(false);
        stage.show();
    }



    /**
     * 
     * @param args unused
     */
    public static void main(final String[] args) {
        launch();
    }

}
