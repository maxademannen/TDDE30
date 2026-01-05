package se.liu.maxke580;

import se.liu.maxke580.collision.CollisionManager;
import se.liu.maxke580.entities.*;
import se.liu.maxke580.graphics.TileLoadingException;
import se.liu.maxke580.graphics.Camera;
import se.liu.maxke580.graphics.TileSpawner;
import se.liu.maxke580.projectiles.Projectile;
import se.liu.maxke580.ui.*;
import se.liu.maxke580.weapons.Weapon;
import se.liu.maxke580.weapons.WeaponFactory;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Huvudmotorn för spelet som hanterar spelloopen, uppdatering och rendering av alla spelobjekt.
 * Styr även spelstatus, fiendespawning, kamerarörelser, XP-system och nivåuppgraderingar.
 */
public class GameEngine {
    private final GamePanel panel;

    private boolean isGameOver = false;
    private boolean levelUpMenuOpen = false;

    private GameTimer gameTimer;
    private Player player;
    private EnemySpawner spawner;
    private Camera camera;
    private TileSpawner tileSpawner;
    private XPBar xpBar;
    private LevelUpMenu levelUpMenu;

    private List<Enemy> enemies;
    private List<Projectile> projectiles;
    private List<XPOrb> xpOrbs;

    private JButton restartButton;

    /**
     * Skapar en ny GameEngine och kopplar den till en GamePanel.
     * Initierar speldatan och startar ett nytt spel.
     *
     * @param panel den GamePanel där spelet renderas och knappar läggs till
     */
    public GameEngine(GamePanel panel) throws TileLoadingException {
	this.panel = panel;

	this.enemies = new ArrayList<>();
	this.projectiles = new ArrayList<>();
	this.xpOrbs = new ArrayList<>();
	this.camera = new Camera();
	this.tileSpawner = new TileSpawner();

	setUpRestartButton();
	initializeGameTimer();
	startNewGame();
    }

    private void setUpRestartButton() {
	restartButton = new JButton("Starta om");
	restartButton.setFocusable(false);
	restartButton.setVisible(false);
	restartButton.addActionListener(e -> startNewGame());
	panel.add(restartButton);
    }

    private void initializeGameTimer() {
	this.gameTimer = new GameTimer();
    }

    private void startNewGame() {
	isGameOver = false;
	levelUpMenuOpen = false;

	enemies.clear();
	projectiles.clear();
	xpOrbs.clear();

	player = new Player(GameConstants.PLAYER_START_X, GameConstants.PLAYER_START_Y);
	player.getLoadOut().addWeapon(WeaponFactory.createMagicWand());

	spawner = new EnemySpawner(player);
	xpBar = new XPBar();
	levelUpMenu = new LevelUpMenu(player, xpBar);

	gameTimer.reset();
	gameTimer.start();
	restartButton.setVisible(false);
    }

    public void update() {
	if (isGameOver || levelUpMenuOpen) {
	    gameTimer.pause();
	    return;
	}
	gameTimer.resume();

	player.update();
	camera.update(player);
	player.updateWeapons(projectiles, enemies);

	CollisionManager.handleCollisions(projectiles, enemies);
	spawner.update(enemies, GameConstants.WIDTH, GameConstants.HEIGHT);

	updateEnemies();
	updateProjectiles();
	updateXPOrbs();
	returnEnemyDefeated();
    }

    private void updateEnemies() {
	for (Enemy e : enemies) {
	    e.update();
	    if (e.getBounds().intersects(player.getBounds())) {
		player.takeDamage(GameConstants.DAMAGE_FROM_ENEMY_COLLISION);
		if (player.getHealth() <= 0) {
		    isGameOver = true;
		    restartButton.setVisible(true);
		}
	    }
	}
    }

    private void updateProjectiles() {
	Iterator<Projectile> pIter = projectiles.iterator();
	while (pIter.hasNext()) {
	    Projectile p = pIter.next();
	    p.update();

	    for (Enemy e : enemies) {
		if (p.getBounds().intersects(e.getBounds())) {
		    e.takeDamage(p.getDamage());
		    pIter.remove();
		    break;
		}
	    }
	}
    }

    private void updateXPOrbs() {
	Iterator<XPOrb> orbIter = xpOrbs.iterator();
	while (orbIter.hasNext()) {
	    XPOrb orb = orbIter.next();
	    if (orb.getBounds().intersects(player.getBounds())) {
		xpBar.addXP(orb.getXpValue());
		orbIter.remove();

		if (xpBar.isReadyToLevelUp()) {
		    levelUpMenuOpen = true;
		    levelUpMenu.open(() -> levelUpMenuOpen = false);
		}
	    }
	}
    }

    private void returnEnemyDefeated() {
	Iterator<Enemy> enemyIter = enemies.iterator();
	while (enemyIter.hasNext()) {
	    Enemy e = enemyIter.next();
	    if (e.getHealth() <= 0) {
		xpOrbs.add(new XPOrb(e.getPosition().x, e.getPosition().y, GameConstants.XP_ORB_VALUE));
		enemyIter.remove();
	    }
	}
    }

    public void render(Graphics2D g) {
	tileSpawner.render(g, camera, GameConstants.WIDTH, GameConstants.HEIGHT);

	for (Weapon weapon : player.getLoadOut().weapons) {
	    weapon.render(g, player, camera);
	}
	player.render(g, camera);

	for (Enemy e : enemies) e.render(g, camera);
	for (Projectile p : projectiles) p.render(g, camera);
	for (XPOrb orb : xpOrbs) orb.render(g, camera);

	renderTimer(g);
	xpBar.render(g);

	if (levelUpMenuOpen) levelUpMenu.render(g);
	if (isGameOver) renderGameOverScreen(g);
    }

    private void renderTimer(Graphics2D g) {
	String timeStr = gameTimer.getFormattedTime();
	Font font = new Font("Arial", Font.PLAIN, GameConstants.TIMER_FONT_SIZE);
	g.setFont(font);
	FontMetrics metrics = g.getFontMetrics();
	int textWidth = metrics.stringWidth(timeStr);

	g.setColor(Color.WHITE);
	g.drawString(timeStr, (GameConstants.WIDTH - textWidth) / 2, GameConstants.TIMER_TEXT_Y);
    }

    private void renderGameOverScreen(Graphics2D g) {
	Font font = new Font("Arial", Font.BOLD, GameConstants.GAME_OVER_FONT_SIZE);
	g.setFont(font);
	FontMetrics metrics = g.getFontMetrics();
	int textWidth = metrics.stringWidth(GameConstants.GAME_OVER_TEXT);

	g.setColor(Color.WHITE);
	g.drawString(GameConstants.GAME_OVER_TEXT,
		     GameConstants.WIDTH / 2 - textWidth / 2,
		     GameConstants.HEIGHT / 2 + GameConstants.GAME_OVER_TEXT_Y_OFFSET);

	int buttonX = GameConstants.WIDTH / 2 - GameConstants.RESTART_BUTTON_WIDTH / 2;
	int buttonY = GameConstants.HEIGHT / 2 + GameConstants.RESTART_BUTTON_Y_OFFSET;
	restartButton.setBounds(buttonX, buttonY, GameConstants.RESTART_BUTTON_WIDTH, GameConstants.RESTART_BUTTON_HEIGHT);
    }

    public Player getPlayer() {
	return player;
    }

    public LevelUpMenu getLevelUpMenu() {
	return levelUpMenu;
    }

    public boolean isLevelUpMenuOpen() {
	return levelUpMenuOpen;
    }
}
