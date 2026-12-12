package candycrush.model;

import java.util.Random;

/**
 * The grid of candies. Row 0 is the top row.
 * Board only stores and moves candies. It doesn't know about matches or score
 * (that is GameModel's job).
 */
public class Board {

    private final Candy[][] grid;
    private final int rows;
    private final int cols;
    private final Random random;

    public Board(int rows, int cols) {
        this(rows, cols, new Random());
    }

    /** Lets tests pass a seeded Random for repeatable boards. */
    public Board(int rows, int cols, Random random) {
        if (rows < 3 || cols < 3) {
            throw new IllegalArgumentException("Board must be at least 3x3");
        }
        this.rows = rows;
        this.cols = cols;
        this.random = random;
        this.grid = new Candy[rows][cols];
        fillWithoutMatches();
    }

    /** Replaces every candy with a fresh board that starts with no matches. */
    public void reset() {
        fillWithoutMatches();
    }

    public Candy getCandy(Position p) {
        return grid[p.row()][p.col()];
    }

    public void setCandy(Position p, Candy c) {
        grid[p.row()][p.col()] = c;
    }

    public boolean isInBounds(Position p) {
        return p.row() >= 0 && p.row() < rows && p.col() >= 0 && p.col() < cols;
    }

    public void swap(Position a, Position b) {
        Candy temp = getCandy(a);
        setCandy(a, getCandy(b));
        setCandy(b, temp);
    }

    /**
     * Drops candies down into empty (null) cells. Each column is scanned from the
     * bottom up, and every candy found is moved to the lowest free row.
     */
    public void applyGravity() {
        for (int c = 0; c < cols; c++) {
            int writeRow = rows - 1;
            for (int r = rows - 1; r >= 0; r--) {
                if (grid[r][c] != null) {
                    grid[writeRow][c] = grid[r][c];
                    if (writeRow != r) {
                        grid[r][c] = null;
                    }
                    writeRow--;
                }
            }
        }
    }

    /** Fills every empty cell with a new random candy. This can make new matches, which is how cascades happen. */
    public void refill() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == null) {
                    grid[r][c] = randomCandy();
                }
            }
        }
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    /**
     * Fills the board so it starts with no matches. Cells are filled left to right,
     * top to bottom, so only the two cells to the left and the two above are already
     * set. If a color would make a run of 3 in either direction, it picks again.
     */
    private void fillWithoutMatches() {
        CandyColor[] colors = CandyColor.values();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                CandyColor color;
                do {
                    color = colors[random.nextInt(colors.length)];
                } while (makesRunLeft(r, c, color) || makesRunAbove(r, c, color));
                grid[r][c] = new RegularCandy(color);
            }
        }
    }

    private boolean makesRunLeft(int r, int c, CandyColor color) {
        return c >= 2
                && grid[r][c - 1].getColor() == color
                && grid[r][c - 2].getColor() == color;
    }

    private boolean makesRunAbove(int r, int c, CandyColor color) {
        return r >= 2
                && grid[r - 1][c].getColor() == color
                && grid[r - 2][c].getColor() == color;
    }

    private Candy randomCandy() {
        CandyColor[] colors = CandyColor.values();
        return new RegularCandy(colors[random.nextInt(colors.length)]);
    }
}
