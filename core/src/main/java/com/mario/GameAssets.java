package com.mario;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public final class GameAssets {
  public static final String MENU_SKY = "kenney/new-platformer-pack/Sprites/Backgrounds/Default/background_solid_sky.png";
  public static final String MENU_CLOUDS = "kenney/new-platformer-pack/Sprites/Backgrounds/Default/background_clouds.png";
  public static final String MENU_HILLS = "kenney/new-platformer-pack/Sprites/Backgrounds/Default/background_color_hills.png";
  public static final String DESERT_BG = "kenney/new-platformer-pack/Sprites/Backgrounds/Default/background_color_desert.png";
  public static final String FOREST_BG = "kenney/new-platformer-pack/Sprites/Backgrounds/Default/background_color_trees.png";
  public static final String CASTLE_BG = "kenney/background-elements/PNG/Flat/castle_wall.png";
  public static final String CASTLE_TOWER = "kenney/background-elements/PNG/Flat/castle.png";
  public static final String TILE_GRASS = "kenney/new-platformer-pack/Sprites/Tiles/Default/grass.png";
  public static final String TILE_DIRT = "kenney/new-platformer-pack/Sprites/Tiles/Default/brick_brown.png";
  public static final String TILE_STONE = "kenney/new-platformer-pack/Sprites/Tiles/Default/brick_grey.png";
  public static final String TILE_PLANK = "kenney/new-platformer-pack/Sprites/Tiles/Default/block_plank.png";
  public static final String TILE_SPIKES = "kenney/new-platformer-pack/Sprites/Tiles/Default/block_spikes.png";
  public static final String TILE_COIN = "kenney/new-platformer-pack/Sprites/Tiles/Default/block_coin.png";
  public static final String TILE_CHECKPOINT = "kenney/new-platformer-pack/Sprites/Tiles/Default/flag_blue_a.png";
  public static final String ITEM_COIN = "kenney/new-platformer-pack/Sprites/Tiles/Default/coin_gold.png";
  public static final String ITEM_HEART = "kenney/new-platformer-pack/Sprites/Tiles/Default/heart.png";
  public static final String ITEM_MUSHROOM = "kenney/new-platformer-pack/Sprites/Tiles/Default/mushroom_red.png";
  public static final String ITEM_GEM = "kenney/new-platformer-pack/Sprites/Tiles/Default/gem_red.png";
  public static final String ITEM_EXIT = "kenney/new-platformer-pack/Sprites/Tiles/Default/door_open.png";
  public static final String PLAYER_IDLE = "kenney/new-platformer-pack/Sprites/Characters/Default/character_beige_idle.png";
  public static final String PLAYER_WALK_A = "kenney/new-platformer-pack/Sprites/Characters/Default/character_beige_walk_a.png";
  public static final String PLAYER_WALK_B = "kenney/new-platformer-pack/Sprites/Characters/Default/character_beige_walk_b.png";
  public static final String PLAYER_JUMP = "kenney/new-platformer-pack/Sprites/Characters/Default/character_beige_jump.png";
  public static final String PLAYER_HIT = "kenney/new-platformer-pack/Sprites/Characters/Default/character_beige_hit.png";
  public static final String ENEMY_SLIME_A = "kenney/new-platformer-pack/Sprites/Enemies/Default/slime_normal_walk_a.png";
  public static final String ENEMY_SLIME_B = "kenney/new-platformer-pack/Sprites/Enemies/Default/slime_normal_walk_b.png";
  public static final String ENEMY_SLIME_REST = "kenney/new-platformer-pack/Sprites/Enemies/Default/slime_normal_rest.png";
  public static final String ENEMY_BOSS_A = "kenney/new-platformer-pack/Sprites/Enemies/Default/barnacle_attack_a.png";
  public static final String ENEMY_BOSS_B = "kenney/new-platformer-pack/Sprites/Enemies/Default/barnacle_attack_b.png";
  public static final String ENEMY_BOSS_REST = "kenney/new-platformer-pack/Sprites/Enemies/Default/barnacle_attack_rest.png";
  public static final String PROJECTILE = "kenney/new-platformer-pack/Sprites/Tiles/Default/fireball.png";
  public static final String UI_BUTTON_UP = "kenney/ui-pack/PNG/Blue/Default/button_rectangle_depth_gradient.png";
  public static final String UI_BUTTON_DOWN = "kenney/ui-pack/PNG/Blue/Default/button_rectangle_depth_flat.png";
  public static final String UI_PANEL = "kenney/ui-pack/PNG/Blue/Default/button_round_depth_gradient.png";
  public static final String UI_PANEL_LIGHT = "kenney/ui-pack/PNG/Blue/Default/button_round_gradient.png";
  public static final String UI_CHECK_ON = "kenney/ui-pack/PNG/Blue/Default/check_square_color_checkmark.png";
  public static final String UI_CHECK_OFF = "kenney/ui-pack/PNG/Blue/Default/check_square_grey.png";

  private final AssetManager manager = new AssetManager();
  private final BitmapFont font = new BitmapFont();
  private final Skin skin = new Skin();
  private boolean gameplayLoaded;

  public void load() {
    String[] textures = {
        MENU_SKY, MENU_CLOUDS, MENU_HILLS, PLAYER_IDLE,
        UI_BUTTON_UP, UI_BUTTON_DOWN, UI_PANEL, UI_PANEL_LIGHT
    };

    for (String path : textures) {
      manager.load(path, Texture.class);
    }
    manager.finishLoading();

    for (String path : textures) {
      texture(path).setFilter(TextureFilter.Nearest, TextureFilter.Nearest);
    }

    buildSkin();
  }

  public void ensureGameplayLoaded() {
    if (gameplayLoaded) {
      return;
    }
    String[] textures = {
        DESERT_BG, FOREST_BG, CASTLE_BG, CASTLE_TOWER,
        TILE_GRASS, TILE_DIRT, TILE_STONE, TILE_PLANK, TILE_SPIKES, TILE_COIN, TILE_CHECKPOINT,
        ITEM_COIN, ITEM_HEART, ITEM_MUSHROOM, ITEM_GEM, ITEM_EXIT,
        PLAYER_WALK_A, PLAYER_WALK_B, PLAYER_JUMP, PLAYER_HIT,
        ENEMY_SLIME_A, ENEMY_SLIME_B, ENEMY_SLIME_REST,
        ENEMY_BOSS_A, ENEMY_BOSS_B, ENEMY_BOSS_REST,
        PROJECTILE
    };
    for (String path : textures) {
      manager.load(path, Texture.class);
    }
    manager.finishLoading();
    for (String path : textures) {
      texture(path).setFilter(TextureFilter.Nearest, TextureFilter.Nearest);
    }
    gameplayLoaded = true;
  }

  public Texture texture(String path) {
    return manager.get(path, Texture.class);
  }

  public BitmapFont font() {
    return font;
  }

  public Skin skin() {
    return skin;
  }

  public TextureRegionDrawable drawable(String path) {
    return new TextureRegionDrawable(new TextureRegion(texture(path)));
  }

  public void dispose() {
    skin.dispose();
    font.dispose();
    manager.dispose();
  }

  private void buildSkin() {
    TextButton.TextButtonStyle primary = new TextButton.TextButtonStyle();
    primary.up = drawable(UI_BUTTON_UP);
    primary.down = drawable(UI_BUTTON_DOWN);
    primary.over = drawable(UI_PANEL_LIGHT);
    primary.font = font;
    primary.fontColor = com.badlogic.gdx.graphics.Color.WHITE;

    Label.LabelStyle title = new Label.LabelStyle();
    title.font = font;
    title.fontColor = com.badlogic.gdx.graphics.Color.WHITE;

    Label.LabelStyle heading = new Label.LabelStyle();
    heading.font = font;
    heading.fontColor = new com.badlogic.gdx.graphics.Color(0.98f, 0.96f, 0.9f, 1f);

    Label.LabelStyle body = new Label.LabelStyle();
    body.font = font;
    body.fontColor = new com.badlogic.gdx.graphics.Color(0.96f, 0.98f, 1f, 1f);

    Label.LabelStyle muted = new Label.LabelStyle();
    muted.font = font;
    muted.fontColor = new com.badlogic.gdx.graphics.Color(0.78f, 0.84f, 0.95f, 1f);

    skin.add("primary", primary);
    skin.add("title", title);
    skin.add("heading", heading);
    skin.add("body", body);
    skin.add("muted", muted);
    skin.add("panel", drawable(UI_PANEL));
    skin.add("panelLight", drawable(UI_PANEL_LIGHT));
  }
}
