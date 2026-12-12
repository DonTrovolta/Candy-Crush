package candycrush.view;

import candycrush.model.GameObserver;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/** Shows the current score. */
public class ScoreView extends HBox implements GameObserver {

    private final Label scoreLabel = new Label();

    public ScoreView(int initialScore) {
        setAlignment(Pos.CENTER);
        setPadding(new Insets(12));
        scoreLabel.setFont(Font.font("System", FontWeight.BOLD, 26));
        scoreLabel.setStyle("-fx-text-fill: white;");
        getChildren().add(scoreLabel);
        onScoreChanged(initialScore);
    }

    @Override
    public void onBoardChanged() {
        // ScoreView only cares about the score.
    }

    @Override
    public void onScoreChanged(int score) {
        scoreLabel.setText("Score: " + score);
    }
}
