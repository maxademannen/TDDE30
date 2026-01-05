package se.liu.maxke580.projectiles;

import se.liu.maxke580.graphics.Camera;

import java.awt.*;
import java.awt.geom.Point2D;

/**
 * Representerar ett projektilobjekt som färdas i en viss riktning
 * och kan orsaka skada vid kollision med fiender eller andra mål.
 */
public class Projectile {
    private float x, y;
    private float dx, dy;
    private int damage;

    private static final int SIZE = 6;
    private float radiusMultiplier = 1.0f;

    /**
     * Skapar en ny projektil vid en viss position, med en rörelseriktning och skada.
     *
     * @param x      Startpositionens X-koordinat
     * @param y      Startpositionens Y-koordinat
     * @param dx     Rörelse i X-led per uppdatering
     * @param dy     Rörelse i Y-led per uppdatering
     * @param damage Mängden skada projektilen orsakar
     */
    public Projectile(float x, float y, float dx, float dy, int damage) {
	this.x = x;
	this.y = y;
	this.dx = dx;
	this.dy = dy;
	this.damage = damage;
    }

    /**
     * Plockar ut en projektils aktuella position, som representeras av två floats, en för x-led och en för y-led
     * @return Returnerar en 2d koordinat uppdelad i x- och y-position
     */
    public Point2D.Float getPosition() {
	return new Point2D.Float(x, y);
    }

    /**
     * Uppdaterar projektilets position genom att applicera rörelsen (dx, dy).
     */
    public void update() {
	x += dx;
	y += dy;
    }

    /**
     * Renderar projektilen på skärmen i förhållande till kamerans position.
     *
     * @param g      Grafikobjekt att rita med
     * @param camera Kameran som justerar renderingspositionen
     */
    public void render(Graphics g, Camera camera) {
	int screenX = (int) (x - camera.getPosition().x);
	int screenY = (int) (y - camera.getPosition().y);

	int finalSize = Math.round(SIZE * radiusMultiplier);
	g.setColor(Color.YELLOW);
	g.fillOval(screenX, screenY, finalSize, finalSize);
    }

    /**
     * Returnerar en rektangel som representerar projektilets kollisionsgräns.
     *
     * @return En {@link Rectangle} med storlek justerad efter radie-multiplikatorn
     */
    public Rectangle getBounds() {
	int finalSize = Math.round(SIZE * radiusMultiplier);
	return new Rectangle((int) x, (int) y, finalSize, finalSize);
    }

    /**
     * Returnerar hur mycket skada denna projektil orsakar.
     *
     * @return Skadevärde
     */
    public int getDamage() {
	return damage;
    }


    /**
     * Sätter en multiplikator för projektilens storlek (radie) vid rendering och kollision.
     *
     * @param radiusMultiplier Faktor att multiplicera radien med (1.0 = normal storlek)
     */
    public void setRadiusMultiplier(float radiusMultiplier) {
	this.radiusMultiplier = radiusMultiplier;
    }
}
