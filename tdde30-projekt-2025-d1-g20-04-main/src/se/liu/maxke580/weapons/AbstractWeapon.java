package se.liu.maxke580.weapons;

import se.liu.maxke580.entities.Player;
import se.liu.maxke580.graphics.Camera;

import java.awt.*;

/**
 * Abstrakt basklass för vapen som implementerar gemensam funktionalitet.
 * Hanterar nivå, skada och multiplikatorer för skada och räckvidd.
 * Underklasser kan skriva över render-metoden för att rita vapnet.
 */
public abstract class AbstractWeapon implements Weapon {
    /** Vapnets nuvarande nivå */
    protected int level = 1;

    /** Vapnets bas-skada */
    protected int damage;

    /** Multiplikator för vapnets skada */
    protected float damageMultiplier = 1.0f;

    /** Multiplikator för vapnets räckvidd */
    protected float radiusMultiplier = 1.0f;

    protected AbstractWeapon(int baseDamage, int baseLevel) {
	this.damage = baseDamage;
	setLevel(baseLevel); // Använder upgrade()-logiken om baseLevel > 1
    }

    /**
     * Sätter vapnets nivå och uppgraderar det successivt upp till given nivå.
     *
     * @param level önskad nivå att sätta vapnet till (minst 1)
     */
    public void setLevel(int level) {
	this.level = 1;
	for (int i = 2; i <= level; i++) {
	    upgrade();
	}
    }

    /**
     * Sätter vapnets bas-skada.
     *
     * @param damage skadans värde
     */
    public void setDamage(int damage) {
	this.damage = damage;
    }

    /**
     * Returnerar vapnets nuvarande nivå.
     *
     * @return vapnets nivå
     */
    @Override
    public int getLevel() {
	return level;
    }

    /**
     * Sätter skademultiplikatorn för vapnet.
     *
     * @param multiplier multiplikatorvärdet (t.ex. 1.1 för +10%)
     */
    @Override
    public void setDamageMultiplier(final float multiplier) {
	this.damageMultiplier = multiplier;
    }

    /**
     * Sätter räckviddsmultiplikatorn för vapnet.
     *
     * @param radiusMultiplier multiplikatorvärdet för räckvidd
     */
    @Override
    public void setRadiusMultiplier(final float radiusMultiplier) {
	this.radiusMultiplier = radiusMultiplier;
    }

    /**
     * Renderar vapnet på skärmen. Underklasser bör skriva över denna metod för att rita vapnet.
     *
     * @param g      Graphics-objekt som används för ritning
     * @param player spelaren som använder vapnet
     * @param camera kameran som hanterar visningsområdet
     */
    public abstract void render(Graphics g, Player player, Camera camera);
}
