package se.liu.maxke580.collision;

import se.liu.maxke580.entities.Enemy;
import se.liu.maxke580.projectiles.Projectile;

import java.util.Iterator;
import java.util.List;

/**
 * {@code CollisionManager} hanterar kollisioner mellan projektiler och fiender.
 * Om en projektil träffar en fiende tillämpas skada och projektilen tas bort.
 * Fiender som har dött tas också bort från spelet.
 */
public class CollisionManager {
    /** Krockradie i pixlar mellan projektil och fiende. */
    private static final float COLLISION_RADIUS = 16.0f;

    /**
     * Hanterar kollisioner mellan projektiler och fiender.
     * <ul>
     *     <li>Varje projektil kontrolleras mot varje fiende.</li>
     *     <li>Om avståndet mellan en projektil och en fiende är mindre än {@code COLLISION_RADIUS},
     *         anses det vara en träff.</li>
     *     <li>Fienden tar skada baserat på projektilens skada, och projektilen tas bort.</li>
     *     <li>Fiender som inte längre är vid liv tas bort från listan.</li>
     * </ul>
     *
     * @param projectiles Listan över alla aktiva projektiler i spelet
     * @param enemies     Listan över alla aktiva fiender i spelet
     */
    public static void handleCollisions(List<Projectile> projectiles, List<Enemy> enemies) {
	Iterator<Projectile> pIter = projectiles.iterator();

	while (pIter.hasNext()) {
	    Projectile p = pIter.next();

	    for (Enemy e : enemies) {
		float dx = p.getPosition().x - e.getPosition().x;
		float dy = p.getPosition().y - e.getPosition().y;
		float distance = (float) Math.sqrt(dx * dx + dy * dy);

		if (distance < COLLISION_RADIUS) {
		    e.takeDamage(p.getDamage());
		    pIter.remove();
		    break;
		}
	    }
	}

	// Rensa döda fiender
	enemies.removeIf(enemy -> !enemy.isAlive());
    }
}
