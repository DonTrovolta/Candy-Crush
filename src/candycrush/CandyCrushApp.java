package candycrush;

import candycrush.controller.GameController;
import candycrush.model.GameModel;
import candycrush.view.BoardView;
import candycrush.view.ScoreView;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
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

        Button restartButton = new Button("Restart");
        restartButton.setFont(Font.font("System", FontWeight.BOLD, 16));
        restartButton.setStyle("-fx-background-color: #a64dff; -fx-text-fill: white;"
                + " -fx-background-radius: 8; -fx-padding: 8 24; -fx-cursor: hand;");
        restartButton.setOnAction(e -> controller.onRestartClicked());
        HBox bottomBar = new HBox(restartButton);
        bottomBar.setAlignment(Pos.CENTER);
        bottomBar.setPadding(new Insets(12, 0, 0, 0));

        BorderPane root = new BorderPane();
        root.setTop(scoreView);
        root.setCenter(boardView);
        root.setBottom(bottomBar);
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
