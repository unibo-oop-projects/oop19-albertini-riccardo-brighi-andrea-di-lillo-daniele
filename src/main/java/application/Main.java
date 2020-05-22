package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Pair;
import java.awt.*;

/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {

    @Override
    public void start(final Stage stage) throws Exception {
        var variableDimension = getRightDimension();
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
        final Scene scene = new Scene(root, variableDimension.getKey(), variableDimension.getValue());

        // Stage configuration.
        stage.setTitle("BBTAN replica");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setX(MouseInfo.getPointerInfo().getLocation().getX());
        stage.setY(MouseInfo.getPointerInfo().getLocation().getY());
        stage.show();

        stage.xProperty().addListener((obs, oldVal, newVal) -> {
            //TODO change dimension of stage!!!!!!!!!!!!!!!!
            var dim2 = getRightDimension();
            /*System.out.println(stage.getWidth());
            System.out.println(scene.getWidth());
            System.out.println(stage.getWidth() - scene.getWidth());*/
            stage.setWidth(dim2.getKey() + (stage.getWidth() - scene.getWidth()));
            stage.setHeight(dim2.getValue() + (stage.getHeight() - scene.getHeight()));
        });
    }

    private Pair<Integer, Integer> getRightDimension() {
        //actual size screen
        final double currentWidth = MouseInfo.getPointerInfo().getDevice().getDisplayMode().getWidth(); //1920
        final double currentHeight = MouseInfo.getPointerInfo().getDevice().getDisplayMode().getHeight(); //1080
        //pref width in FHD
        final double fixAppWidth = 350;
        final double fixAppHeight = 600;
        //ratio between actual size screen and pref width in FHD
        final double ratioAppW = currentWidth / fixAppWidth;
        final double ratioAppH = currentHeight / fixAppHeight;
        //min between two ratio divide for (height FHD/ pref Height in FHD) (1080/600) = 1.8
        final double ratio = Math.min(ratioAppW, ratioAppH) / 1.8;
        final int sceneWidth = (int) (fixAppWidth * ratio);
        final int sceneHeight = (int) (fixAppHeight * ratio);
        return new Pair<>(sceneWidth, sceneHeight);
    }

    /**
     * 
     * @param args unused
     */
    public static void main(final String[] args) {
        launch();
    }

}
