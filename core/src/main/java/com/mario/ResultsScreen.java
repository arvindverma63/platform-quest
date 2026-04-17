package com.mario;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public final class ResultsScreen implements Screen {
  private final MarioGame game;
  private final LevelResult result;
  private final Stage stage = new Stage(new ScreenViewport());

  public ResultsScreen(MarioGame game, LevelResult result) {
    this.game = game;
    this.result = result;
    configure();
  }

  private void configure() {
    Table root = new Table();
    root.setFillParent(true);
    root.pad(48f);
    root.top().left();

    Label title = new Label(result.victory ? "Level Complete" : "Game Over", game.assets().skin(), "title");
    title.setFontScale(2.8f);
    root.add(title).left().padBottom(12f).row();

    root.add(new Label(result.level.title, game.assets().skin(), "heading")).left().row();
    root.add(new Label(result.summary, game.assets().skin(), "body")).left().padTop(10f).row();
    root.add(new Label("Score: " + result.score + "   Coins: " + result.coins + "   Lives: " + result.lives + "   Time: " + result.timeLeft,
        game.assets().skin(), "muted")).left().padTop(10f).row();

    Table row = new Table();
    TextButton continueButton = new TextButton(result.victory ? "Continue" : "Retry", game.assets().skin(), "primary");
    TextButton select = new TextButton("Level Select", game.assets().skin(), "primary");
    TextButton titleButton = new TextButton("Title Screen", game.assets().skin(), "primary");

    continueButton.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) {
        if (result.victory) {
          int nextIndex = Math.min(result.level.index + 1, LevelRepository.size() - 1);
          if (nextIndex == result.level.index) {
            game.openCredits();
          } else {
            game.openGameplay(nextIndex);
          }
        } else {
          game.openGameplay(result.level.index);
        }
      }
    });

    select.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) { game.openLevelSelect(); }
    });
    titleButton.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) { game.openTitle(); }
    });

    row.defaults().width(220f).height(58f).padRight(12f);
    row.add(continueButton);
    row.add(select);
    row.add(titleButton);
    root.add(row).left().padTop(24f);
    stage.addActor(root);
  }

  @Override public void show() { Gdx.input.setInputProcessor(stage); }
  @Override public void render(float delta) { ScreenUtils.clear(0.08f, 0.06f, 0.08f, 1f); stage.act(delta); stage.draw(); }
  @Override public void resize(int width, int height) { stage.getViewport().update(width, height, true); }
  @Override public void pause() {}
  @Override public void resume() {}
  @Override public void hide() {}
  @Override public void dispose() { stage.dispose(); }
}
