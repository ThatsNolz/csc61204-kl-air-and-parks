package cityair.strategy;

/**
 * The audiences offered in the view, each bound to its own {@link AdviceStrategy} object.
 * Adding an audience means adding one strategy class and one constant; callers are unchanged.
 */
public enum AdviceProfile {
    GENERAL("General public", new GeneralPublicAdvice(), 0),
    CHILDREN("Children", new ChildrenAdvice(), 1),
    OLDER_ADULTS("Older adults", new OlderAdultsAdvice(), 1);

    private final String label;
    private final AdviceStrategy strategy;
    private final int sensitivityWeight;

    AdviceProfile(String label, AdviceStrategy strategy, int sensitivityWeight) {
        this.label = label;
        this.strategy = strategy;
        this.sensitivityWeight = sensitivityWeight;
    }

    /** Returns the strategy for this audience. */
    public AdviceStrategy strategy() { return strategy; }

    /** Returns the exposure sensitivity weight applied by the activity planner. */
    public int sensitivityWeight() { return sensitivityWeight; }

    /** Returns the label used by the view. */
    @Override public String toString() { return label; }
}
