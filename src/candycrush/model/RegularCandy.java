package candycrush.model;

import java.util.List;

/** A normal candy. When matched, it only clears its own cell. */
public class RegularCandy extends Candy {

    public RegularCandy(CandyColor color) {
        super(color);
    }

    @Override
    public List<Position> getCellsToClear(Board board, Position pos) {
        return List.of(pos);
    }
}
