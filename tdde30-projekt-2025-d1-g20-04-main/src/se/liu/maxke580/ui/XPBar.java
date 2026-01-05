package se.liu.maxke580.ui;

import se.liu.maxke580.systems.XPSystem;

import java.awt.*;

/**
 * Visar en grafisk XP-bar (erfarenhetsmätare) för spelaren.
 * XPBar ansvarar för att visa aktuell nivå och XP-fyllnad,
 * samt hantera XP-tillväxt och nivåuppgång.
 */
public class XPBar {
    /** System för att hantera spelarens erfarenhetspoäng och nivå. */
    private XPSystem xpSystem;

    /** Bredden på XP-baren i pixlar. */
    private static final int BAR_WIDTH = 200;

    /** Höjden på XP-baren i pixlar. */
    private static final int BAR_HEIGHT = 20;

    /** X-koordinaten där XP-baren ritas. */
    private static final int BAR_X = 20;

    /** Y-koordinaten där XP-baren ritas. */
    private static final int BAR_Y = 20;

    /** X-offset för texten i baren. */
    private static final int TEXT_OFFSET_X = 5;

    /** Y-position för texten i baren. */
    private static final int TEXT_BASELINE_Y = 15;

    /**
     * Skapar en ny XPBar och initierar XP-systemet.
     */
    public XPBar() {
	xpSystem = new XPSystem();
    }

    /**
     * Lägger till erfarenhetspoäng till XP-systemet.
     *
     * @param amount mängden XP som ska läggas till
     */
    public void addXP(int amount) {
	xpSystem.gainXP(amount);
    }

    /**
     * Kontrollerar om spelaren är redo att gå upp i nivå.
     *
     * @return true om XP-systemet indikerar att nivåuppgång ska ske, annars false
     */
    public boolean isReadyToLevelUp() {
	return xpSystem.shouldLevelUp();
    }

    /**
     * Utför nivåuppgång i XP-systemet.
     */
    public void levelUp() {
	xpSystem.levelUp();
    }

    /**
     * Ritar XP-baren på skärmen med aktuell XP-status och nivå.
     *
     * @param g Graphics-objekt som används för att rita XP-baren
     */
    public void render(Graphics g) {
	// Bakgrund till XP-baren
	g.setColor(Color.GRAY);
	g.fillRect(BAR_X, BAR_Y, BAR_WIDTH, BAR_HEIGHT);

	// Fylld XP baserat på procent
	int currentXP = xpSystem.getCurrentXP();
	int xpToLevel = xpSystem.getXpToLevel();
	float percent = (float) currentXP / xpToLevel;
	int filledWidth = (int) (BAR_WIDTH * percent);

	g.setColor(Color.CYAN);
	g.fillRect(BAR_X, BAR_Y, filledWidth, BAR_HEIGHT);

	// Text ovanpå baren
	g.setColor(Color.BLACK);
	g.setFont(new Font("Arial", Font.BOLD, 14));
	g.drawString("Level " + xpSystem.getLevel(), BAR_X + TEXT_OFFSET_X, BAR_Y + TEXT_BASELINE_Y);
    }
}
