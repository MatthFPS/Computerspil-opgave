public class Main {
    public static void main(String[] args) {
        GameSystem system = new GameSystem(5, 5);


        system.addGame(new Game(1, "Battlefield 6", "FPS", 499.95));
        system.addGame(new Game(2, "Sea of Thieves", "Sandbox", 300.00));

        // Users
        system.addPlayer(new Player(1, "Matthew", 21, 1500));
        system.addPlayer(new Player(2, "Bob", 19, 2300));

        system.displayAllGames();
        system.displayAllPlayers();

        // Opdater score
        system.updatePlayerScore(1, 2500);

        // Top User
        Player top = system.findTopScoringPlayer();
        System.out.println("Topscorer: " + top.getName() + " med " + top.getScore() + " point.");

        // Samlet indtjening
        System.out.println("Total revenue: " + system.calculateTotalRevenue() + " DKK");
    }
}
