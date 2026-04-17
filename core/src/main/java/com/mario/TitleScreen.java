package com.mario;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public final class TitleScreen implements Screen {
  private final MarioGame game;
  private final SpriteBatch batch = new SpriteBatch();
  private final Stage stage = new Stage(new ScreenViewport());
  private final BitmapFont font = new BitmapFont();

  public TitleScreen(MarioGame game) {
    this.game = game;
    configureStage();
  }

  private void configureStage() {
    Label title = new Label("Platform Quest", game.assets().skin(), "title");
    title.setFontScale(3f);

    Label subtitle = new Label("A fast, polished platformer with campaign progression.", game.assets().skin(), "muted");
    subtitle.setFontScale(1.1f);

    TextButton play = new TextButton("Start Adventure", game.assets().skin(), "primary");
    TextButton select = new TextButton("Level Select", game.assets().skin(), "primary");
    TextButton settings = new TextButton("Settings", game.assets().skin(), "primary");
    TextButton credits = new TextButton("Credits", game.assets().skin(), "primary");

    play.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) { game.openLevelSelect(); }
    });
    select.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) { game.openLevelSelect(); }
    });
    settings.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) { game.openSettings(); }
    });
    credits.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) { game.openCredits(); }
    });

    Table card = new Table();
    card.setBackground(game.assets().drawable(GameAssets.UI_PANEL));
    card.pad(24f);
    card.defaults().width(280f).height(60f).padTop(6f);
    card.add(play).row();
    card.add(select).row();
    card.add(settings).row();
    card.add(credits).row();

    Table root = new Table();
    root.setFillParent(true);
    root.pad(48f);
    root.add(title).top().left().padBottom(10f).row();
    root.add(subtitle).left().padBottom(26f).row();
    root.add(card).left().width(340f).top().expandY().padTop(20f);
    stage.addActor(root);

    Image hero = new Image(new TextureRegionDrawable(new com.badlogic.gdx.graphics.g2d.TextureRegion(game.assets().texture(GameAssets.PLAYER_IDLE))));
    hero.setSize(240f, 240f);
    hero.setPosition(860f, 250f);
    stage.addActor(hero);

    Label stats = new Label("Unlocked worlds: " + (game.progress().highestUnlockedLevel() + 1) + "/" + LevelRepository.size(),
        game.assets().skin(), "body");
    stats.setPosition(48f, 24f);
    stage.addActor(stats);
  }

  @Override
  public void show() {
    Gdx.input.setInputProcessor(stage);
  }

  @Override
  public void render(float delta) {
    ScreenUtils.clear(0.08f, 0.12f, 0.18f, 1f);
    batch.begin();
    batch.draw(game.assets().texture(GameAssets.MENU_SKY), 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    batch.draw(game.assets().texture(GameAssets.MENU_CLOUDS), 0, Gdx.graphics.getHeight() * 0.56f, Gdx.graphics.getWidth(), Gdx.graphics.getHeight() * 0.44f);
    batch.draw(game.assets().texture(GameAssets.MENU_HILLS), 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight() * 0.6f);
    batch.end();
    stage.act(delta);
    stage.draw();
    Gdx.graphics.setTitle("Platform Quest");
  }

  @Override public void resize(int width, int height) { stage.getViewport().update(width, height, true); }
  @Override public void pause() {}
  @Override public void resume() {}
  @Override public void hide() {}
  @Override public void dispose() { stage.dispose(); batch.dispose(); font.dispose(); }
}
