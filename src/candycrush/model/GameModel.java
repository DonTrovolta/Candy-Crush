package candycrush.model;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Runs the game. Checks swaps, clears matches and cascades, keeps the score,
 * and tells observers when something changes.
 */
public class GameModel {

    /** Points for each candy cleared. Doubled on the second cascade, tripled on the third, and so on. */
    private static final int POINTS_PER_CANDY = 10;

    private final Board board;
    private final MatchFinder matchFinder;
    private int score;
    private final List<GameObserver> observers = new ArrayList<>();

    public GameModel(int rows, int cols) {
        this(new Board(rows, cols));
    }

    /** Lets tests supply a prepared board. */
    public GameModel(Board board) {
        this.board = board;
        this.matchFinder = new MatchFinder();
    }

    public void addObserver(GameObserver o) {
        observers.add(o);
    }

    public void removeObserver(GameObserver o) {
        observers.remove(o);
    }

    private void notifyBoardChanged() {
        for (GameObserver o : observers) {
            o.onBoardChanged();
        }
    }

    private void notifyScoreChanged() {
        for (GameObserver o : observers) {
            o.onScoreChanged(score);
        }
    }

    /**
     * Tries to swap two cells. The swap only counts if the cells are next to each
     * other and it makes at least one match. Returns false and leaves the board
     * unchanged otherwise.
     */
    public boolean trySwap(Position a, Position b) {
        if (!board.isInBounds(a) || !board.isInBounds(b) || !a.isAdjacent(b)) {
            return false;
        }

        board.swap(a, b);
        if (matchFinder.findMatches(board).isEmpty()) {
            board.swap(a, b); // no match, so swap back
            return false;
        }

        resolveBoard();
        notifyBoardChanged();
        notifyScoreChanged();
        return true;
    }

    /**
     * Finds matches, clears them, drops candies down and refills the board.
     * Repeats until there are no matches left.
     */
    private void resolveBoard() {
        int cascade = 1;
        List<Match> matches = matchFinder.findMatches(board);

        while (!matches.isEmpty()) {
            // Use a Set so a cell that is in two matches only gets cleared
            // and scored once.
            Set<Position> toClear = new LinkedHashSet<>();
            for (Match match : matches) {
                for (Position p : match.getPositions()) {
                    Candy candy = board.getCandy(p);
                    if (candy != null) {
                        // Each candy type decides which cells it clears
                        toClear.addAll(candy.getCellsToClear(board, p));
                    }
                }
            }

            for (Position p : toClear) {
                board.setCandy(p, null);
            }
            score += toClear.size() * POINTS_PER_CANDY * cascade;

            board.applyGravity();
            board.refill();

            matches = matchFinder.findMatches(board);
            cascade++;
        }
    }

    public Board getBoard() {
        return board;
    }

    public int getScore() {
        return score;
    }
}
