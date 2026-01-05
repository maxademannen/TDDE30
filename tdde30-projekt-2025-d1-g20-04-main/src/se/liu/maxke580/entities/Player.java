package se.liu.maxke580.entities;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.List;
import javax.imageio.ImageIO;

import se.liu.maxke580.logging.LoggerInitializationException;
import se.liu.maxke580.graphics.Camera;
import se.liu.maxke580.graphics.SpriteAnimation;
import se.liu.maxke580.projectiles.Projectile;
import se.liu.maxke580.logging.ErrorLog;

import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Representerar spelaren i spelet.
 * Hanterar rörelse via tangenttryckningar, rendering, vapenhantering och erfarenhetssystem.
 */
public class Player extends Entity {
    private static final Logger LOGGER;
    static {
	Logger temporaryLoggerStorage;
	try {
	    temporaryLoggerStorage = ErrorLog.getLogger("ErrorLog");
	} catch (LoggerInitializationException e) {
	    // Fallback-loggning vid init-fel
	    Logger fallbackLogger = Logger.getLogger("FallbackLogger");
	    fallbackLogger.setUseParentHandlers(true); // skriv till System.err
	    fallbackLogger.log(Level.SEVERE, "Kunde inte initiera loggning för Player", e);

	    throw new ExceptionInInitializerError(e);
	}

	LOGGER = temporaryLoggerStorage;
    }


    private Set<Integer> keys = new HashSet<>();
    private static final int WIDTH = 34;
    private static final int HEIGHT = 34;
    private static final int HEALTH_BAR_VERTICAL_OFFSET = 10;


    private SpriteAnimation idleAnimation = null;

    private LoadOut loadOut;

    /**
     * Skapar en ny spelare på angiven position med full hälsa.
     *
     * @param x Startpositionens x-koordinat
     * @param y Startpositionens y-koordinat
     */
    public Player(float x, float y) {
	super(x, y, 100);
	this.loadOut = new LoadOut();
	loadIdleAnimation();
    }

    /**
     * Laddar animationen för spelarens idle-position (när spelaren inte rör sig).
     * Använder try-with-resources för att säkerställa att alla bildströmmar stängs korrekt.
     */
    private void loadIdleAnimation() {
	BufferedImage[] frames = new BufferedImage[10];
	for (int i = 0; i < 10; i++) {

	    //Får severe deployment::MyHardcodedFileSeparator, men det är en falsk positiv
	    // då detta är en URL och inte en vanlig sträng
	    String path = String.format("/sprites/player/player_idle%d.png", i + 1);
	    try (InputStream stream = getClass().getResourceAsStream(path)) {
		if (stream == null) {
		    LOGGER.warning("Kunde inte hitta bild: " + path);
		    continue;
		}
		frames[i] = ImageIO.read(stream);
	    } catch (IOException e) {
		// Exception loggad och hanterad, fortsätter till nästa frame
		// Får CatchFallThrough, men felet hanteras och vi går vidare till nästa frame, så jag flaggar denna som false positive.
		LOGGER.log(Level.SEVERE, "Fel vid laddning av bild: " + path, e);
	    }
	}
	idleAnimation = new SpriteAnimation(frames, 100);
    }

    /**
     * Registrerar en nedtryckt tangent.
     *
     * @param keyCode Tangentens KeyEvent-kod
     */
    public void keyPressed(int keyCode) {
	keys.add(keyCode);
    }

    /**
     * Tar bort en tangent från den aktuella inmatningen.
     *
     * @param keyCode Tangentens KeyEvent-kod
     */
    public void keyReleased(int keyCode) {
	keys.remove(keyCode);
    }

    /**
     * Renderar spelarens hälsomätare ovanför karaktären på skärmen.
     *
     * @param g      Grafikobjektet att rita med
     * @param camera Kameran som används för att justera koordinater
     */
    public void renderHealthBar(Graphics g, final Camera camera) {
	final int barWidth = 32;
	final int barHeight = 5;

	int screenX = (int) (x - camera.getPosition().x);
	int screenY = (int) (y - camera.getPosition().y);

	int healthBarX = screenX + getWidth() / 2 - barWidth / 2;
	int healthBarY = screenY - HEALTH_BAR_VERTICAL_OFFSET;

	float healthPercent = (float) health / maxHealth;
	int filled = (int) (barWidth * healthPercent);

	g.setColor(Color.RED);
	g.fillRect(healthBarX, healthBarY, barWidth, barHeight);

	g.setColor(Color.GREEN);
	g.fillRect(healthBarX, healthBarY, filled, barHeight);

	g.setColor(Color.WHITE);
	g.drawRect(healthBarX, healthBarY, barWidth, barHeight);
    }

    /**
     * Returnerar spelarens aktuella loadout (vapen + passiva föremål).
     *
     * @return Spelarens LoadOut-objekt
     */
    public LoadOut getLoadOut() {
	return loadOut;
    }

    /**
     * Uppdaterar alla vapen i spelarens loadout och skjuter projektiler vid behov.
     *
     * @param projectiles Lista där nya projektiler läggs till
     * @param enemies     Lista över fiender som kan påverkas
     */
    public void updateWeapons(List<Projectile> projectiles, List<Enemy> enemies) {
	loadOut.update(this, projectiles, enemies);
    }

    /**
     * Hämtar spelarens bredd i pixlar.
     *
     * @return Bredden
     */
    public int getWidth() {
	return WIDTH;
    }

    /**
     * Hämtar spelarens höjd i pixlar.
     *
     * @return Höjden
     */
    public int getHeight() {
	return HEIGHT;
    }

    /**
     * Uppdaterar spelarens tillstånd, inklusive rörelse och animation.
     */
    public void update() {
	dx = dy = 0;
	final int speed = 3;
	if (keys.contains(KeyEvent.VK_W)) dy = -speed;
	if (keys.contains(KeyEvent.VK_S)) dy = speed;
	if (keys.contains(KeyEvent.VK_A)) dx = -speed;
	if (keys.contains(KeyEvent.VK_D)) dx = speed;

	move();

	if (idleAnimation != null) {
	    idleAnimation.update();
	}
    }

    /**
     * Renderar spelaren på skärmen, inklusive animation och hälsomätare.
     *
     * @param g      Grafikobjektet att rita med
     * @param camera Kameran som justerar koordinater
     */
    public void render(Graphics g, Camera camera) {
	BufferedImage frame = idleAnimation.getCurrentFrame();

	int screenX = (int) (x - camera.getPosition().x);
	int screenY = (int) (y - camera.getPosition().y);

	g.drawImage(frame, screenX, screenY, null);

	renderHealthBar(g, camera);
    }
}
