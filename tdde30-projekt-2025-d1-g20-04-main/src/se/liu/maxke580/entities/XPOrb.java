package se.liu.maxke580.entities;

import se.liu.maxke580.graphics.Camera;

import java.awt.*;
import java.awt.geom.Ellipse2D;

/**
 * Representerar ett XP-orb som spelaren kan plocka upp för att få erfarenhetspoäng.
 * Orber rör sig långsamt mot spelaren när denne befinner sig inom en viss radie.
 */
public class XPOrb extends Entity {
    private static final int SIZE = 8;
    private int xpValue;

    /**
     * Skapar ett XPOrb-objekt vid angiven position med ett visst XP-värde.
     *
     * @param x       Orbens X-koordinat i världen
     * @param y       Orbens Y-koordinat i världen
     * @param xpValue Mängden XP spelaren får vid uppsamling
     */
    public XPOrb(float x, float y, int xpValue) {
	super(x, y, 1); // Anropar Entitys konstruktor med dummy-hälsa
	this.xpValue = xpValue;
    }

    /**
     * Renderar XP-orben på skärmen relativt till kamerans position.
     *
     * @param g      Grafikobjekt att rita med
     * @param camera Kameran som används för att justera koordinater
     */
    public void render(Graphics g, Camera camera) {
	g.setColor(Color.CYAN);
	int screenX = (int) (x - camera.getPosition().x);
	int screenY = (int) (y - camera.getPosition().y);
	g.fillOval(screenX, screenY, SIZE, SIZE);
    }

    /**
     * Returnerar orbens gräns som används för kollision eller uppsamling.
     *
     * @return En {@link Ellipse2D.Float} som representerar orbens kollisionsgräns
     */
    @Override
    public Rectangle getBounds() {
	return new Rectangle((int) x, (int) y, SIZE, SIZE);
    }


    /**
     * Returnerar hur mycket XP denna orb ger.
     *
     * @return XP-värdet
     */
    public int getXpValue() {
	return xpValue;
    }
}
