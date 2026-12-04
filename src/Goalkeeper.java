public class Goalkeeper extends Player {
    private int saves;

    public Goalkeeper(String name, int jerseyNumber) {
        super(name, jerseyNumber);
        this.saves = 0;
    }

    public void addSave() {
        this.saves++;
    }

    public int getSaves() {
        return saves;
    }

    @Override
    public String getPosition() {
        return "Goalkeeper";
    }
}