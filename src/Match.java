public class Match {
    private Team homeTeam;
    private Team awayTeam;
    private int homeGoals;
    private int awayGoals;
    private boolean played;

    public Match(Team homeTeam, Team awayTeam) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.homeGoals = 0;
        this.awayGoals = 0;
        this.played = false;
    }

    public Team getHomeTeam() {
        return homeTeam;
    }

    public Team getAwayTeam() {
        return awayTeam;
    }

    public int getHomeGoals() {
        return homeGoals;
    }

    public int getAwayGoals() {
        return awayGoals;
    }

    public boolean isPlayed() {
        return played;
    }

    public void recordResult(int homeGoals, int awayGoals) {
        if (homeGoals < 0 || awayGoals < 0) {
            throw new InvalidResultException("Goals cannot be negative: " + homeGoals + " - " + awayGoals);
        }
        if (homeTeam == awayTeam) {
            throw new InvalidResultException("A team cannot play against itself.");
        }
        this.homeGoals = homeGoals;
        this.awayGoals = awayGoals;
        this.played = true;
    }

    public String getWinner() {
        if (!played) {
            return "Pending";
        }
        if (homeGoals > awayGoals) {
            return homeTeam.getName();
        }
        if (awayGoals > homeGoals) {
            return awayTeam.getName();
        }
        return "Draw";
    }

    public void finishMatchAndUpdateSuspensions() {
        homeTeam.decrementAllSuspensions();
        awayTeam.decrementAllSuspensions();
    }

    public void displaySummary() {
        if (!played) {
            System.out.println(homeTeam.getName() + " vs " + awayTeam.getName() + " (Scheduled)");
            return;
        }
        System.out.println(homeTeam.getName() + " " + homeGoals + " - " + awayGoals + " " + awayTeam.getName()
                + " | Winner: " + getWinner());
    }
}
