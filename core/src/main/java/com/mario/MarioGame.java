package com.mario;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;

public class MarioGame extends Game {
  private GameAssets assets;
  private ProgressStore progress;
  private Screen pendingScreen;

  @Override
  public void create() {
    assets = new GameAssets();
    assets.load();
    progress = new ProgressStore();
    setScreen(new TitleScreen(this));
  }

  public GameAssets assets() {
    return assets;
  }

  public ProgressStore progress() {
    return progress;
  }

  public void openTitle() {
    transition(new TitleScreen(this));
  }

  public void openLevelSelect() {
    transition(new LevelSelectScreen(this));
  }

  public void openGameplay(int levelIndex) {
    assets.ensureGameplayLoaded();
    transition(new GameplayScreen(this, LevelRepository.byIndex(levelIndex)));
  }

  public void openSettings() {
    transition(new SettingsScreen(this));
  }

  public void openCredits() {
    transition(new CreditsScreen(this));
  }

  public void openResults(LevelResult result) {
    transition(new ResultsScreen(this, result));
  }

  public void transition(Screen next) {
    if (getScreen() == null) {
      setScreen(next);
    } else {
      pendingScreen = next;
    }
  }

  @Override
  public void render() {
    super.render();
    if (pendingScreen != null) {
      Screen next = pendingScreen;
      pendingScreen = null;
      Screen current = getScreen();
      if (current != null) {
        current.hide();
        current.dispose();
      }
      setScreen(next);
    }
  }

  @Override
  public void dispose() {
    Screen current = getScreen();
    if (current != null) {
      current.hide();
      current.dispose();
    }
    if (assets != null) {
      assets.dispose();
    }
  }
}
