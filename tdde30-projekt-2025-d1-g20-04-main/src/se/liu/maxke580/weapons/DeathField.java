package se.liu.maxke580.weapons;

import se.liu.maxke580.entities.Player;
import se.liu.maxke580.entities.Enemy;
import se.liu.maxke580.graphics.Camera;
import se.liu.maxke580.projectiles.Projectile;

import java.awt.*;
import java.util.List;

/**
 * DeathField är ett område-vapen som skadar fiender inom en radie runt spelaren.
 * Skadan appliceras periodiskt med en viss takt (tickRate).
 * Vapnet kan uppgraderas för att öka radie, skada och tickfrekvens.
 */
public class DeathField extends AbstractWeapon {
    private static final int BASE_DAMAGE = 10;
    private static final int BASE_LEVEL = 1;
    private static final long BASE_TICK_RATE_MS = 100;
    private static final int BASE_RADIUS_PX = 60;

    private static final int MAX_LEVEL = 8;
    private static final int RADIUS_UPGRADE_AMOUNT = 20;
    private static final int DAMAGE_UPGRADE_AMOUNT = 10;
    private static final long TICK_RATE_REDUCTION_MS = 100;
    private static final long MIN_TICK_RATE_MS = 200;

    private static final int OVERLAY_RED = 255;
    private static final int OVERLAY_GREEN = 0;
    private static final int OVERLAY_BLUE = 0;
    private static final int OVERLAY_ALPHA = 80;

    /** Tidpunkt för senaste skade-tick */
    private long lastTickTime = 0;

    /** Tid mellan varje skade-tick i millisekunder */
    private long tickRate = BASE_TICK_RATE_MS;

    /** Radie för skadeområdet i pixlar */
    private int radius = BASE_RADIUS_PX;

    /**
     * Skapar en ny instans av DeathField med grundläggande skada och nivå.
     */
    public DeathField() {
	super(BASE_DAMAGE, BASE_LEVEL);
    }

    /**
     * Returnerar vapnets typ som används för identifikation och rendering.
     *
     * @return vapnets WeaponType
     */
    @Override
    public WeaponType getType() {
	return WeaponType.DEATH_FIELD;
    }

    /**
     * Uppdaterar vapnets effekt.
     * Skadar alla fiender inom radien runt spelaren om tillräckligt med tid har passerat.
     *
     * @param player spelaren som använder vapnet
     * @param projectiles lista av aktiva projektiler (används ej här)
     * @param enemies lista av fiender som kan ta skada
     */
    @Override
    public void update(Player player, List<Projectile> projectiles, List<Enemy> enemies) {
	long now = System.currentTimeMillis();
	if (now - lastTickTime >= tickRate) {
	    lastTickTime = now;

	    float px = player.getPosition().x + player.getWidth() / 2.0f;
	    float py = player.getPosition().y + player.getHeight() / 2.0f;

	    int actualDamage = Math.round(damage * damageMultiplier);
	    int actualRadius = Math.round(radiusMultiplier * radius);

	    for (Enemy enemy : enemies) {
		float ex = enemy.getPosition().x + enemy.getWidth() / 2.0f;
		float ey = enemy.getPosition().y + enemy.getHeight() / 2.0f;

		float dx = ex - px;
		float dy = ey - py;
		float distSq = dx * dx + dy * dy;

		if (distSq <= actualRadius * actualRadius) {
		    enemy.takeDamage(actualDamage);
		}
	    }
	}
    }

    /**
     * Uppgraderar vapnet till nästa nivå.
     * Varje nivå ökar radius, skada eller minskar tickRate (snabbare tick).
     * Maxnivå är 8.
     */
    @Override
    public void upgrade() {
	if (level >= MAX_LEVEL) return;

	level++;

	/**
	 * Här får jag severes i varje vapenklass för att den klagar på att man kan göra dessa till enums.
	 * I mitt fall är och ska dessa vara faktiska nummer, då de refererar till en faktisk uppräkning.
	 * Därav är detta ett false positive.
	 */
	switch (level) {
	    case 2, 5 -> radius += RADIUS_UPGRADE_AMOUNT;
	    case 3, 6, 8 -> damage += DAMAGE_UPGRADE_AMOUNT;
	    case 4, 7 -> tickRate = Math.max(MIN_TICK_RATE_MS, tickRate - TICK_RATE_REDUCTION_MS);
	}
    }


    /**
     * Returnerar det synliga namnet på vapnet.
     *
     * @return "Death Field"
     */
    @Override
    public String getName() {
	return "Death Field";
    }

    /**
     * Renderar vapnets område som en semi-transparent cirkel runt spelaren.
     *
     * @param g      Graphics-objekt för ritning
     * @param player spelaren som använder vapnet
     * @param camera kameran som justerar koordinater
     */
    @Override
    public void render(Graphics g, Player player, Camera camera) {
	g.setColor(new Color(OVERLAY_RED, OVERLAY_GREEN, OVERLAY_BLUE, OVERLAY_ALPHA));

	int px = (int) (player.getPosition().x - camera.getPosition().x) + player.getWidth() / 2;
	int py = (int) (player.getPosition().y - camera.getPosition().y) + player.getHeight() / 2;
	int actualRadius = Math.round(radiusMultiplier * radius);
	int drawX = px - actualRadius;
	int drawY = py - actualRadius;
	int diameter = actualRadius * 2;

	g.fillOval(drawX, drawY, diameter, diameter);
    }
}
