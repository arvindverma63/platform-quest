package com.mario.lwjgl3;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.mario.MarioGame;

public final class Lwjgl3Launcher {
  private Lwjgl3Launcher() {
  }

  public static void main(String[] argv) {
    createApplication();
  }

  private static Lwjgl3Application createApplication() {
    return new Lwjgl3Application(new MarioGame(), defaultConfiguration());
  }

  private static Lwjgl3ApplicationConfiguration defaultConfiguration() {
    Lwjgl3ApplicationConfiguration configuration = new Lwjgl3ApplicationConfiguration();
    configuration.setTitle("Platform Quest");
    configuration.setWindowedMode(1280, 720);
    configuration.useVsync(true);
    configuration.setForegroundFPS(60);
    configuration.setBackBufferConfig(8, 8, 8, 8, 16, 0, 0);
    configuration.setWindowSizeLimits(640, 360, -1, -1);
    return configuration;
  }
}
