package candycrush.model;

import java.util.List;

/** A straight run of 3 or more same-colored candies. */
public class Match {

    private final List<Position> positions;
    private final CandyColor color;

    public Match(List<Position> positions, CandyColor color) {
        this.positions = List.copyOf(positions);
        this.color = color;
    }

    public int size() {
        return positions.size();
    }

    public List<Position> getPositions() {
        return positions;
    }

    /** True if the run goes left to right; false if it goes top to bottom. */
    public boolean isHorizontal() {
        return positions.get(0).row() == positions.get(1).row();
    }

    public CandyColor getColor() {
        return color;
    }

    @Override
    public String toString() {
        return "Match" + positions + " " + color;
    }
}
