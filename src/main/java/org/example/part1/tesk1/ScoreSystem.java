package org.example.part1.tesk1;

public class ScoreSystem {
    public static Player[] arr = new Player[20];
    static int count = 0;

    public void addPlayer(Player player) {
        player.setId(count);
        arr[count] = player;
        count++;
    }

    public void playGame(Player player, Game game) {
        int score = game.calculateScore(game.getDifficulty());
        player.addScore(score);
        System.out.println(player.getName() +
                " played " + game.getName() +
                " and got " + score + " points");
    }

    public void showLeaderboard() {
        System.out.println("----->Leader Board<------");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == null) {
                break;
            }
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] == null) continue;
                if (arr[i].getTotalScore() < arr[j].getTotalScore()) {   //coxdan aza
                    Player player = arr[i];
                    arr[i] = arr[j];
                    arr[j] = player;
                }
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == null) break;
            System.out.println(arr[i].getName() + " - " + arr[i].getTotalScore());
        }
    }

    public void findPlayerByName(int id) {
        for (int i = 0; i < arr.length; i++) {

            if (arr[i].getId() == id) {
                System.out.println("Player id: " + arr[i].getId()
                        + "\nPlayer name: " + arr[i].getName()
                        + "\nPlayer total score: " + arr[i].getTotalScore());
                break;
            }
        }


    }

}
