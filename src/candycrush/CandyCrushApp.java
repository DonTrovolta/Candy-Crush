package candycrush;

import candycrush.controller.GameController;
import candycrush.model.GameModel;
import candycrush.view.BoardView;
import candycrush.view.ScoreView;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/** Starts the game. Creates the model, controller and views and connects them. */
public class CandyCrushApp extends Application {

    private static final int ROWS = 8;
    private static final int COLS = 8;

    @Override
    public void start(Stage stage) {
        GameModel model = new GameModel(ROWS, COLS);
        GameController controller = new GameController(model);

        BoardView boardView = new BoardView(model, controller);
        ScoreView scoreView = new ScoreView(model.getScore());
        model.addObserver(boardView);
        model.addObserver(scoreView);

        BorderPane root = new BorderPane();
        root.setTop(scoreView);
        root.setCenter(boardView);
        root.setPadding(new Insets(16));
        root.setStyle("-fx-background-color: #24182f;");

        stage.setTitle("Candy Crush");
        stage.setScene(new Scene(root));
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
