package candycrush.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Finds every horizontal and vertical run of 3 or more matching candies.
 *
 * It goes through each row from left to right, and keeps extending a run while the
 * next candy matches. When the run ends, it's saved if it has 3 or more candies.
 * Then it does the same down each column. L and T shapes come back as two
 * separate matches that share a cell.
 */
public class MatchFinder {

    private static final int MIN_MATCH = 3;

    public List<Match> findMatches(Board board) {
        List<Match> matches = new ArrayList<>();

        // Horizontal runs
        for (int r = 0; r < board.getRows(); r++) {
            int c = 0;
            while (c < board.getCols()) {
                int end = runEnd(board, r, c, 0, 1);
                addIfMatch(board, matches, r, c, 0, 1, end - c);
                c = end;
            }
        }

        // Vertical runs
        for (int c = 0; c < board.getCols(); c++) {
            int r = 0;
            while (r < board.getRows()) {
                int end = runEnd(board, r, c, 1, 0);
                addIfMatch(board, matches, r, c, 1, 0, end - r);
                r = end;
            }
        }

        return matches;
    }

    /**
     * Walks from (row, col) in direction (dRow, dCol) while candies match the first one.
     * Returns the index (row or column, depending on direction) just past the run.
     */
    private int runEnd(Board board, int row, int col, int dRow, int dCol) {
        Candy first = board.getCandy(new Position(row, col));
        int r = row + dRow;
        int c = col + dCol;
        if (first != null) {
            while (board.isInBounds(new Position(r, c))
                    && first.matches(board.getCandy(new Position(r, c)))) {
                r += dRow;
                c += dCol;
            }
        }
        return dRow == 1 ? r : c;
    }

    private void addIfMatch(Board board, List<Match> matches,
                            int row, int col, int dRow, int dCol, int length) {
        if (length < MIN_MATCH) {
            return;
        }
        List<Position> positions = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            positions.add(new Position(row + i * dRow, col + i * dCol));
        }
        CandyColor color = board.getCandy(new Position(row, col)).getColor();
        matches.add(new Match(positions, color));
    }
}
