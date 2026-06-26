package org.example.part1.tesk1;

public class Player {
    private int id;
    private String name;
    private int totalScore;

    public Player(String name){
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Player{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", totalScore=" + totalScore +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(int totalScore) {
        this.totalScore = totalScore;
    }

    public void addScore(int score){
        totalScore+=score;
    }

    public String getInfo(Player player) {
        return "Player name: " + player.getName()
                +"\nPlayer id: "+player.getId()
                +"\nPlayer total score: "+player.getTotalScore();
    }


}
