package candycrush.model;

import java.util.List;

/**
 * Base class for every candy on the board.
 * Subclasses decide which cells are cleared when the candy is part of a match.
 */
public abstract class Candy {

    private final CandyColor color;

    public Candy(CandyColor color) {
        this.color = color;
    }

    public CandyColor getColor() {
        return color;
    }

    /** Two candies match if they have the same color. */
    public boolean matches(Candy other) {
        return other != null && color == other.color;
    }

    /**
     * The cells to clear when this candy, sitting at {@code pos}, is part of a match.
     * Special candies override this to clear more than their own cell.
     */
    public abstract List<Position> getCellsToClear(Board board, Position pos);
}
