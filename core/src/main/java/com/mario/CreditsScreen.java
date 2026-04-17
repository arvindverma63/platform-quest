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

public final class CreditsScreen implements Screen {
  private final MarioGame game;
  private final Stage stage = new Stage(new ScreenViewport());

  public CreditsScreen(MarioGame game) {
    this.game = game;
    configure();
  }

  private void configure() {
    Table root = new Table();
    root.setFillParent(true);
    root.pad(48f);
    root.top().left();

    Label title = new Label("Credits", game.assets().skin(), "title");
    title.setFontScale(2.6f);
    root.add(title).left().padBottom(16f).row();

    root.add(new Label("Art base: Kenney CC0 platformer and UI packs", game.assets().skin(), "body")).left().row();
    root.add(new Label("Code and game design: this project", game.assets().skin(), "body")).left().padTop(8f).row();
    root.add(new Label("Goal: a polished side-scroller with responsive UI and campaign flow.", game.assets().skin(), "muted")).left().padTop(8f).row();

    TextButton back = new TextButton("Back", game.assets().skin(), "primary");
    back.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) { game.openTitle(); }
    });
    root.add(back).left().padTop(26f).width(200f).height(58f);
    stage.addActor(root);
  }

  @Override public void show() { Gdx.input.setInputProcessor(stage); }
  @Override public void render(float delta) { ScreenUtils.clear(0.06f, 0.08f, 0.12f, 1f); stage.act(delta); stage.draw(); }
  @Override public void resize(int width, int height) { stage.getViewport().update(width, height, true); }
  @Override public void pause() {}
  @Override public void resume() {}
  @Override public void hide() {}
  @Override public void dispose() { stage.dispose(); }
}
