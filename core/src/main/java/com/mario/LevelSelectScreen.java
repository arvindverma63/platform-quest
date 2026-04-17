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

public final class LevelSelectScreen implements Screen {
  private final MarioGame game;
  private final Stage stage = new Stage(new ScreenViewport());

  public LevelSelectScreen(MarioGame game) {
    this.game = game;
    configure();
  }

  private void configure() {
    Table root = new Table();
    root.setFillParent(true);
    root.pad(42f);
    root.top().left();

    Label title = new Label("Choose a Level", game.assets().skin(), "title");
    title.setFontScale(2.6f);
    root.add(title).left().padBottom(12f).row();

    Label subtitle = new Label("Locked stages open as you clear the campaign.", game.assets().skin(), "muted");
    root.add(subtitle).left().padBottom(28f).row();

    Table grid = new Table();
    grid.defaults().width(300f).height(78f).pad(8f);

    for (LevelDefinition level : LevelRepository.all()) {
      boolean unlocked = game.progress().isUnlocked(level.index);
      TextButton button = new TextButton(
          (unlocked ? "Stage " : "Locked: ") + (level.index + 1) + " - " + level.title,
          game.assets().skin(),
          "primary");
      button.setDisabled(!unlocked);
      button.addListener(new ClickListener() {
        @Override public void clicked(InputEvent event, float x, float y) {
          if (unlocked) {
            game.openGameplay(level.index);
          }
        }
      });
      grid.add(button).row();
    }

    TextButton back = new TextButton("Back", game.assets().skin(), "primary");
    back.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) { game.openTitle(); }
    });

    root.add(grid).left().padBottom(20f).row();
    root.add(back).left().width(200f).height(58f);
    stage.addActor(root);
  }

  @Override
  public void show() {
    Gdx.input.setInputProcessor(stage);
  }

  @Override
  public void render(float delta) {
    ScreenUtils.clear(0.11f, 0.13f, 0.2f, 1f);
    stage.act(delta);
    stage.draw();
  }

  @Override public void resize(int width, int height) { stage.getViewport().update(width, height, true); }
  @Override public void pause() {}
  @Override public void resume() {}
  @Override public void hide() {}
  @Override public void dispose() { stage.dispose(); }
}
