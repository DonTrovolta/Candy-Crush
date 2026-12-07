package CandyCrushInfinite;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception{
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("testScene.fxml"));
        Parent root = loader.load();

        MyController mainController = loader.getController();
        mainController.setMainWindow(primaryStage);

        Scene thisScene = new Scene(root, 800, 800, Color.GREEN);
        
        // Line line = new Line();
        // root.getChildren().add(line);
        // line.setEndX(500);
        // line.setEndY(500);

        primaryStage.setTitle("bruh");
        primaryStage.setScene(thisScene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}