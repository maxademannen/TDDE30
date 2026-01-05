package se.liu.maxke580.graphics;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Ansvarar för att rita bakgrundstiles som upprepas över spelvärlden.
 * Tiles väljs slumpmässigt baserat på koordinater för att skapa en deterministisk men varierad bakgrund.
 */
public class TileSpawner {
    private static final Logger LOGGER = Logger.getLogger(TileSpawner.class.getName());

    /** Array av små tiles (32x32 pixlar) som används för att fylla världen. */
    private final BufferedImage[] smallTiles = new BufferedImage[3];

    /** Standardstorlek för en tile. */
    private static final int TILE_SIZE = 32;

    /**
     * Skapar en ny {@code TileSpawner} och laddar in bakgrundsbilderna.
     */
    public TileSpawner() throws TileLoadingException {
	loadTiles();
    }

    /**
     * Läser in tile-bilder från resurser. Loggar och kastar {@code TileLoadingException} vid fel.
     */
    private void loadTiles() throws TileLoadingException {
	try {
	    smallTiles[0] = ImageIO.read(getClass().getResource("/sprites/background/tile1.jpg"));
	    smallTiles[1] = ImageIO.read(getClass().getResource("/sprites/background/tile2.jpg"));
	    smallTiles[2] = ImageIO.read(getClass().getResource("/sprites/background/tile3.jpg"));
	} catch (IOException e) {
	    LOGGER.log(Level.SEVERE, "Kunde inte läsa in tile-bilder", e);
	    throw new TileLoadingException("Kunde inte läsa in tile-bilder", e);
	}
    }

    /**
     * Renderar tiles över hela skärmen relativt till kamerans position.
     * Tiles väljs deterministiskt baserat på koordinater för att få ett slumpmässigt men stabilt utseende.
     */
    public void render(Graphics2D g, Camera camera, int screenWidth, int screenHeight) {
	float camX = camera.getPosition().x;
	float camY = camera.getPosition().y;

	int tileSize = TILE_SIZE;

	int startX = (int) Math.floor(camX / tileSize) - 1;
	int startY = (int) Math.floor(camY / tileSize) - 1;
	int endX = (int) Math.ceil((camX + screenWidth) / tileSize) + 1;
	int endY = (int) Math.ceil((camY + screenHeight) / tileSize) + 1;

	for (int y = startY; y <= endY; y++) {
	    for (int x = startX; x <= endX; x++) {
		long hash = hashCoords(x, y);
		long worldSeed = 1337;

		/**
		 * Skapar en ny instans av {@code Random} för varje tile-koordination baserat på
		 * ett deterministiskt frö (worldSeed + hash). Detta säkerställer att samma koordinater
		 * alltid genererar samma tile, vilket ger ett stabilt men varierat bakgrundsutseende.

		 * Varningen om att undvika nya instanser av {@code Random} kan ignoreras här eftersom
		 * det är ett specifikt krav för att varje tile ska ha ett förutsägbart slumpmässigt
		 * resultat baserat på dess koordinater. Att använda en global {@code Random} skulle
		 * ge inkonsekventa resultat beroende på renderingsordning.
		 */

		Random rand = new Random(worldSeed + hash);
		BufferedImage tile = smallTiles[rand.nextInt(smallTiles.length)];

		float drawX = x * tileSize - camX;
		float drawY = y * tileSize - camY;

		g.drawImage(tile, Math.round(drawX), Math.round(drawY), tileSize, tileSize, null);
	    }
	}
    }

    /**
     * Skapar en deterministisk hash från tile-koordinater för att säkerställa konsekvent tile-val.
     */
    private long hashCoords(int x, int y) {
	long hash = 31L;
	hash = hash * 17 + x;
	hash = hash * 17 + y;
	return hash;
    }
}
