package se.liu.maxke580.items;

import se.liu.maxke580.entities.Player;
import se.liu.maxke580.weapons.Weapon;

/**
 * Ett passivt föremål som ökar räckvidden (radien) på alla spelarens vapen med 10% per nivå.
 * Effekten tillämpas kontinuerligt under spelets gång.
 */
public class RadiusBooster implements PassiveItem
{
    private int level = 1;

    /**
     * Uppdaterar spelarens vapen genom att öka deras radie (t.ex. för AoE-effekter).
     * Varje nivå ger en 10% ökning av vapenradien.
     *
     * @param player Spelaren vars vapen påverkas
     */
    @Override
    public void update(Player player) {
	for (Weapon weapon : player.getLoadOut().weapons) {
	    float radMult = 1.0f + level * 0.1f; // +10% per nivå
	    weapon.setRadiusMultiplier(radMult);
	}
    }

    /**
     * Metod som låter andra delar av programmet plocka ut den typen av föremål RadiusBooster är.
     * Används främst när LoadOut och LevelUpMenu ska ta reda på vilket föremål som ska läggas till/visas till/för spelaren.
     * @return Enum som talar om vilket föremål RadiusBooster är.
     */
    @Override
    public PassiveType getType() {
	return PassiveType.RADIUS_BOOSTER;
    }
    /**
     * Uppgraderar föremålet till nästa nivå, vilket ökar effekten.
     */
    @Override
    public void upgrade() {
	level++;
    }

    /**
     * Returnerar namnet på föremålet.
     *
     * @return En sträng som representerar namnet
     */
    @Override
    public String getName() {
	return "RadiusBooster";
    }

    /**
     * Returnerar nuvarande nivå på föremålet.
     *
     * @return Ett heltal som representerar nivå
     */
    @Override
    public int getLevel() {
	return level;
    }

}
