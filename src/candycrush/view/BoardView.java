package candycrush.view;

import candycrush.controller.GameController;
import candycrush.model.Board;
import candycrush.model.Candy;
import candycrush.model.CandyColor;
import candycrush.model.GameModel;
import candycrush.model.GameObserver;
import candycrush.model.Position;
import candycrush.model.RegularCandy;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;

/** Draws the board as a grid of cells and forwards clicks to the controller. */
public class BoardView extends GridPane implements GameObserver {

    private static final double CELL_SIZE = 60;
    private static final double CANDY_RADIUS = 22;

    private final GameModel model;
    private final GameController controller;

    public BoardView(GameModel model, GameController controller) {
        this.model = model;
        this.controller = controller;
        setHgap(4);
        setVgap(4);
        setPadding(new Insets(12));
        setStyle("-fx-background-color: #3b2a4d; -fx-background-radius: 12;");
        render();
    }

    @Override
    public void onBoardChanged() {
        render();
    }

    @Override
    public void onScoreChanged(int score) {
        // BoardView doesn't show the score; ScoreView does.
    }

    /** Rebuilds every cell from the model's current state. */
    private void render() {
        getChildren().clear();
        Board board = model.getBoard();
        Position selected = controller.getSelected();

        for (int r = 0; r < board.getRows(); r++) {
            for (int c = 0; c < board.getCols(); c++) {
                Position pos = new Position(r, c);

                StackPane cell = new StackPane();
                cell.setPrefSize(CELL_SIZE, CELL_SIZE);
                boolean isSelected = pos.equals(selected);
                cell.setStyle(isSelected
                        ? "-fx-background-color: #f3e9ff; -fx-background-radius: 10;"
                          + " -fx-border-color: #ffffff; -fx-border-width: 3; -fx-border-radius: 10;"
                        : "-fx-background-color: #5a4570; -fx-background-radius: 10;");

                Candy candy = board.getCandy(pos);
                if (candy != null) {
                    cell.getChildren().add(drawCandy(candy));
                }

                cell.setOnMouseClicked(e -> {
                    controller.onCellClicked(pos);
                    render(); // show the selection change even when no swap happened
                });

                add(cell, c, r);
            }
        }
    }

    /**
     * All checks for candy type happen here, so the model doesn't need any drawing
     * code. Add an if for each new special candy.
     */
    private Node drawCandy(Candy c) {
        Color base = toFxColor(c.getColor());
        if (c instanceof RegularCandy) {
            Circle circle = new Circle(CANDY_RADIUS);
            circle.setFill(new RadialGradient(0, 0, 0.35, 0.35, 0.8, true, CycleMethod.NO_CYCLE,
                    new Stop(0, base.interpolate(Color.WHITE, 0.6)),
                    new Stop(1, base)));
            circle.setStroke(base.darker());
            circle.setStrokeWidth(2);
            return circle;
        }
        throw new IllegalArgumentException("No drawing for " + c.getClass().getSimpleName());
    }

    private static Color toFxColor(CandyColor color) {
        return switch (color) {
            case RED -> Color.web("#e8364a");
            case ORANGE -> Color.web("#ff8c1a");
            case YELLOW -> Color.web("#ffd726");
            case GREEN -> Color.web("#3cc455");
            case BLUE -> Color.web("#2f8cff");
            case PURPLE -> Color.web("#a64dff");
        };
    }
}
