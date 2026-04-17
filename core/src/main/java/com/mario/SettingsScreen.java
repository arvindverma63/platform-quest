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

public final class SettingsScreen implements Screen {
  private final MarioGame game;
  private final Stage stage = new Stage(new ScreenViewport());

  public SettingsScreen(MarioGame game) {
    this.game = game;
    configure();
  }

  private void configure() {
    Table root = new Table();
    root.setFillParent(true);
    root.pad(48f);
    root.top().left();

    Label title = new Label("Settings", game.assets().skin(), "title");
    title.setFontScale(2.6f);
    root.add(title).left().padBottom(18f).row();

    TextButton music = new TextButton("", game.assets().skin(), "primary");
    TextButton sfx = new TextButton("", game.assets().skin(), "primary");
    TextButton reset = new TextButton("Reset Save", game.assets().skin(), "primary");
    TextButton back = new TextButton("Back", game.assets().skin(), "primary");

    Runnable refresh = () -> {
      music.setText("Music: " + (game.progress().musicEnabled() ? "On" : "Off"));
      sfx.setText("SFX: " + (game.progress().sfxEnabled() ? "On" : "Off"));
    };
    refresh.run();

    music.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) {
        game.progress().setMusicEnabled(!game.progress().musicEnabled());
        refresh.run();
      }
    });
    sfx.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) {
        game.progress().setSfxEnabled(!game.progress().sfxEnabled());
        refresh.run();
      }
    });
    reset.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) {
        game.progress().reset();
        refresh.run();
      }
    });
    back.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) { game.openTitle(); }
    });

    root.defaults().width(320f).height(60f).padBottom(10f);
    root.add(new Label("Responsive UI, campaign save data, and audio toggles.", game.assets().skin(), "muted")).left().padBottom(22f).row();
    root.add(music).left().row();
    root.add(sfx).left().row();
    root.add(reset).left().row();
    root.add(back).left().padTop(8f).row();
    stage.addActor(root);
  }

  @Override
  public void show() {
    Gdx.input.setInputProcessor(stage);
  }

  @Override
  public void render(float delta) {
    ScreenUtils.clear(0.07f, 0.1f, 0.14f, 1f);
    stage.act(delta);
    stage.draw();
  }

  @Override public void resize(int width, int height) { stage.getViewport().update(width, height, true); }
  @Override public void pause() {}
  @Override public void resume() {}
  @Override public void hide() {}
  @Override public void dispose() { stage.dispose(); }
}
