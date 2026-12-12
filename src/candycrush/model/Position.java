package candycrush.model;

/** A (row, col) spot on the board. Can't be changed once created. */
public record Position(int row, int col) {

    /** True if {@code other} is directly above, below, left or right of this position. */
    public boolean isAdjacent(Position other) {
        return Math.abs(row - other.row) + Math.abs(col - other.col) == 1;
    }
}
