package candycrush.controller;

import candycrush.model.GameModel;
import candycrush.model.Position;

/**
 * Turns clicks into moves. The first click selects a cell; the second click on an
 * adjacent cell tries the swap. Clicking the selected cell again deselects it, and
 * clicking a non-adjacent cell moves the selection there.
 */
public class GameController {

    private final GameModel model;
    private Position selected;

    public GameController(GameModel model) {
        this.model = model;
    }

    public void onCellClicked(Position p) {
        if (selected == null) {
            selected = p;
        } else if (selected.equals(p)) {
            selected = null;
        } else if (selected.isAdjacent(p)) {
            model.trySwap(selected, p);
            selected = null;
        } else {
            selected = p;
        }
    }

    /** Starts a new game and drops any selection. */
    public void onRestartClicked() {
        selected = null;
        model.restart();
    }

    /** The currently selected cell, or null. The view uses this to draw a highlight. */
    public Position getSelected() {
        return selected;
    }
}
