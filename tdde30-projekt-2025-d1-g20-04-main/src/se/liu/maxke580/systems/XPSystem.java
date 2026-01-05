package se.liu.maxke580.systems;

/**
 * XPSystem hanterar erfarenhetspoäng, level up-logik och nivåkurvor.
 */
public class XPSystem {
    private int currentXP = 0;
    private int xpToLevel = 30;
    private int level = 1;

    /**
     * Lägger till erfarenhetspoäng.
     * @param amount Mängden XP att lägga till.
     */
    public void gainXP(int amount) {
	currentXP += amount;
    }

    /**
     * Kollar om spelaren har tillräckligt med XP för att gå upp i level.
     * @return true om spelaren ska levla upp.
     */
    public boolean shouldLevelUp() {
	return currentXP >= xpToLevel;
    }

    /**
     * Utför level up, ökar nivån och justerar XP-tröskeln.
     */
    public void levelUp() {
	currentXP -= xpToLevel;
	level++;
	xpToLevel += 25; // Justera detta för att skapa en progression
    }

    public int getCurrentXP() {
	return currentXP;
    }

    public int getXpToLevel() {
	return xpToLevel;
    }

    public int getLevel() {
	return level;
    }
}
