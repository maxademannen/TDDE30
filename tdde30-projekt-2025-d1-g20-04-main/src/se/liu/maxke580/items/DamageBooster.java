package se.liu.maxke580.items;

import se.liu.maxke580.entities.Player;
import se.liu.maxke580.weapons.Weapon;

/**
 * Ett passivt föremål som ökar skadan för alla spelarens vapen.
 * Varje nivå ger +10% extra skada genom att multiplicera vapnens skada med en faktor.
 */
public class DamageBooster implements PassiveItem {
    /** Nivå på föremålet. Varje nivå ökar skadan med 10%. */
    private int level = 1;

    /**
     * Uppdaterar spelarens vapen så att deras skada multipliceras med
     * en faktor baserat på detta föremåls nivå.
     *
     * @param player Spelaren vars vapen ska påverkas
     */
    @Override
    public void update(Player player) {
	for (Weapon weapon : player.getLoadOut().weapons) {
	    float base = 1.0f + level * 0.1f; // +10% per nivå
	    weapon.setDamageMultiplier(base);
	}
    }

    /**
     * Uppgraderar föremålet, vilket ökar dess nivå med 1.
     * Varje nivå ger ytterligare 10% skada.
     */
    @Override
    public void upgrade() {
	level++;
    }

    /**
     * Metod som låter andra delar av programmet plocka ut den typen av föremål DamageBooster är.
     * Används främst när LoadOut och LevelUpMenu ska ta reda på vilket föremål som ska läggas till/visas till/för spelaren.
     * @return Enum som talar om vilket föremål DamageBooster är.
     */
    @Override
    public PassiveType getType() {
	return PassiveType.DAMAGE_BOOSTER;
    }
    /**
     * Returnerar föremålets namn.
     *
     * @return En sträng som representerar föremålets namn
     */
    @Override
    public String getName() {
	return "Sharpened Ammo";
    }

    /**
     * Returnerar nuvarande nivå på föremålet.
     *
     * @return En heltalsnivå som representerar hur många gånger föremålet har uppgraderats
     */
    @Override
    public int getLevel() {
	return level;
    }

    /**
     * Returnerar en kort beskrivning av vad föremålet gör.
     *
     * @return En sträng som beskriver skadeförstärkningen
     */
}
