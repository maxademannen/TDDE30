package se.liu.maxke580.weapons;

import se.liu.maxke580.entities.Player;
import se.liu.maxke580.entities.Enemy;
import se.liu.maxke580.graphics.Camera;
import se.liu.maxke580.projectiles.Projectile;

import java.util.List;
import java.awt.Graphics;

/**
 * Interface för vapen i spelet.
 * Definierar grundläggande funktionalitet som alla vapen måste implementera,
 * såsom uppdatering, rendering, uppgradering och hantering av nivåer och multiplikatorer.
 */
public interface Weapon {

    /**
     * Uppdaterar vapnets logik.
     * Här kan vapen skjuta, skapa projektiler, påverka fiender etc.
     *
     * @param player spelaren som använder vapnet
     * @param projectiles lista där nya projektiler kan läggas till
     * @param enemies lista över fiender i spelet
     */
    void update(Player player, List<Projectile> projectiles, List<Enemy> enemies);

    /**
     * Renderar vapnet grafiskt.
     * Implementering är valfri och kan användas för att rita t.ex. specialeffekter eller område.
     *
     * @param g Graphics-objekt som används för att rita
     * @param player spelaren som använder vapnet
     * @param camera kameran som används för att justera ritning på skärmen
     */
    void render(Graphics g, Player player, Camera camera);

    /**
     * Uppgraderar vapnet till nästa nivå.
     * Beroende på implementation kan detta t.ex. öka skada, hastighet eller antal projektiler.
     */
    void upgrade();

    /**
     * Hämtar vapnets namn.
     *
     * @return namn på vapnet
     */
    String getName();

    WeaponType getType();


    /**
     * Hämtar vapnets nuvarande nivå.
     *
     * @return vapnets nivå som ett heltal
     */
    int getLevel();

    /**
     * Sätter en multiplikator för skada.
     * Kan användas för att temporärt eller permanent modifiera skadan som vapnet gör.
     *
     * @param multiplier multiplikator för skada
     */
    void setDamageMultiplier(float multiplier);

    /**
     * Sätter en multiplikator för radie.
     * Kan påverka t.ex. explosionsstorlek eller räckvidd.
     *
     * @param radiusMultiplier multiplikator för radie
     */
    void setRadiusMultiplier(float radiusMultiplier);
}
