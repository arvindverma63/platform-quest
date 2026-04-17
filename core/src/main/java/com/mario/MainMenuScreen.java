package com.mario;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class MainMenuScreen implements Screen {
  private final SpriteBatch batch = new SpriteBatch();
  private final Stage stage = new Stage(new ScreenViewport
    (), batch);
  private final BitmapFont font = new BitmapFont();
  private final GlyphLayout layout = new GlyphLayout();
  private final Skin skin = new Skin();

  private final Texture sky = texture("kenney/new-platformer-pack/Sprites/Backgrounds/Default/background_solid_sky.png");
  private final Texture clouds = texture("kenney/new-platformer-pack/Sprites/Backgrounds/Default/background_clouds.png");
  private final Texture hills = texture("kenney/new-platformer-pack/Sprites/Backgrounds/Default/background_color_hills.png");
  private final Texture grass = texture("kenney/new-platformer-pack/Sprites/Tiles/Default/grass.png");
  private final Texture coin = texture("kenney/new-platformer-pack/Sprites/Tiles/Default/hud_coin.png");
  private final Texture heart = texture("kenney/new-platformer-pack/Sprites/Tiles/Default/hud_heart.png");
  private final Texture player = texture("kenney/new-platformer-pack/Sprites/Characters/Default/character_beige_idle.png");
  private final Texture buttonUp = texture("kenney/ui-pack/PNG/Blue/Default/button_rectangle_depth_gradient.png");
  private final Texture buttonDown = texture("kenney/ui-pack/PNG/Blue/Default/button_rectangle_depth_flat.png");
  private final Texture panel = texture("kenney/ui-pack/PNG/Blue/Default/button_round_depth_gradient.png");
  private final TextureRegionDrawable buttonUpDrawable = new TextureRegionDrawable(new TextureRegion(buttonUp));
  private final TextureRegionDrawable buttonDownDrawable = new TextureRegionDrawable(new TextureRegion(buttonDown));
  private final TextureRegionDrawable panelDrawable = new TextureRegionDrawable(new TextureRegion(panel));

  private final Label titleLabel;
  private final Label subtitleLabel;
  private final Label statLabel;

  private float elapsed;

  public MainMenuScreen() {
    font.getData().setScale(1.15f);

    skin.add("default-font", font);
    TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
    buttonStyle.up = buttonUpDrawable;
    buttonStyle.down = buttonDownDrawable;
    buttonStyle.over = buttonDownDrawable;
    buttonStyle.font = font;
    buttonStyle.fontColor = Color.WHITE;
    skin.add("default", buttonStyle);

    Label.LabelStyle titleStyle = new Label.LabelStyle();
    titleStyle.font = font;
    titleStyle.fontColor = Color.WHITE;
    skin.add("title", titleStyle);

    Label.LabelStyle subtitleStyle = new Label.LabelStyle();
    subtitleStyle.font = font;
    subtitleStyle.fontColor = new Color(0.95f, 0.95f, 1f, 0.95f);
    skin.add("subtitle", subtitleStyle);

    Label.LabelStyle statStyle = new Label.LabelStyle();
    statStyle.font = font;
    statStyle.fontColor = Color.WHITE;
    skin.add("stat", statStyle);

    titleLabel = new Label("Platform Quest", skin, "title");
    subtitleLabel = new Label("Jump, dash, and explore with a cleaner UI.", skin, "subtitle");
    statLabel = new Label("World 1-1  |  3 lives  |  12 coins", skin, "stat");
    titleLabel.setFontScale(2.4f);
    subtitleLabel.setFontScale(1.05f);
    titleLabel.setAlignment(Align.left);
    subtitleLabel.setAlignment(Align.left);
    statLabel.setAlignment(Align.left);

    TextButton play = new TextButton("Play", skin);
    TextButton editor = new TextButton("Level Editor", skin);
    TextButton options = new TextButton("Options", skin);

    play.setSize(280f, 74f);
    editor.setSize(280f, 74f);
    options.setSize(280f, 74f);

    play.setPosition(120f, 210f);
    editor.setPosition(120f, 120f);
    options.setPosition(120f, 30f);

    play.addListener(new ClickListener() {
      @Override
      public void clicked(InputEvent event, float x, float y) {
        statLabel.setText("Play pressed. Next step: wire the actual level.");
      }
    });
    editor.addListener(new ClickListener() {
      @Override
      public void clicked(InputEvent event, float x, float y) {
        statLabel.setText("Level editor placeholder ready.");
      }
    });
    options.addListener(new ClickListener() {
      @Override
      public void clicked(InputEvent event, float x, float y) {
        statLabel.setText("Options screen placeholder ready.");
      }
    });

    stage.addActor(titleLabel);
    stage.addActor(subtitleLabel);
    stage.addActor(statLabel);
    stage.addActor(play);
    stage.addActor(editor);
    stage.addActor(options);
  }

  @Override
  public void show() {
    Gdx.input.setInputProcessor(stage);
  }

  @Override
  public void render(float delta) {
    elapsed += delta;
    ScreenUtils.clear(0.13f, 0.21f, 0.38f, 1f);

    int width = Gdx.graphics.getWidth();
    int height = Gdx.graphics.getHeight();
    batch.begin();
    batch.draw(sky, 0f, 0f, width, height);
    batch.draw(clouds, 0f, height * 0.58f, width, height * 0.42f);
    batch.draw(hills, 0f, 0f, width, height * 0.55f);

    float grassY = 72f;
    float tileWidth = 64f;
    for (int i = -1; i < width / tileWidth + 2; i++) {
      batch.draw(grass, i * tileWidth, grassY, tileWidth, tileWidth);
    }

    batch.draw(player, width * 0.61f, height * 0.18f + (float) Math.sin(elapsed * 2f) * 8f, 320f, 320f);

    batch.draw(coin, width * 0.72f, height * 0.76f, 48f, 48f);
    batch.draw(heart, width * 0.72f, height * 0.69f, 48f, 48f);

    font.setColor(Color.WHITE);
    layout.setText(font, "120", Color.WHITE, 0, Align.left, false);
    layout.setText(font, "3", Color.WHITE, 0, Align.left, false);
    font.draw(batch, layout, width * 0.78f, height * 0.80f);
    font.draw(batch, layout, width * 0.78f, height * 0.73f);

    batch.end();

    titleLabel.setPosition(120f, height * 0.84f - 120f);
    subtitleLabel.setPosition(120f, height * 0.84f - 170f);
    statLabel.setPosition(120f, 92f);
    stage.act(delta);
    stage.draw();

    Gdx.graphics.setTitle("Platform Quest - " + Math.round(Gdx.graphics.getFramesPerSecond()) + " FPS");
  }

  @Override
  public void resize(int width, int height) {
    stage.getViewport().update(width, height, true);
  }

  @Override
  public void pause() {
  }

  @Override
  public void resume() {
  }

  @Override
  public void hide() {
  }

  @Override
  public void dispose() {
    stage.dispose();
    batch.dispose();
    font.dispose();
    skin.dispose();
    sky.dispose();
    clouds.dispose();
    hills.dispose();
    grass.dispose();
    coin.dispose();
    heart.dispose();
    player.dispose();
    buttonUp.dispose();
    buttonDown.dispose();
    panel.dispose();
  }

  private static Texture texture(String path) {
    return new Texture(Gdx.files.internal(path));
  }
}
