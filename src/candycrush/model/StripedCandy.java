package candycrush.model;

import java.util.ArrayList;
import java.util.List;

/**
 * A special candy made by matching 4 or more in a line. When it is part of a match
 * it clears its whole row (horizontal stripes) or its whole column (vertical stripes).
 */
public class StripedCandy extends Candy {

    private final boolean clearsRow;

    public StripedCandy(CandyColor color, boolean clearsRow) {
        super(color);
        this.clearsRow = clearsRow;
    }

    /** True if this candy clears its row; false if it clears its column. */
    public boolean clearsRow() {
        return clearsRow;
    }

    @Override
    public List<Position> getCellsToClear(Board board, Position pos) {
        List<Position> cells = new ArrayList<>();
        if (clearsRow) {
            for (int c = 0; c < board.getCols(); c++) {
                cells.add(new Position(pos.row(), c));
            }
        } else {
            for (int r = 0; r < board.getRows(); r++) {
                cells.add(new Position(r, pos.col()));
            }
        }
        return cells;
    }
}
