package candycrush.model;

/**
 * Implemented by the views so they get told when the model changes.
 * It's in the model package because the model is what calls it.
 *
 * If we add more events later (for animations), add them as {@code default}
 * methods so the existing views still compile.
 */
public interface GameObserver {

    /** Called once per turn, after all matches and cascades are cleared. */
    void onBoardChanged();

    void onScoreChanged(int score);
}
