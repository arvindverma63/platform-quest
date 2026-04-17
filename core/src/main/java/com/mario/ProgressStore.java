package com.mario;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;

public final class ProgressStore {
  private static final String PREF_NAME = "platform-quest-progress";
  private static final String KEY_HIGHEST_UNLOCKED = "highestUnlocked";
  private static final String KEY_BEST_SCORE = "bestScore";
  private static final String KEY_TOTAL_COINS = "totalCoins";
  private static final String KEY_MUSIC = "music";
  private static final String KEY_SFX = "sfx";

  private final Preferences prefs;

  public ProgressStore() {
    prefs = Gdx.app.getPreferences(PREF_NAME);
  }

  public int highestUnlockedLevel() {
    return prefs.getInteger(KEY_HIGHEST_UNLOCKED, 0);
  }

  public boolean isUnlocked(int levelIndex) {
    return levelIndex <= highestUnlockedLevel();
  }

  public void unlockLevel(int levelIndex) {
    if (levelIndex > highestUnlockedLevel()) {
      prefs.putInteger(KEY_HIGHEST_UNLOCKED, levelIndex);
      flush();
    }
  }

  public int bestScore() {
    return prefs.getInteger(KEY_BEST_SCORE, 0);
  }

  public void setBestScore(int score) {
    if (score > bestScore()) {
      prefs.putInteger(KEY_BEST_SCORE, score);
      flush();
    }
  }

  public int totalCoins() {
    return prefs.getInteger(KEY_TOTAL_COINS, 0);
  }

  public void addCoins(int coins) {
    prefs.putInteger(KEY_TOTAL_COINS, totalCoins() + Math.max(0, coins));
    flush();
  }

  public boolean musicEnabled() {
    return prefs.getBoolean(KEY_MUSIC, true);
  }

  public void setMusicEnabled(boolean enabled) {
    prefs.putBoolean(KEY_MUSIC, enabled);
    flush();
  }

  public boolean sfxEnabled() {
    return prefs.getBoolean(KEY_SFX, true);
  }

  public void setSfxEnabled(boolean enabled) {
    prefs.putBoolean(KEY_SFX, enabled);
    flush();
  }

  public void reset() {
    prefs.clear();
    flush();
  }

  private void flush() {
    prefs.flush();
  }
}
