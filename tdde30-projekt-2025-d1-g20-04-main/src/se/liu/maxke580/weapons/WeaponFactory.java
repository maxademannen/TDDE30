package se.liu.maxke580.weapons;

import java.util.Random;
import java.util.List;
import java.util.ArrayList;

/**
 * Fabrikklass för att skapa instanser av olika vapen.
 * Ger metoder för att skapa specifika vapen eller ett slumpmässigt vapen.
 */
public class WeaponFactory {

    private static final Random RANDOM = new Random();

    /**
     * Skapar och returnerar en ny instans av MagicWand.
     * Initierar vapnet med grundskada och nivå.
     *
     * @return en ny MagicWand instans
     */
    public static Weapon createMagicWand() {
	MagicWand wand = new MagicWand();
	return wand;
    }

    /**
     * Skapar och returnerar en ny instans av DeathField.
     * Initierar vapnet med grundskada och nivå.
     *
     * @return en ny DeathField instans
     */
    public static Weapon createDeathField() {
	DeathField deathField = new DeathField();
	return deathField;
    }

    /**
     * Skapar och returnerar en ny instans av ProximityMine.
     * Initierar vapnet med grundskada och nivå.
     *
     * @return en ny ProximityMine instans
     */
    public static Weapon createProximityMine() {
	ProximityMine proximityMine = new ProximityMine();
	return proximityMine;
    }

    /**
     * Skapar och returnerar ett slumpmässigt vapen från de tillgängliga vapnen.
     *
     * @return en slumpmässigt vald instans av ett vapen
     */
    public static Weapon createRandomWeapon() {
	List<Weapon> possibleWeapons = new ArrayList<>();
	possibleWeapons.add(createMagicWand());
	possibleWeapons.add(createDeathField());
	possibleWeapons.add(createProximityMine());

	int index = RANDOM.nextInt(possibleWeapons.size());
	return possibleWeapons.get(index);
    }
}
