package com.mario;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import java.util.ArrayList;
import java.util.List;

public final class GameplayScreen implements Screen {
  private static final float VIEW_WIDTH = 960f;
  private static final float VIEW_HEIGHT = 540f;
  private static final float TILE_SIZE = 48f;
  private static final float GRAVITY = 2400f;
  private static final float PLAYER_SPEED = 320f;
  private static final float PLAYER_JUMP = 860f;
  private static final float COYOTE_TIME = 0.12f;
  private static final float JUMP_BUFFER = 0.12f;
  private static final float INVULNERABLE_TIME = 1.15f;

  private final MarioGame game;
  private final LevelDefinition level;
  private final SpriteBatch batch = new SpriteBatch();
  private final FitViewport worldViewport = new FitViewport(VIEW_WIDTH, VIEW_HEIGHT);
  private final Stage ui = new Stage(new ScreenViewport());
  private final BitmapFont font = new BitmapFont();

  private final Texture background;
  private final Texture clouds;
  private final Texture farBackground;
  private final Texture groundTexture;
  private final Texture platformTexture;
  private final Texture spikeTexture;
  private final Texture coinTexture;
  private final Texture checkpointTexture;
  private final Texture exitTexture;
  private final Texture playerIdle;
  private final Texture playerWalkA;
  private final Texture playerWalkB;
  private final Texture playerJump;
  private final Texture playerHit;
  private final Texture enemyWalkA;
  private final Texture enemyWalkB;
  private final Texture enemyRest;
  private final Texture bossA;
  private final Texture bossB;
  private final Texture bossRest;
  private final Texture projectileTexture;

  private final char[][] tiles;
  private final List<Enemy> enemies = new ArrayList<>();
  private final List<Pickup> pickups = new ArrayList<>();
  private final List<Projectile> projectiles = new ArrayList<>();
  private final List<Checkpoint> checkpoints = new ArrayList<>();

  private final Player player = new Player();
  private final Goal goal = new Goal();
  private Boss boss;
  private Vector2 respawnPoint = new Vector2();

  private Label hudLevel;
  private Label hudStats;
  private Label pauseTitle;
  private Label pauseBody;
  private Table pausePanel;

  private boolean paused;
  private boolean finished;
  private float timeLeft;
  private float timeElapsed;
  private int score;
  private int coins;
  private int lives = 3;

  public GameplayScreen(MarioGame game, LevelDefinition level) {
    this.game = game;
    this.level = level;

    background = game.assets().texture(level.theme.skyPath);
    clouds = game.assets().texture(level.theme.cloudsPath);
    farBackground = game.assets().texture(level.theme.farPath);
    groundTexture = game.assets().texture(level.theme.groundPath);
    platformTexture = game.assets().texture(level.theme.platformPath);
    spikeTexture = game.assets().texture(GameAssets.TILE_SPIKES);
    coinTexture = game.assets().texture(GameAssets.ITEM_COIN);
    checkpointTexture = game.assets().texture(GameAssets.TILE_CHECKPOINT);
    exitTexture = game.assets().texture(GameAssets.ITEM_EXIT);
    playerIdle = game.assets().texture(GameAssets.PLAYER_IDLE);
    playerWalkA = game.assets().texture(GameAssets.PLAYER_WALK_A);
    playerWalkB = game.assets().texture(GameAssets.PLAYER_WALK_B);
    playerJump = game.assets().texture(GameAssets.PLAYER_JUMP);
    playerHit = game.assets().texture(GameAssets.PLAYER_HIT);
    enemyWalkA = game.assets().texture(GameAssets.ENEMY_SLIME_A);
    enemyWalkB = game.assets().texture(GameAssets.ENEMY_SLIME_B);
    enemyRest = game.assets().texture(GameAssets.ENEMY_SLIME_REST);
    bossA = game.assets().texture(GameAssets.ENEMY_BOSS_A);
    bossB = game.assets().texture(GameAssets.ENEMY_BOSS_B);
    bossRest = game.assets().texture(GameAssets.ENEMY_BOSS_REST);
    projectileTexture = game.assets().texture(GameAssets.PROJECTILE);

    tiles = new char[level.height()][];
    for (int row = 0; row < level.height(); row++) {
      tiles[row] = level.rows[row].toCharArray();
    }

    timeLeft = level.timeLimitSeconds;
    buildLevel();
    configureUi();
  }

