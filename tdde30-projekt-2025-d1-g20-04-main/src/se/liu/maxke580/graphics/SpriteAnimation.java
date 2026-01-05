package se.liu.maxke580.graphics;

import java.awt.image.BufferedImage;

/**
 * Hanterar en enkel sprite-animation genom att växla mellan flera bildrutor (frames).
 * Används för att animera sprites i spel, exempelvis gångcykler.
 */
public class SpriteAnimation {
    /** Array av bildrutor som animationen består av. */
    private BufferedImage[] frames;

    /** Index för nuvarande bildruta i animationen. */
    private int currentFrame;

    /** Tidsintervall mellan bildruta-byten i millisekunder. */
    private long frameTime;

    /** Tidpunkten då den senaste bildrutan byttes. */
    private long lastFrameChange;

    /**
     * Skapar en ny sprite-animation från en array av bildrutor och ett angivet tidsintervall.
     *
     * @param frames     Bildrutorna som animationen består av
     * @param frameTime  Tiden i millisekunder som varje ruta visas
     */
    public SpriteAnimation(BufferedImage[] frames, long frameTime) {
	this.frames = frames;
	this.frameTime = frameTime;
	this.currentFrame = 0;
	this.lastFrameChange = System.currentTimeMillis();
    }

    /**
     * Uppdaterar animationen. Om tillräckligt med tid har passerat byts bildrutan.
     */
    public void update() {
	long now = System.currentTimeMillis();
	if (now - lastFrameChange > frameTime) {
	    currentFrame = (currentFrame + 1) % frames.length;
	    lastFrameChange = now;
	}
    }

    /**
     * Skapar en {@code SpriteAnimation} från ett sprite-sheet.
     * Extraherar en rad av bildrutor med angiven storlek och antal.
     *
     * @param sheet       Sprite-sheet som innehåller animationen
     * @param frameWidth  Bredd på varje bildruta
     * @param frameHeight Höjd på varje bildruta
     * @param row         Radnummer (0-baserat) i sprite-sheeten att läsa från
     * @param numFrames   Antal bildrutor som ska användas
     * @param frameTime   Tid i millisekunder per ruta
     * @return En ny {@code SpriteAnimation} instans
     */
    public static SpriteAnimation fromSheet(BufferedImage sheet, int frameWidth, int frameHeight, int row, int numFrames, long frameTime) {
	int maxFrames = sheet.getWidth() / frameWidth;
	if (numFrames > maxFrames) {
	    System.err.println("⚠️ För många frames angivna! Justerar till " + maxFrames);
	    numFrames = maxFrames;
	}

	BufferedImage[] frames = new BufferedImage[numFrames];
	for (int i = 0; i < numFrames; i++) {
	    frames[i] = sheet.getSubimage(i * frameWidth, row * frameHeight, frameWidth, frameHeight);
	}
	return new SpriteAnimation(frames, frameTime);
    }

    /**
     * Returnerar den aktuella bildrutan som ska renderas.
     *
     * @return Nuvarande {@link BufferedImage} för animationen
     */
    public BufferedImage getCurrentFrame() {
	return frames[currentFrame];
    }
}
