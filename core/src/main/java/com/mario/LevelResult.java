package com.mario;

public final class LevelResult {
  public final LevelDefinition level;
  public final boolean victory;
  public final int score;
  public final int coins;
  public final int lives;
  public final int timeLeft;
  public final String summary;

  public LevelResult(LevelDefinition level, boolean victory, int score, int coins, int lives, int timeLeft, String summary) {
    this.level = level;
    this.victory = victory;
    this.score = score;
    this.coins = coins;
    this.lives = lives;
    this.timeLeft = timeLeft;
    this.summary = summary;
  }
}
