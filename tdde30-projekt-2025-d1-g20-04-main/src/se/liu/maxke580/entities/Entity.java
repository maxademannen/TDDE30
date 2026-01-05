package se.liu.maxke580.entities;

import java.awt.*;
import java.awt.geom.Point2D;

/**
 * Abstrakt basklass för alla entiteter i spelet, såsom spelare och fiender.
 * Hanterar grundläggande position, rörelse, hälsa och rendering.
 */
public abstract class Entity {
    /** X-koordinat i spelvärlden */
    protected float x;

    /** Y-koordinat i spelvärlden */
    protected float y;

    /** Förändring i x-led per uppdatering */
    protected float dx;

    /** Förändring i y-led per uppdatering */
    protected float dy;

    /** Aktuell hälsa */
    protected int health;

    /** Maximal hälsa */
    protected int maxHealth;

    /**
     * Skapar en ny entitet med angiven position och hälsa.
     *
     * @param x Startposition i x-led
     * @param y Startposition i y-led
     * @param health Start- och maxhälsa
     */
    protected Entity(float x, float y, int health) {
	this.x = x;
	this.y = y;
	this.health = health;
	this.maxHealth = health;
    }


    /**
     * Hämtar entitetens nuvarande position som ett punktobjekt.
     *
     * @return Positionen i spelvärlden som Point2D.Float
     */
    public Point2D.Float getPosition() {
	return new Point2D.Float(x, y);
    }


    /**
     * Hämtar entitetens x-koordinat.
     *
     * @return X-position
     */

    /**
     * Flyttar entiteten enligt aktuell dx och dy.
     */
    public void move() {
	x += dx;
	y += dy;
    }

    /**
     * Hämtar entitetens nuvarande hälsa.
     *
     * @return Aktuell hälsa
     */
    public int getHealth() {
	return health;
    }

    /**
     * Minskar entitetens hälsa med angivet värde.
     * Om hälsan går under noll sätts den till noll.
     *
     * @param amount Hur mycket skada entiteten tar
     */
    public void takeDamage(int amount) {
	health -= amount;
	if (health < 0) health = 0;
    }


    /**
     * Hämtar entitetens kollisionsrektangel.
     *
     * @return En 32x32-rektangel placerad vid entitetens position
     */
    public Rectangle getBounds() {
	return new Rectangle((int) x, (int) y, 32, 32); // Standardstorlek
    }
}
