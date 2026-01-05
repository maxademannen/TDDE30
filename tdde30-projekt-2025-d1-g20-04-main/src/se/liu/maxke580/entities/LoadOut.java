package se.liu.maxke580.entities;

import se.liu.maxke580.items.PassiveType;
import se.liu.maxke580.projectiles.Projectile;
import se.liu.maxke580.weapons.Weapon;
import se.liu.maxke580.items.PassiveItem;
import se.liu.maxke580.weapons.WeaponType;

import java.util.ArrayList;
import java.util.List;

/**
 * Hanterar spelarens utrustning (loadout), inklusive vapen och passiva föremål.
 * Begränsar antalet vapen och passiva till max 3 vardera.
 */
public class LoadOut
{
    /** Maximalt antal vapen spelaren kan bära */
    private static final int MAX_WEAPONS = 3;

    /** Maximalt antal passiva föremål spelaren kan bära */
    private static final int MAX_PASSIVES = 3;

    /** Lista över spelarens utrustade vapen */
    public List<Weapon> weapons = new ArrayList<>();

    /** Lista över spelarens passiva föremål */
    private List<PassiveItem> passives = new ArrayList<>();

    /**
     * Försöker lägga till ett nytt vapen till loadouten.
     *
     * @param weapon Vapnet som ska läggas till
     * @return true om det lades till, false om maxgränsen är nådd
     */
    public boolean addWeapon(Weapon weapon) {
	if (weapons.size() >= MAX_WEAPONS) return false;
	weapons.add(weapon);
	return true;
    }

    /**
     * Försöker lägga till ett nytt passivt föremål till loadouten.
     *
     * @param passive Det passiva föremålet som ska läggas till
     * @return true om det lades till, false om maxgränsen är nådd
     */
    public boolean addPassive(PassiveItem passive) {
	if (passives.size() >= MAX_PASSIVES) return false;
	passives.add(passive);
	return true;
    }

    /**
     * Söker efter ett vapen i loadouten baserat på namn.
     *
     * @param name Namnet på vapnet som söks
     * @return Vapnet om det hittas, annars null
     */
    public Weapon findWeaponByType(WeaponType type) {
	for (Weapon weapon : weapons) {
	    if (weapon.getType().equals(type)) {
		return weapon;
	    }
	}
	return null;
    }


    /**
     * Söker efter ett passivt föremål i loadouten baserat på namn.
     *
     * @param name Namnet på föremålet som söks
     * @return Föremålet om det hittas, annars null
     */
    public PassiveItem findPassiveByType(PassiveType type) {
	for (PassiveItem item : passives) {
	    if (item.getType().equals(type)) { // Samma som för weapon, ignorerar varningen så jag tycker att den förklaras tydligt nog
		return item;
	    }
	}
	return null;
    }

    /**
     * Uppdaterar all utrustning i loadouten.
     * Anropar varje vapens och passivs uppdateringsmetod.
     *
     * @param player Spelaren som äger denna loadout
     * @param projectiles Lista att lägga till projektiler i
     * @param enemies Lista över aktiva fiender
     */
    public void update(Player player, List<Projectile> projectiles, List<Enemy> enemies) {
	for (Weapon weapon : weapons) {
	    weapon.update(player, projectiles, enemies);
	}
	for (PassiveItem passive : passives) {
	    passive.update(player);
	}
    }
}
