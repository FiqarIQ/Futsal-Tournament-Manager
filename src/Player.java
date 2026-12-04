public abstract class Player implements CardHolder {

    private String name;
    private int jerseyNumber;
    private int yellowCards;
    private int redCards;
    private int suspensionMatches;

    public Player(String name, int jerseyNumber) {
        this.name = name;
        this.jerseyNumber = jerseyNumber;
        this.yellowCards = 0;
        this.redCards = 0;
        this.suspensionMatches = 0;
    }

    public String getName() {
        return name;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }

    public int getYellowCards() {
        return yellowCards;
    }

    public int getRedCards() {
        return redCards;
    }

    public int getSuspensionMatches() {
        return suspensionMatches;
    }

    public abstract String getPosition();

    @Override
    public void addYellowCard() {
        this.yellowCards++;
        if (this.yellowCards >= 2) {
            this.suspensionMatches++;
            this.yellowCards = 0;
        }
    }

    @Override
    public void addRedCard() {
        this.redCards++;
        this.suspensionMatches += 2;
    }

    @Override
    public boolean isSuspended() {
        return this.suspensionMatches > 0;
    }

    @Override
    public void decrementSuspension() {
        if (this.suspensionMatches > 0) {
            this.suspensionMatches--;
        }
    }
}