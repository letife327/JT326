package org.example.part1.tesk1;

public class Main {

    public static void main(String[] args) {
        ScoreSystem scoreSystem  =new ScoreSystem();

        Player player1 = new Player("Saleh");
        Player player2 = new Player("Rza");
        Player player3 = new Player("Azada");

        scoreSystem.addPlayer(player1);
        scoreSystem.addPlayer(player2);
        scoreSystem.addPlayer(player3);

        Game game1 = new Game(1, "Angry Birds",30,"MEDIUM");
        Game game2 = new Game(2, "Pubg",50,"HARD");
        Game game3 = new Game(3, "Subway Surf",20,"EASY");

        scoreSystem.playGame(player1,game1);
        scoreSystem.playGame(player2,game2);
        scoreSystem.playGame(player3,game3);

        scoreSystem.showLeaderboard();

       scoreSystem.findPlayerByName(0);
    }
}
