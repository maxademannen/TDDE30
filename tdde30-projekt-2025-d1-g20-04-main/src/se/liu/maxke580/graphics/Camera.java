package se.liu.maxke580.graphics;

import se.liu.maxke580.GameConstants;
import se.liu.maxke580.GameEngine;
import se.liu.maxke580.entities.Player;

import java.awt.geom.Point2D;

/**
 * Representerar en kamera som följer spelaren genom att justera renderingspositioner
 * relativt till spelarens plats i världen.
 */
public class Camera {
    /** Kamerans nuvarande X-koordinat i världen. */
    private float x;

    /** Kamerans nuvarande Y-koordinat i världen. */
    private float y;

    /** Kamerans synfält i bredd (pixlar). */
    private final int viewWidth;

    /** Kamerans synfält i höjd (pixlar). */
    private final int viewHeight;

    /**
     * Skapar en kamera med ett visst synfält. Bredd och höjd hämtas från {@link GameEngine}.
     */
    public Camera() {
	this.viewWidth = GameConstants.WIDTH;
	this.viewHeight = GameConstants.HEIGHT;
    }

    /**
     * Uppdaterar kamerans position så att den centreras på spelarens mittpunkt.
     *
     * @param player Spelaren som kameran ska följa
     */
    public void update(Player player) {
	this.x = player.getPosition().x + player.getWidth() / 2.0f - viewWidth / 2.0f;
	this.y = player.getPosition().y + player.getHeight() / 2.0f - viewHeight / 2.0f;
    }


    /**
     * Hämtar entitetens nuvarande position som ett punktobjekt.
     *
     * @return Positionen i spelvärlden som Point2D.Float
     */
    public Point2D.Float getPosition() {
	return new Point2D.Float(x, y);
    }

}
