package se.liu.maxke580.weapons;

import se.liu.maxke580.entities.Player;
import se.liu.maxke580.entities.Enemy;
import se.liu.maxke580.graphics.Camera;
import se.liu.maxke580.projectiles.Projectile;

import java.awt.*;
import java.util.List;
import java.util.Random;

/**
 * {@code ProximityMine} är ett vapen som kastar ut minor kring spelaren.
 * Minorna är stationära projektiler som ligger kvar tills fiender kommer nära och tar skada.
 * Vid uppgraderingar ökar skada, antal minor eller hur ofta de kastas.
 */
public class ProximityMine extends AbstractWeapon {

    /** Som en snabb liten kommentar:

     * Jag får en massa NamingIssues som relaterar till den här klassen för att den anser att "proximity" kan delas upp i 3 ord:
     * "Pro", "Xi" och "Mity". Proximity är ett ord, så jag väljer att bortse från detta helt och hållet.

     * Jag får även ett severe här som pratar om att göra om sekventiella konstanter till enum.
     * Detta upplever jag är ett false positive då dessa berör helt olika saker och att göra dem till en enum skulle
     * göra saker markant stökigare både för mig och den som läser koden. Detta ger mycket högre tydlighet i mina ögon.

     * */

    // === Grundinställningar ===
    private static final int BASE_DAMAGE = 20;
    private static final int BASE_LEVEL = 1;
    private static final long BASE_FIRE_RATE_MS = 5000;
    private static final int BASE_MINE_COUNT = 1;
    private static final float BASE_RADIUS = 50.0f;

    // === Uppgraderingsinställningar ===
    private static final int MAX_LEVEL = 8;
    private static final int DAMAGE_INCREASE = 10;
    private static final int MINE_INCREASE = 2;
    private static final long FIRE_RATE_DECREASE_MS = 1000;
    private static final long MIN_FIRE_RATE_MS = 1000;

    // === Projektilinställningar ===
    private static final float RADIUS_MULTIPLIER = 4.0f;

    // === Slumpgenerator för minor ===
    private static final Random RAND = new Random();

    /** Tidpunkt för senaste kast (millisekunder). */
    private long lastCastTime = 0;

    /** Tiden mellan kast (millisekunder). */
    private long fireRate = BASE_FIRE_RATE_MS;

    /** Antal minor som kastas vid varje tillfälle. */
    private int numMines = BASE_MINE_COUNT;

    /**
     * Skapar ett nytt {@code ProximityMine}-vapen med grundvärden.
     */
    public ProximityMine() {
	super(BASE_DAMAGE, BASE_LEVEL);
    }

    /**
     * Returnerar vapnets typ.
     *
     * @return {@code WeaponType.PROXIMITY_MINE}
     */
    @Override
    public WeaponType getType() {
	return WeaponType.PROXIMITY_MINE;
    }

    /**
     * Uppdaterar vapnet genom att kasta ut minor om tillräcklig tid passerat.
     * Minorna placeras slumpmässigt inom en radie runt spelaren.
     *
     * @param player      spelaren som kastar minorna
     * @param projectiles lista där minor läggs till
     * @param enemies     lista över fiender (ej använd i denna klass)
     */
    @Override
    public void update(Player player, List<Projectile> projectiles, List<Enemy> enemies) {
	long now = System.currentTimeMillis();
	if (now - lastCastTime >= fireRate) {
	    lastCastTime = now;

	    float px = player.getPosition().x + player.getWidth() / 2.0f;
	    float py = player.getPosition().y + player.getHeight() / 2.0f;

	    for (int i = 0; i < numMines; i++) {
		float angle = RAND.nextFloat() * (float) (2 * Math.PI);
		/** Radie där minor slumpmässigt kastas runt spelaren. */
		float distance = RAND.nextFloat() * BASE_RADIUS;

		float offsetX = (float) Math.cos(angle) * distance;
		float offsetY = (float) Math.sin(angle) * distance;

		float spawnX = px + offsetX;
		float spawnY = py + offsetY;

		int actualDamage = Math.round(damage * damageMultiplier);
		Projectile mine = new Projectile(spawnX, spawnY, 0, 0, actualDamage);
		mine.setRadiusMultiplier(radiusMultiplier * RADIUS_MULTIPLIER);
		projectiles.add(mine);
	    }
	}
    }

    /**
     * Uppgraderar vapnet med ökad skada, minor eller kastfrekvens beroende på nivå.
     * Maxnivå är 8.
     */
    @Override
    public void upgrade() {
	if (level >= MAX_LEVEL) return;

	level++;

	/** Här får jag severes i varje vapenklass för att den klagar på att man kan göra dessa till enums.
	 * I mitt fall är och ska dessa vara faktiska nummer, då de refererar till en faktisk uppräkning.
	 * Därav är detta false positive.
	 * */
	switch (level) {
	    case 2, 5, 8 -> damage += DAMAGE_INCREASE;
	    case 3, 6 -> numMines += MINE_INCREASE;
	    case 4, 7 -> fireRate = Math.max(MIN_FIRE_RATE_MS, fireRate - FIRE_RATE_DECREASE_MS);
	}
    }

    /**
     * Returnerar vapnets visningsnamn.
     *
     * @return strängen "Proximity Mine"
     */
    @Override
    public String getName() {
	return "Proximity Mine";
    }

    /**
     * Metod för rendering, används inte för denna klass då
     * den ritar ut projektiler som är separata entities, men behövs för abstrakta klassen.
     * @param g      Graphics-objekt som används för ritning
     * @param player spelaren som använder vapnet
     * @param camera kameran som hanterar visningsområdet
     */
    @Override public void render(final Graphics g, final Player player, final Camera camera) {

    }
}
