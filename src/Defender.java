public class Defender extends Player {
    private int tackles;

    public Defender(String name, int jerseyNumber) {
        super(name, jerseyNumber);
        this.tackles = 0;
    }

    public void addTackle() {
        this.tackles++;
    }

    public int getTackles() {
        return tackles;
    }

    @Override
    public String getPosition() {
        return "Defender";
    }
}