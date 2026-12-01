public interface CardHolder {
    void addRedCard();
    void addYellowCard();
    boolean isSuspended();
    void decrementSuspension();
}