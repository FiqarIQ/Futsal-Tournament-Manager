import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Home Team name: ");
        String homeName = scanner.nextLine().trim();
        System.out.print("Enter Away Team name: ");
        String awayName = scanner.nextLine().trim();
        System.out.print("Max players per team: ");
        int maxPlayers = Integer.parseInt(scanner.nextLine().trim());

        Team homeTeam = new Team(homeName, maxPlayers);
        Team awayTeam = new Team(awayName, maxPlayers);
        Match currentMatch = new Match(homeTeam, awayTeam);

        boolean running = true;
        while (running) {
            System.out.println("\n=== Futsal Tournament Manager ===");
            System.out.println("1. Add player to team");
            System.out.println("2. Give yellow card");
            System.out.println("3. Give red card");
            System.out.println("4. Display teams");
            System.out.println("5. Record match result");
            System.out.println("6. Finish match & decrement suspensions");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> addPlayerMenu(scanner, homeTeam, awayTeam);
                case 2 -> giveCardMenu(scanner, homeTeam, awayTeam, true);
                case 3 -> giveCardMenu(scanner, homeTeam, awayTeam, false);
                case 4 -> {
                    homeTeam.displayPlayers();
                    awayTeam.displayPlayers();
                    currentMatch.displaySummary();
                }
                case 5 -> recordResultMenu(scanner, currentMatch);
                case 6 -> {
                    currentMatch.finishMatchAndUpdateSuspensions();
                    System.out.println("Match finished and suspensions updated.");
                }
                case 0 -> running = false;
                default -> System.out.println("Unknown option.");
            }
        }

        scanner.close();
    }

    private static void addPlayerMenu(Scanner scanner, Team homeTeam, Team awayTeam) {
        Team target = chooseTeam(scanner, homeTeam, awayTeam);
        System.out.print("Player name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Jersey number: ");
        int jersey = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Position (1=GK, 2=FWD, 3=DEF): ");
        int pos = Integer.parseInt(scanner.nextLine().trim());

        Player player = switch (pos) {
            case 1 -> new Goalkeeper(name, jersey);
            case 2 -> new Forward(name, jersey);
            default -> new Defender(name, jersey);
        };

        try {
            target.addPlayer(player);
            System.out.println("Player added.");
        } catch (TeamFullException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void giveCardMenu(Scanner scanner, Team homeTeam, Team awayTeam, boolean yellow) {
        Team target = chooseTeam(scanner, homeTeam, awayTeam);
        System.out.print("Jersey number: ");
        int jersey = Integer.parseInt(scanner.nextLine().trim());
        Player player = target.findPlayerByJersey(jersey);
        if (player == null) {
            System.out.println("Player not found.");
            return;
        }
        if (yellow) {
            player.addYellowCard();
            System.out.println("Yellow card recorded.");
        } else {
            player.addRedCard();
            System.out.println("Red card recorded.");
        }
    }

    private static void recordResultMenu(Scanner scanner, Match match) {
        System.out.print("Home goals: ");
        int homeGoals = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Away goals: ");
        int awayGoals = Integer.parseInt(scanner.nextLine().trim());

        try {
            match.recordResult(homeGoals, awayGoals);
            match.displaySummary();
        } catch (InvalidResultException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static Team chooseTeam(Scanner scanner, Team homeTeam, Team awayTeam) {
        System.out.print("Team (1=" + homeTeam.getName() + ", 2=" + awayTeam.getName() + "): ");
        int t = Integer.parseInt(scanner.nextLine().trim());
        return (t == 2) ? awayTeam : homeTeam;
    }
}