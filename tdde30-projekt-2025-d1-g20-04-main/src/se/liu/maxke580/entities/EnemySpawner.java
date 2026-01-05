package se.liu.maxke580.entities;

import java.util.List;
import java.util.Random;
import java.awt.Color;

/**
 * {@code EnemySpawner} ansvarar för att regelbundet skapa nya fiender
 * i spelet baserat på spelens gångtid. Fiender ökar i antal och svårighetsgrad
 * över tid och placeras slumpmässigt kring spelarens position.
 */
public class EnemySpawner
{
    // === Konstanter ===
    private static final Random RAND = new Random();

    private static final long MIN_SPAWN_INTERVAL_MS = 500;
    private static final long INITIAL_SPAWN_INTERVAL_MS = 2000;
    private static final long SPAWN_INTERVAL_DECAY_FACTOR = 200;

    private static final float SPAWN_OFFSET_PX = 32.0f;

    private static final int ENEMY_BASE_HP = 30;
    private static final int ENEMY_HP_PER_LEVEL = 15;

    private static final int SECONDS_PER_MINUTE = 60;
    private static final int LEVEL_INCREASE_INTERVAL_MINUTES = 4;

    // === Instansvariabler ===
    private long lastSpawnTime = 0;
    private long minIntervalReachedTime = -1;
    private long gameStartTime;

    private Player player;
    private int enemiesPerSpawn = 1;

    /**
     * Skapar en ny {@code EnemySpawner}.
     *
     * @param player Spelaren som fienderna ska placeras kring
     */
    public EnemySpawner(Player player) {
	this.player = player;
	this.gameStartTime = System.currentTimeMillis();
    }

    /**
     * Uppdaterar spawnern, bestämmer om nya fiender ska skapas.
     * Spawn-hastighet och antal fiender ökar med tiden.
     *
     * @param enemies Lista där nya fiender läggs in
     * @param screenWidth Bredden på spelskärmen (för att spawna utanför)
     * @param screenHeight Höjden på spelskärmen
     */
    public void update(List<Enemy> enemies, int screenWidth, int screenHeight) {
	long now = System.currentTimeMillis();
	long elapsedTime = now - gameStartTime;

	long spawnInterval = Math.max(MIN_SPAWN_INTERVAL_MS,
				      INITIAL_SPAWN_INTERVAL_MS - (elapsedTime / SPAWN_INTERVAL_DECAY_FACTOR));

	if (spawnInterval == MIN_SPAWN_INTERVAL_MS) {
	    if (minIntervalReachedTime == -1) {
		minIntervalReachedTime = now;
	    }

	    long timeSinceMinInterval = now - minIntervalReachedTime;
	    enemiesPerSpawn = 1 + (int)(Math.sqrt(timeSinceMinInterval / 1000.0));
	}

	if (now - lastSpawnTime >= spawnInterval) {
	    lastSpawnTime = now;
	    for (int i = 0; i < enemiesPerSpawn; i++) {
		spawnEnemy(enemies, screenWidth, screenHeight);
	    }
	}
    }

    /**
     * Returnerar hur många sekunder som har gått sedan spelet startade.
     * @return Tid i sekunder
     */
    public int getElapsedSeconds() {
	return (int) ((System.currentTimeMillis() - gameStartTime) / 1000);
    }

    // === Privata metoder ===

    /**
     * Returnerar vilken level fienderna ska ha, baserat på hur länge spelet varit igång.
     * @return En fiendelevel (minst 1), ökar var fjärde minut.
     */
    private int getEnemyLevel() {
	int elapsedMinutes = getElapsedSeconds() / SECONDS_PER_MINUTE;
	return 1 + (elapsedMinutes / LEVEL_INCREASE_INTERVAL_MINUTES);
    }

    /**
     * Skapar och lägger till en ny fiende på en slumpmässig kant av skärmen, baserat på spelarens position.
     *
     * @param enemies Lista som fienden läggs till i
     * @param screenWidth Bredden på spelytan
     * @param screenHeight Höjden på spelytan
     */
    private void spawnEnemy(List<Enemy> enemies, int screenWidth, int screenHeight) {
	float spawnX = 0, spawnY = 0;
	Side side = Side.fromInt(RAND.nextInt(4));

	float halfScreenW = screenWidth / 2.0f;
	float halfScreenH = screenHeight / 2.0f;

	float playerX = player.getPosition().x;
	float playerY = player.getPosition().y;

	switch (side) {
	    case TOP -> {
		spawnX = playerX - halfScreenW + RAND.nextInt(screenWidth);
		spawnY = playerY - halfScreenH - SPAWN_OFFSET_PX;
	    }
	    case RIGHT -> {
		spawnX = playerX + halfScreenW + SPAWN_OFFSET_PX;
		spawnY = playerY - halfScreenH + RAND.nextInt(screenHeight);
	    }
	    case BOTTOM -> {
		spawnX = playerX - halfScreenW + RAND.nextInt(screenWidth);
		spawnY = playerY + halfScreenH + SPAWN_OFFSET_PX;
	    }
	    case LEFT -> {
		spawnX = playerX - halfScreenW - SPAWN_OFFSET_PX;
		spawnY = playerY - halfScreenH + RAND.nextInt(screenHeight);
	    }
	}

	int level = getEnemyLevel();
	int hp = ENEMY_BASE_HP + (level - 1) * ENEMY_HP_PER_LEVEL;
	Color color = EnemyColor.forLevel(level).getColor();

	enemies.add(new Enemy(spawnX, spawnY, player, hp, color));
    }

    /**
     * Enum som representerar de fyra kanterna där fiender kan spawnas.
     */
    private enum Side {
	TOP, RIGHT, BOTTOM, LEFT;

	/**
	 * Konverterar ett heltal mellan 0 och 3 till motsvarande {@code Side}.
	 *
	 * @param value Värde mellan 0 och 3
	 * @return En motsvarande {@code Side}
	 * @throws IllegalArgumentException om värdet är utanför intervallet
	 */
	public static Side fromInt(int value) {
	    if (value < 0 || value >= values().length) {
		throw new IllegalArgumentException("Ogiltigt side-värde: " + value);
	    }
	    return values()[value];
	}
    }

    /**
     * Enum för att definiera färg per fiendenivå.
     */
    private enum EnemyColor {
	LEVEL_1(1, Color.RED),
	LEVEL_2(2, Color.BLUE),
	LEVEL_3(3, Color.YELLOW),
	LEVEL_4(4, Color.GREEN),
	LEVEL_5(5, Color.WHITE),
	DEFAULT(Integer.MAX_VALUE, new Color(128, 0, 128)); // Lila

	private final int levelThreshold;
	private final Color color;

	EnemyColor(int levelThreshold, Color color) {
	    this.levelThreshold = levelThreshold;
	    this.color = color;
	}

	public Color getColor() {
	    return color;
	}

	/**
	 * Returnerar rätt färg för angiven fiendenivå.
	 */
	public static EnemyColor forLevel(int level) {
	    for (EnemyColor ec : values()) {
		if (level <= ec.levelThreshold) {
		    return ec;
		}
	    }
	    return DEFAULT;
	}
    }
}
