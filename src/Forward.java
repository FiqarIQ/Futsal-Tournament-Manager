public class Forward extends Player {
    private int goals;

    public Forward(String name, int jerseyNumber) {
        super(name, jerseyNumber);
        this.goals = 0;
    }

    public void addGoal() {
        this.goals++;
    }

    public int getGoals() {
        return goals;
    }

    @Override
    public String getPosition() {
        return "Forward";
    }
}