  private void buildLevel() {
    for (int row = 0; row < tiles.length; row++) {
      for (int col = 0; col < tiles[row].length; col++) {
        char tile = tiles[row][col];
        float x = col * TILE_SIZE;
        float y = worldY(row);
        if (tile == 'P') {
          player.bounds.set(x, y, 48f, 72f);
          player.velocity.setZero();
          respawnPoint = new Vector2(x, y);
        } else if (tile == 'E') {
          enemies.add(new Enemy(x, y, 42f, 40f));
        } else if (tile == 'B') {
          boss = new Boss(x, y, 108f, 84f);
        } else if (tile == 'C') {
          pickups.add(new Pickup(PickupType.COIN, x + 10f, y + 10f, 24f, 24f));
        } else if (tile == 'M') {
          pickups.add(new Pickup(PickupType.MUSHROOM, x + 8f, y + 6f, 28f, 28f));
        } else if (tile == 'G') {
          pickups.add(new Pickup(PickupType.GEM, x + 8f, y + 8f, 28f, 28f));
        } else if (tile == 'H') {
          pickups.add(new Pickup(PickupType.HEART, x + 8f, y + 8f, 28f, 28f));
        } else if (tile == 'K') {
          Checkpoint checkpoint = new Checkpoint(x, y, 28f, 56f);
          checkpoints.add(checkpoint);
        } else if (tile == 'F') {
          goal.bounds.set(x + 4f, y, 34f, 72f);
        }
      }
    }

    if (player.bounds.width == 0f) {
      player.bounds.set(64f, TILE_SIZE * 2f, 48f, 72f);
      respawnPoint = new Vector2(64f, TILE_SIZE * 2f);
    }
    if (boss != null) {
      goal.active = false;
    } else {
      goal.active = true;
    }
  }

