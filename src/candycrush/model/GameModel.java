package candycrush.model;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Runs the game. Checks swaps, clears matches and cascades, keeps the score,
 * and tells observers when something changes.
 */
public class GameModel {

    /** Points for each candy cleared. Doubled on the second cascade, tripled on the third, and so on. */
    private static final int POINTS_PER_CANDY = 10;

    /** A run at least this long leaves a striped candy behind. */
    private static final int STRIPED_MATCH_SIZE = 4;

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

        resolveBoard(List.of(a, b));
        notifyBoardChanged();
        notifyScoreChanged();
        return true;
    }

    /**
     * Finds matches, clears them, drops candies down and refills the board.
     * Repeats until there are no matches left.
     *
     * @param swapped the two cells the player swapped; a striped candy made by the
     *                player's move appears on one of them
     */
    private void resolveBoard(List<Position> swapped) {
        int cascade = 1;
        List<Match> matches = matchFinder.findMatches(board);

        while (!matches.isEmpty()) {
            // Decide where new striped candies go before anything is cleared
            Map<Position, Candy> newSpecials = new LinkedHashMap<>();
            for (Match match : matches) {
                if (match.size() >= STRIPED_MATCH_SIZE) {
                    Position spot = specialSpot(match, cascade == 1 ? swapped : List.of());
                    // A horizontal run gives vertical stripes (clears the column),
                    // and a vertical run gives horizontal stripes (clears the row).
                    newSpecials.putIfAbsent(spot,
                            new StripedCandy(match.getColor(), !match.isHorizontal()));
                }
            }

            Set<Position> toClear = cellsToClear(matches);
            for (Position p : toClear) {
                board.setCandy(p, null);
            }
            score += toClear.size() * POINTS_PER_CANDY * cascade;
            newSpecials.forEach(board::setCandy);

            board.applyGravity();
            board.refill();

            matches = matchFinder.findMatches(board);
            cascade++;
        }
    }

    /**
     * Every cell the matches clear. A special candy can clear cells that hold other
     * special candies, so those are followed too: a stripe that hits another striped
     * candy sets it off. The Set makes sure each cell is cleared and scored once.
     */
    private Set<Position> cellsToClear(List<Match> matches) {
        Set<Position> toClear = new LinkedHashSet<>();
        Deque<Position> pending = new ArrayDeque<>();
        for (Match match : matches) {
            pending.addAll(match.getPositions());
        }
        while (!pending.isEmpty()) {
            Position p = pending.poll();
            if (!toClear.add(p)) {
                continue; // already handled
            }
            Candy candy = board.getCandy(p);
            if (candy != null) {
                // Each candy type decides which cells it clears
                pending.addAll(candy.getCellsToClear(board, p));
            }
        }
        return toClear;
    }

    /** Where a special candy made by this match appears: the swapped cell if it is in the match, else the middle. */
    private static Position specialSpot(Match match, List<Position> swapped) {
        for (Position p : swapped) {
            if (match.getPositions().contains(p)) {
                return p;
            }
        }
        List<Position> positions = match.getPositions();
        return positions.get(positions.size() / 2);
    }

    /** Starts a new game: a fresh board and a score of 0. */
    public void restart() {
        board.reset();
        score = 0;
        notifyBoardChanged();
        notifyScoreChanged();
    }

    public Board getBoard() {
        return board;
    }

    public int getScore() {
        return score;
    }
}
