package org.example.part1.tesk1;

public class Game {
    private  int id;
    private String name;
    private int baseScore;
    private String difficulty;

    public Game(int id,String name,int baseScore,String difficulty){
        this.id = id;
        this.name=name;
        this.baseScore= baseScore;
        this.difficulty = difficulty;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBaseScore() {
        return baseScore;
    }

    public void setBaseScore(int baseScore) {
        this.baseScore = baseScore;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public int calculateScore(String difficulty){
        if(difficulty.equals("EASY")){
            return baseScore;
        }else if(difficulty.equals("MEDIUM")){
            return baseScore*2;
        }else if(difficulty.equals("HARD")){
            return baseScore*3;
        }
        return -1;
    }

}
