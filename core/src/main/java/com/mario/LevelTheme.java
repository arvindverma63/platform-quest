package com.mario;

import com.badlogic.gdx.graphics.Color;

public enum LevelTheme {
  MEADOW("Meadow Run", GameAssets.MENU_SKY, GameAssets.MENU_CLOUDS, GameAssets.MENU_HILLS, GameAssets.TILE_DIRT, GameAssets.TILE_PLANK, new Color(0.58f, 0.86f, 0.48f, 1f), new Color(0.66f, 0.84f, 0.98f, 1f)),
  DESERT("Sun Dunes", GameAssets.DESERT_BG, GameAssets.MENU_CLOUDS, GameAssets.DESERT_BG, GameAssets.TILE_STONE, GameAssets.TILE_PLANK, new Color(0.98f, 0.84f, 0.38f, 1f), new Color(0.98f, 0.92f, 0.74f, 1f)),
  CASTLE("Castle Keep", GameAssets.CASTLE_BG, GameAssets.MENU_CLOUDS, GameAssets.CASTLE_TOWER, GameAssets.TILE_STONE, GameAssets.TILE_STONE, new Color(0.72f, 0.74f, 0.88f, 1f), new Color(0.17f, 0.18f, 0.28f, 1f));

  public final String worldName;
  public final String skyPath;
  public final String cloudsPath;
  public final String farPath;
  public final String groundPath;
  public final String platformPath;
  public final Color accent;
  public final Color clearColor;

  LevelTheme(String worldName, String skyPath, String cloudsPath, String farPath, String groundPath, String platformPath, Color accent, Color clearColor) {
    this.worldName = worldName;
    this.skyPath = skyPath;
    this.cloudsPath = cloudsPath;
    this.farPath = farPath;
    this.groundPath = groundPath;
    this.platformPath = platformPath;
    this.accent = accent;
    this.clearColor = clearColor;
  }
}