  private void configureUi() {
    hudLevel = new Label(level.title + " - " + level.theme.worldName, game.assets().skin(), "heading");
    hudStats = new Label("", game.assets().skin(), "body");

    Table hud = new Table();
    hud.setFillParent(true);
    hud.top().pad(16f);
    hud.add(hudLevel).left().expandX().left();
    hud.add(hudStats).right();
    ui.addActor(hud);

    pauseTitle = new Label("Paused", game.assets().skin(), "title");
    pauseTitle.setFontScale(2.4f);
    pauseBody = new Label("Take a breath, then jump back in.", game.assets().skin(), "muted");

    TextButton resume = new TextButton("Resume", game.assets().skin(), "primary");
    TextButton restart = new TextButton("Restart", game.assets().skin(), "primary");
    TextButton title = new TextButton("Title Screen", game.assets().skin(), "primary");

    resume.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) {
        paused = false;
        pausePanel.setVisible(false);
      }
    });
    restart.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) { game.openGameplay(level.index); }
    });
    title.addListener(new ClickListener() {
      @Override public void clicked(InputEvent event, float x, float y) { game.openTitle(); }
    });

    pausePanel = new Table();
    pausePanel.setBackground(game.assets().drawable(GameAssets.UI_PANEL));
    pausePanel.pad(24f);
    pausePanel.setVisible(false);
    pausePanel.setSize(420f, 330f);
    pausePanel.defaults().width(280f).height(56f).padTop(8f);
    pausePanel.add(pauseTitle).row();
    pausePanel.add(pauseBody).padBottom(14f).row();
    pausePanel.add(resume).row();
    pausePanel.add(restart).row();
    pausePanel.add(title).row();
    pausePanel.setPosition((VIEW_WIDTH - pausePanel.getWidth()) / 2f, (VIEW_HEIGHT - pausePanel.getHeight()) / 2f);
    ui.addActor(pausePanel);
  }

  @Override
  public void show() {
    Gdx.input.setInputProcessor(ui);
  }

  @Override
  public void render(float delta) {
    timeElapsed += delta;

    if (handlePause()) {
      // pause state toggled
    }

    if (!paused && !finished) {
      updateGameplay(delta);
    }

    renderWorld();
    updateHud();
    ui.act(delta);
    ui.draw();
  }

  private boolean handlePause() {
    boolean toggled = false;
    if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE) || Gdx.input.isKeyJustPressed(Input.Keys.BACK)) {
      paused = !paused;
      pausePanel.setVisible(paused);
      toggled = true;
    }
    return toggled;
  }

  private void updateGameplay(float delta) {
    timeLeft -= delta;
    if (timeLeft <= 0f) {
      failLevel("Time ran out.");
      return;
    }

    player.updateInput(delta);
    movePlayer(delta);
    updatePickups();
    updateCheckpoints();
    updateHazards();
    updateEnemies(delta);
    updateBoss(delta);
    updateProjectiles(delta);
    clampCamera();
    if (goal.active && player.bounds.overlaps(goal.bounds)) {
      completeLevel();
    }
  }

  private void movePlayer(float delta) {
    if (player.invulnerableTimer > 0f) {
      player.invulnerableTimer -= delta;
    }

    player.velocity.y -= GRAVITY * delta;

    float nextX = player.bounds.x + player.velocity.x * delta;
    player.bounds.x = nextX;
    resolveHorizontal(player.bounds, player.velocity);

    float nextY = player.bounds.y + player.velocity.y * delta;
    player.bounds.y = nextY;
    player.grounded = false;
    resolveVertical(player.bounds, player.velocity, true);

    if (player.grounded) {
      player.coyoteTimer = COYOTE_TIME;
    } else {
      player.coyoteTimer = Math.max(0f, player.coyoteTimer - delta);
    }

    if (player.jumpBuffer > 0f && (player.grounded || player.coyoteTimer > 0f)) {
      player.velocity.y = PLAYER_JUMP;
      player.jumpBuffer = 0f;
      player.grounded = false;
    }

    if (player.bounds.y < -200f) {
      damagePlayer("Fell off the map.");
    }
  }

  private void updatePickups() {
    for (Pickup pickup : pickups) {
      if (!pickup.collected && player.bounds.overlaps(pickup.bounds)) {
        pickup.collected = true;
        switch (pickup.type) {
          case COIN -> {
            coins += 1;
            score += 50;
          }
          case HEART -> {
            lives += 1;
            score += 75;
          }
          case MUSHROOM -> {
            lives += 1;
            score += 150;
          }
          case GEM -> {
            coins += 3;
            score += 250;
          }
        }
      }
    }
  }

  private void updateCheckpoints() {
    for (Checkpoint checkpoint : checkpoints) {
      if (!checkpoint.activated && player.bounds.overlaps(checkpoint.bounds)) {
        checkpoint.activated = true;
        respawnPoint = new Vector2(checkpoint.bounds.x, checkpoint.bounds.y);
        score += 100;
      }
    }
  }

  private void updateHazards() {
    int minX = Math.max(0, (int) Math.floor(player.bounds.x / TILE_SIZE));
    int maxX = Math.min(widthTiles() - 1, (int) Math.floor((player.bounds.x + player.bounds.width) / TILE_SIZE));
    int minY = Math.max(0, (int) Math.floor(player.bounds.y / TILE_SIZE));
    int maxY = Math.min(heightTiles() - 1, (int) Math.floor((player.bounds.y + player.bounds.height) / TILE_SIZE));
    for (int tileY = minY; tileY <= maxY; tileY++) {
      for (int col = minX; col <= maxX; col++) {
        char tile = tileAtWorld(col, tileY);
        if (tile == '^' || tile == '~') {
          Rectangle hazard = tileBoundsWorld(col, tileY);
          if (player.bounds.overlaps(hazard)) {
            damagePlayer("Touched a hazard.");
            return;
          }
        }
      }
    }
  }

  private void updateEnemies(float delta) {
    for (Enemy enemy : enemies) {
      if (!enemy.alive) {
        continue;
      }

      enemy.velocity.y -= GRAVITY * delta;
      enemy.velocity.x = enemy.direction * enemy.speed;
      enemy.bounds.x += enemy.velocity.x * delta;
      resolveHorizontal(enemy.bounds, enemy.velocity);
      enemy.bounds.y += enemy.velocity.y * delta;
      boolean grounded = resolveVertical(enemy.bounds, enemy.velocity, false);
      if (grounded) {
        if (enemy.bounds.x < enemy.leftBound || enemy.bounds.x + enemy.bounds.width > enemy.rightBound) {
          enemy.direction *= -1f;
        }
      }

      if (player.bounds.overlaps(enemy.bounds)) {
        if (player.velocity.y < 0f && player.bounds.y > enemy.bounds.y + enemy.bounds.height * 0.45f) {
          enemy.alive = false;
          player.velocity.y = PLAYER_JUMP * 0.65f;
          score += 100;
        } else {
          damagePlayer("An enemy hit you.");
          return;
        }
      }
    }
  }

  private void updateBoss(float delta) {
    if (boss == null || !boss.alive) {
      return;
    }

    boss.velocity.y -= GRAVITY * delta;
    boss.velocity.x = boss.direction * boss.speed;
    boss.bounds.x += boss.velocity.x * delta;
    resolveHorizontal(boss.bounds, boss.velocity);
    boss.bounds.y += boss.velocity.y * delta;
    boolean grounded = resolveVertical(boss.bounds, boss.velocity, false);
    if (grounded && (boss.bounds.x < boss.leftBound || boss.bounds.x + boss.bounds.width > boss.rightBound)) {
      boss.direction *= -1f;
    }

    boss.fireTimer -= delta;
    if (boss.fireTimer <= 0f) {
      boss.fireTimer = 1.8f;
      float direction = player.bounds.x + player.bounds.width * 0.5f < boss.bounds.x + boss.bounds.width * 0.5f ? -1f : 1f;
      projectiles.add(new Projectile(
          boss.bounds.x + boss.bounds.width * 0.5f,
          boss.bounds.y + boss.bounds.height * 0.5f,
          direction * 420f,
          0f));
    }

    if (player.bounds.overlaps(boss.bounds)) {
      if (player.velocity.y < 0f && player.bounds.y > boss.bounds.y + boss.bounds.height * 0.5f) {
        boss.health -= 1;
        player.velocity.y = PLAYER_JUMP * 0.65f;
        score += 250;
        if (boss.health <= 0) {
          boss.alive = false;
          goal.active = true;
          score += 1000;
        }
      } else {
        damagePlayer("The boss smacked you.");
      }
    }
  }

  private void updateProjectiles(float delta) {
    for (Projectile projectile : projectiles) {
      projectile.bounds.x += projectile.velocity.x * delta;
      projectile.bounds.y += projectile.velocity.y * delta;
      projectile.life -= delta;
      if (projectile.life <= 0f) {
        projectile.alive = false;
      }
      if (projectile.alive && projectile.bounds.overlaps(player.bounds)) {
        projectile.alive = false;
        damagePlayer("A fireball landed.");
      }
    }
    projectiles.removeIf(projectile -> !projectile.alive);
  }

  private void completeLevel() {
    finished = true;
    int nextIndex = Math.min(level.index + 1, LevelRepository.size() - 1);
    game.progress().unlockLevel(Math.min(level.index + 1, LevelRepository.size() - 1));
    game.progress().setBestScore(score);
    game.progress().addCoins(coins);
    game.openResults(new LevelResult(level, true, score, coins, lives, Math.max(0, (int) timeLeft), "You cleared the stage cleanly."));
  }

  private void failLevel(String summary) {
    finished = true;
    game.openResults(new LevelResult(level, false, score, coins, lives, 0, summary));
  }

  private void damagePlayer(String summary) {
    if (player.invulnerableTimer > 0f || finished) {
      return;
    }
    lives -= 1;
    score = Math.max(0, score - 25);
    if (lives <= 0) {
      failLevel(summary);
      return;
    }
    player.respawn(respawnPoint.x, respawnPoint.y);
    player.invulnerableTimer = INVULNERABLE_TIME;
    player.velocity.setZero();
  }

  private boolean resolveHorizontal(Rectangle bounds, Vector2 velocity) {
    boolean collided = false;
    int minTileY = Math.max(0, (int) Math.floor(bounds.y / TILE_SIZE));
    int maxTileY = Math.min(heightTiles() - 1, (int) Math.floor((bounds.y + bounds.height - 1f) / TILE_SIZE));
    if (velocity.x > 0f) {
      int tileX = (int) Math.floor((bounds.x + bounds.width - 1f) / TILE_SIZE);
      for (int tileY = minTileY; tileY <= maxTileY; tileY++) {
        if (isSolidWorld(tileX, tileY)) {
          bounds.x = tileX * TILE_SIZE - bounds.width;
          velocity.x = 0f;
          collided = true;
          break;
        }
      }
    } else if (velocity.x < 0f) {
      int tileX = (int) Math.floor(bounds.x / TILE_SIZE);
      for (int tileY = minTileY; tileY <= maxTileY; tileY++) {
        if (isSolidWorld(tileX, tileY)) {
          bounds.x = (tileX + 1f) * TILE_SIZE;
          velocity.x = 0f;
          collided = true;
          break;
        }
      }
    }
    return collided;
  }

  private boolean resolveVertical(Rectangle bounds, Vector2 velocity, boolean playerCollision) {
    boolean grounded = false;
    int minCol = Math.max(0, (int) Math.floor(bounds.x / TILE_SIZE));
    int maxCol = Math.min(widthTiles() - 1, (int) Math.floor((bounds.x + bounds.width - 1f) / TILE_SIZE));
    if (velocity.y > 0f) {
      int tileY = (int) Math.floor((bounds.y + bounds.height - 1f) / TILE_SIZE);
      for (int col = minCol; col <= maxCol; col++) {
        if (isSolidWorld(col, tileY)) {
          bounds.y = tileY * TILE_SIZE - bounds.height;
          velocity.y = 0f;
          break;
        }
      }
    } else if (velocity.y <= 0f) {
      int tileY = (int) Math.floor(bounds.y / TILE_SIZE);
      for (int col = minCol; col <= maxCol; col++) {
        if (isSolidWorld(col, tileY)) {
          bounds.y = (tileY + 1f) * TILE_SIZE;
          velocity.y = 0f;
          grounded = true;
          if (playerCollision) {
            player.grounded = true;
          }
          break;
        }
      }
    }
    return grounded;
  }

  private void renderWorld() {
    ScreenUtils.clear(level.theme.clearColor);
    worldViewport.apply();
    batch.setProjectionMatrix(worldViewport.getCamera().combined);
    batch.begin();

    float cameraX = MathUtils.clamp(player.bounds.x + player.bounds.width * 0.5f - VIEW_WIDTH * 0.5f, 0f, worldWidthPx() - VIEW_WIDTH);
    float cameraY = MathUtils.clamp(player.bounds.y + player.bounds.height * 0.5f - VIEW_HEIGHT * 0.5f, 0f, worldHeightPx() - VIEW_HEIGHT);

    batch.draw(background, cameraX * 0.15f, 0f, worldWidthPx(), worldHeightPx());
    batch.draw(clouds, cameraX * 0.28f, worldHeightPx() * 0.62f, worldWidthPx(), worldHeightPx() * 0.38f);
    batch.draw(farBackground, cameraX * 0.42f, 0f, worldWidthPx(), worldHeightPx());

    for (int row = 0; row < heightTiles(); row++) {
      for (int col = 0; col < widthTiles(); col++) {
        char tile = tileAt(col, row);
        if (tile == '#') {
          batch.draw(groundTexture, col * TILE_SIZE, worldY(row), TILE_SIZE, TILE_SIZE);
        } else if (tile == '=') {
          batch.draw(platformTexture, col * TILE_SIZE, worldY(row), TILE_SIZE, TILE_SIZE);
        } else if (tile == '^') {
          batch.draw(spikeTexture, col * TILE_SIZE, worldY(row), TILE_SIZE, TILE_SIZE);
        }
      }
    }

    for (Checkpoint checkpoint : checkpoints) {
      batch.draw(checkpointTexture, checkpoint.bounds.x, checkpoint.bounds.y, checkpoint.bounds.width, checkpoint.bounds.height);
    }
    for (Pickup pickup : pickups) {
      if (pickup.collected) {
        continue;
      }
      Texture texture = switch (pickup.type) {
        case COIN -> coinTexture;
        case HEART -> game.assets().texture(GameAssets.ITEM_HEART);
        case MUSHROOM -> game.assets().texture(GameAssets.ITEM_MUSHROOM);
        case GEM -> game.assets().texture(GameAssets.ITEM_GEM);
      };
      batch.draw(texture, pickup.bounds.x, pickup.bounds.y, pickup.bounds.width, pickup.bounds.height);
    }
    for (Enemy enemy : enemies) {
      if (!enemy.alive) {
        continue;
      }
      Texture texture = enemy.frameToggle > 0.5f ? enemyWalkA : enemyWalkB;
      batch.draw(texture, enemy.bounds.x, enemy.bounds.y, enemy.bounds.width, enemy.bounds.height);
    }
    if (boss != null && boss.alive) {
      Texture texture = boss.frameToggle > 0.5f ? bossA : bossB;
      batch.draw(texture, boss.bounds.x, boss.bounds.y, boss.bounds.width, boss.bounds.height);
    }
    for (Projectile projectile : projectiles) {
      batch.draw(projectileTexture, projectile.bounds.x, projectile.bounds.y, projectile.bounds.width, projectile.bounds.height);
    }

    Texture playerTexture = playerHit;
    if (player.invulnerableTimer > 0f && ((int) (timeElapsed * 20f) % 2 == 0)) {
      playerTexture = null;
    } else if (!player.grounded) {
      playerTexture = playerJump;
    } else if (Math.abs(player.velocity.x) > 5f) {
      playerTexture = ((int) (timeElapsed * 12f) % 2 == 0) ? playerWalkA : playerWalkB;
    } else {
      playerTexture = playerIdle;
    }
    if (playerTexture != null) {
      batch.setColor(0f, 0f, 0f, 0.28f);
      batch.draw(playerTexture, player.bounds.x + 4f, player.bounds.y - 4f, player.bounds.width + 6f, player.bounds.height + 6f);
      batch.setColor(Color.WHITE);
      batch.draw(playerTexture, player.bounds.x, player.bounds.y, player.bounds.width, player.bounds.height);
    }

    batch.setColor(Color.WHITE);

    batch.draw(exitTexture, goal.bounds.x, goal.bounds.y, goal.bounds.width, goal.bounds.height);

    batch.end();
  }

  private void updateHud() {
    hudStats.setText("Score " + score + "   Coins " + coins + "   Lives " + lives + "   Time " + Math.max(0, (int) timeLeft));
    hudLevel.setText(level.title + " - " + level.theme.worldName);
  }

  private void clampCamera() {
    float camX = MathUtils.clamp(player.bounds.x + player.bounds.width * 0.5f - VIEW_WIDTH * 0.5f, 0f, worldWidthPx() - VIEW_WIDTH);
    float camY = MathUtils.clamp(player.bounds.y + player.bounds.height * 0.5f - VIEW_HEIGHT * 0.5f, 0f, worldHeightPx() - VIEW_HEIGHT);
    worldViewport.getCamera().position.set(camX + VIEW_WIDTH * 0.5f, camY + VIEW_HEIGHT * 0.5f, 0f);
    worldViewport.getCamera().update();
  }

  private int widthTiles() {
    return level.width();
  }

  private int heightTiles() {
    return level.height();
  }

  private float worldWidthPx() {
    return widthTiles() * TILE_SIZE;
  }

  private float worldHeightPx() {
    return heightTiles() * TILE_SIZE;
  }

  private int tileIndex(int col, int row) {
    if (row < 0 || row >= tiles.length || col < 0 || col >= tiles[row].length) {
      return -1;
    }
    return col;
  }

  private char tileAt(int col, int row) {
    if (row < 0 || row >= tiles.length || col < 0 || col >= tiles[row].length) {
      return '.';
    }
    return tiles[row][col];
  }

  private char tileAtWorld(int col, int tileY) {
    return tileAt(col, rowFromWorld(tileY));
  }

  private boolean isSolid(int col, int row) {
    char tile = tileAt(col, row);
    return tile == '#' || tile == '=';
  }

  private boolean isSolidWorld(int col, int tileY) {
    char tile = tileAtWorld(col, tileY);
    return tile == '#' || tile == '=';
  }

  private Rectangle tileBounds(int col, int row) {
    return new Rectangle(col * TILE_SIZE, worldY(row), TILE_SIZE, TILE_SIZE);
  }

  private Rectangle tileBoundsWorld(int col, int tileY) {
    return new Rectangle(col * TILE_SIZE, tileY * TILE_SIZE, TILE_SIZE, TILE_SIZE);
  }

  private float worldY(int row) {
    return (heightTiles() - 1 - row) * TILE_SIZE;
  }

  private int rowFromWorld(int tileY) {
    return heightTiles() - 1 - tileY;
  }

  @Override
  public void resize(int width, int height) {
    worldViewport.update(width, height, true);
    ui.getViewport().update(width, height, true);
    pausePanel.setPosition((width - pausePanel.getWidth()) / 2f, (height - pausePanel.getHeight()) / 2f);
  }

  @Override public void pause() {}
  @Override public void resume() {}
  @Override public void hide() {}

  @Override
  public void dispose() {
    ui.dispose();
    batch.dispose();
    font.dispose();
  }

  private final class Player {
    private final Rectangle bounds = new Rectangle(64f, TILE_SIZE * 2f, 40f, 60f);
    private final Vector2 velocity = new Vector2();
    private float coyoteTimer;
    private float jumpBuffer;
    private float invulnerableTimer;
    private boolean grounded;

    private void updateInput(float delta) {
      float direction = 0f;
      if (Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
        direction -= 1f;
      }
      if (Gdx.input.isKeyPressed(Input.Keys.D) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
        direction += 1f;
      }
      velocity.x = direction * PLAYER_SPEED;
      if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) || Gdx.input.isKeyJustPressed(Input.Keys.W) || Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
        jumpBuffer = JUMP_BUFFER;
      } else {
        jumpBuffer = Math.max(0f, jumpBuffer - delta);
      }
      if (direction != 0f) {
        coyoteTimer = Math.max(0f, coyoteTimer - delta);
      }
    }

    private void respawn(float x, float y) {
      bounds.set(x, y, 48f, 72f);
      velocity.setZero();
      grounded = false;
      coyoteTimer = 0f;
      jumpBuffer = 0f;
    }
  }

  private static class Enemy {
    final Rectangle bounds;
    final Vector2 velocity = new Vector2();
    float direction = -1f;
    float speed = 90f;
    float leftBound;
    float rightBound;
    boolean alive = true;
    float frameToggle;

    private Enemy(float x, float y, float width, float height) {
      bounds = new Rectangle(x, y, width, height);
      leftBound = x - 96f;
      rightBound = x + 96f;
      frameToggle = MathUtils.random();
    }
  }

  private static final class Boss extends Enemy {
    private int health = 4;
    private float fireTimer = 1.2f;

    private Boss(float x, float y, float width, float height) {
      super(x, y, width, height);
      speed = 68f;
      leftBound = x - 180f;
      rightBound = x + 180f;
      health = 5;
    }
  }

  private static final class Projectile {
    private final Rectangle bounds = new Rectangle(0f, 0f, 28f, 28f);
    private final Vector2 velocity = new Vector2();
    private float life = 4f;
    private boolean alive = true;

    private Projectile(float x, float y, float velocityX, float velocityY) {
      bounds.set(x, y, 28f, 28f);
      velocity.set(velocityX, velocityY);
    }
  }

  private static final class Checkpoint {
    private final Rectangle bounds;
    private boolean activated;

    private Checkpoint(float x, float y, float width, float height) {
      bounds = new Rectangle(x, y, width, height);
    }
  }

  private static final class Goal {
    private final Rectangle bounds = new Rectangle(0f, 0f, 40f, 72f);
    private boolean active = true;
  }

  private enum PickupType {
    COIN, HEART, MUSHROOM, GEM
  }

  private static final class Pickup {
    private final PickupType type;
    private final Rectangle bounds;
    private boolean collected;

    private Pickup(PickupType type, float x, float y, float width, float height) {
      this.type = type;
      this.bounds = new Rectangle(x, y, width, height);
    }
  }
}
