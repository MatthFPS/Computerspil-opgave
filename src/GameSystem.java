public class GameSystem {
    private Game[] games;
    private Player[] players;
    private int gameCount;
    private int playerCount;

    public GameSystem(int maxGames, int maxPlayers) {
        this.games = new Game[maxGames];
        this.players = new Player[maxPlayers];
        this.gameCount = 0;
        this.playerCount = 0;
    }

    // Tilføj nyt spil
    public void addGame(Game game) {
        if (game == null) {
            System.out.println("Fejl: Spillet er null og kan ikke tilføjes.");
            return;
        }

        if (gameCount < games.length) {
            games[gameCount++] = game;
            System.out.println("Spil tilføjet: " + game.getTitle());
        } else {
            System.out.println("Ingen plads til flere spil!");
        }
    }

    // Tilføj ny spiller
    public void addPlayer(Player player) {
        if (player == null) {
            System.out.println("Fejl: Spilleren er null og kan ikke tilføjes.");
            return;
        }

        if (playerCount < players.length) {
            players[playerCount++] = player;
            System.out.println("Spiller tilføjet: " + player.getName());
        } else {
            System.out.println("Ingen plads til flere spillere!");
        }
    }

    // Vis alle spil
    public void displayAllGames() {
        System.out.println("---- Alle spil ----");
        if (gameCount == 0) {
            System.out.println("Ingen spil registreret endnu.");
            return;
        }

        for (int i = 0; i < gameCount; i++) {
            games[i].displayDetails();
        }
    }

    // Vis alle spillere
    public void displayAllPlayers() {
        System.out.println("---- Alle spillere ----");
        if (playerCount == 0) {
            System.out.println("Ingen spillere registreret endnu.");
            return;
        }

        for (int i = 0; i < playerCount; i++) {
            players[i].displayDetails();
        }
    }

    // Find spil efter ID
    public Game findGameById(int id) {
        for (int i = 0; i < gameCount; i++) {
            if (games[i].getGameId() == id) {
                return games[i];
            }
        }
        System.out.println("Intet spil fundet med ID: " + id);
        return null;
    }

    // Find spiller efter ID
    public Player findPlayerById(int id) {
        for (int i = 0; i < playerCount; i++) {
            if (players[i].getPlayerId() == id) {
                return players[i];
            }
        }
        System.out.println("Ingen spiller fundet med ID: " + id);
        return null;
    }

    // Opdater spillers score
    public void updatePlayerScore(int playerId, double newScore) {
        Player p = findPlayerById(playerId);
        if (p != null) {
            p.updateScore(newScore);
            System.out.println("Score opdateret for " + p.getName() + " til " + newScore);
        } else {
            System.out.println("Kunne ikke opdatere score - spiller ikke fundet.");
        }
    }

    // Beregn samlet indtjening
    public double calculateTotalRevenue() {
        double total = 0;
        for (int i = 0; i < gameCount; i++) {
            total += games[i].getPrice();
        }
        return total;
    }

    // Find spiller med højeste score
    public Player findTopScoringPlayer() {
        if (playerCount == 0) {
            System.out.println("Ingen spillere i systemet endnu.");
            return null;
        }

        Player top = players[0];
        for (int i = 1; i < playerCount; i++) {
            if (players[i].getScore() > top.getScore()) {
                top = players[i];
            }
        }

        System.out.println("Topscorer: " + top.getName() + " (" + top.getScore() + " point)");
        return top;
    }
}
