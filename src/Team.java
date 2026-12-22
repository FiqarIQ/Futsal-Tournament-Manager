import java.util.ArrayList;
import java.util.List;

public class Team {
    private String name;
    private List<Player> players;
    private int maxPlayers;

    public Team(String name, int maxPlayers) {
        this.name = name;
        this.maxPlayers = maxPlayers;
        this.players = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void addPlayer(Player player) throws TeamFullException {
        if (this.players.size() >= this.maxPlayers) {
            throw new TeamFullException("Team " + this.name + " is full. Maximum players: " + this.maxPlayers);
        }
        this.players.add(player);
    }

    public Player findPlayerByJersey(int jerseyNumber) {
        for (Player player : this.players) {
            if (player.getJerseyNumber() == jerseyNumber) {
                return player;
            }
        }
        return null;
    }

    public void decrementAllSuspensions() {
        for (Player player : this.players) {
            player.decrementSuspension();
        }
    }

    public void displayPlayers() {
        System.out.println("Team: " + this.name + " (" + this.players.size() + "/" + this.maxPlayers + ")");
        for (Player player : this.players) {
            String status = player.isSuspended()
                    ? "Suspended (" + player.getSuspensionMatches() + " match(es))"
                    : "Available";
            System.out.println("- #" + player.getJerseyNumber() + " " + player.getName()
                    + " | " + player.getPosition() + " | " + status);
        }
    }
}