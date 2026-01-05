package se.liu.maxke580.weapons;

import se.liu.maxke580.entities.Player;
import se.liu.maxke580.entities.Enemy;
import se.liu.maxke580.graphics.Camera;
import se.liu.maxke580.projectiles.Projectile;

import java.awt.*;
import java.util.List;

/**
 * MagicWand är ett vapen som skjuter magiska projektiler mot närmaste fiender.
 * Antalet projektiler, skada och eldhastighet ökar vid uppgraderingar.
 */
public class MagicWand extends AbstractWeapon {
    private static final int BASE_DAMAGE = 15;
    private static final int BASE_LEVEL = 1;
    private static final long BASE_FIRE_RATE = 500;
    private static final int BASE_PROJECTILES = 1;

    /** Tidpunkt för senaste skott */
    private long lastShotTime = 0;

    /** Tiden mellan varje skott i millisekunder */
    private long fireRate = BASE_FIRE_RATE;

    /** Antal projektiler som skjuts varje gång */
    private int numProjectiles = BASE_PROJECTILES;

    /**
     * Skapar en ny instans av MagicWand med grundskada och nivå.
     */
    public MagicWand() {
	super(BASE_DAMAGE, BASE_LEVEL);
    }

    @Override
    public WeaponType getType() {
	return WeaponType.MAGIC_WAND;
    }


    /**
     * Uppdaterar vapnets tillstånd och skjuter projektiler mot närmaste fiender
     * om eldhastigheten tillåter det.
     *
     * @param player spelaren som använder vapnet
     * @param projectiles listan där nya projektiler läggs till
     * @param enemies lista av fiender som kan skjutas på
     */
    @Override
    public void update(Player player, List<Projectile> projectiles, List<Enemy> enemies) {
	long now = System.currentTimeMillis();
	if (now - lastShotTime >= fireRate) {
	    lastShotTime = now;

	    List<Enemy> targets = findClosestEnemies(player, enemies, numProjectiles);

	    float px = player.getPosition().x + player.getWidth() / 2.0f;
	    float py = player.getPosition().y + player.getHeight() / 2.0f;

	    for (Enemy enemy : targets) {
		float dx = enemy.getPosition().x + enemy.getWidth() / 2.0f - px;
		float dy = enemy.getPosition().y + enemy.getHeight() / 2.0f - py;
		float mag = (float) Math.sqrt(dx * dx + dy * dy);
		dx /= mag;
		dy /= mag;

		int actualDamage = Math.round(damage * damageMultiplier);
		projectiles.add(new Projectile(px, py, dx * 5, dy * 5, actualDamage));
	    }
	}
    }

    /**
     * Hjälpmetod som returnerar de närmaste fienderna till spelaren, upp till ett visst antal.
     *
     * @param player spelaren som används som referenspunkt
     * @param enemies lista av fiender att välja från
     * @param count antal närmaste fiender att returnera
     * @return lista med närmaste fiender
     */
    private List<Enemy> findClosestEnemies(Player player, List<Enemy> enemies, int count) {
	return enemies.stream()
		.sorted((a, b) -> Float.compare(distance(a, player), distance(b, player)))
		.limit(count)
		.toList();
    }

    /**
     * Beräknar kvadrerat avstånd mellan en fiende och spelaren.
     * (Används för sortering, så kvadratroten behövs inte.)
     *
     * @param e fienden
     * @param p spelaren
     * @return kvadrerat avstånd mellan fiende och spelare
     */
    private float distance(Enemy e, Player p) {
	float dx = (e.getPosition().x + e.getWidth() / 2.0f) - (p.getPosition().x + p.getWidth() / 2.0f);
	float dy = (e.getPosition().y + e.getHeight() / 2.0f) - (p.getPosition().y + p.getHeight() / 2.0f);
	return dx * dx + dy * dy;
    }

    /**
     * Uppgraderar vapnet till nästa nivå, vilket ökar skada, antal projektiler eller eldhastighet.
     * Maxnivå är 8.
     */
    @Override
    public void upgrade() {
	if (level >= 8) return;

	level++;

	/** Här får jag severes i varje vapenklass för att den klagar på att man kan göra dessa till enums.
	 * I mitt fall är och ska dessa vara faktiska nummer, då de refererar till en faktisk uppräkning.
	 * Därav är detta false positive.
	 * */
	switch (level) {
	    case 2, 5, 8 -> damage += 5;
	    case 3, 6 -> numProjectiles = 2;
	    case 4, 7 -> fireRate = Math.max(100, fireRate - 100);
	}
    }

    /**
     * Returnerar vapnets namn.
     *
     * @return vapnets namn, "Magic Wand"
     */
    @Override
    public String getName() {
	return "Magic Wand";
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

