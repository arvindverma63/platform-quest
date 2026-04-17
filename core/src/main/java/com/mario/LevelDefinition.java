package com.mario;

import java.util.Arrays;

public final class LevelDefinition {
  public final int index;
  public final String id;
  public final String title;
  public final String subtitle;
  public final LevelTheme theme;
  public final String[] rows;
  public final int timeLimitSeconds;
  public final boolean bossLevel;

  public LevelDefinition(int index, String id, String title, String subtitle, LevelTheme theme, int timeLimitSeconds, boolean bossLevel, String[] rows) {
    this.index = index;
    this.id = id;
    this.title = title;
    this.subtitle = subtitle;
    this.theme = theme;
    this.timeLimitSeconds = timeLimitSeconds;
    this.bossLevel = bossLevel;
    this.rows = rows;
  }

  public int width() {
    return Arrays.stream(rows).mapToInt(String::length).max().orElse(0);
  }

  public int height() {
    return rows.length;
  }

  public static LevelDefinition of(int index, String id, String title, String subtitle, LevelTheme theme, int timeLimitSeconds, boolean bossLevel, String textBlock) {
    String[] rows = Arrays.stream(textBlock.strip().split("\\R"))
        .map(line -> line.replace("\t", "").replace("\r", ""))
        .toArray(String[]::new);
    return new LevelDefinition(index, id, title, subtitle, theme, timeLimitSeconds, bossLevel, rows);
  }
}
