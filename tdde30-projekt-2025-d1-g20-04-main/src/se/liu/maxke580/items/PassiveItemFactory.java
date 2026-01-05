package se.liu.maxke580.items;

import java.util.Random;

/**
 * En fabriksklass för att skapa passiva föremål (implementeringar av {@link PassiveItem}).
 * Används för att slumpmässigt generera nya passiva föremål eller för att identifiera deras namn.
 */
public class PassiveItemFactory {

    private static final Random RANDOM = new Random();

    /**
     * Skapar ett slumpmässigt valt passivt föremål.
     * För närvarande finns två möjliga val: {@link DamageBooster} och {@link RadiusBooster}.
     *
     * @return Ett nytt {@link PassiveItem}-objekt
     */
    public static PassiveItem createRandomPassiveItem() {

	int choice = RANDOM.nextInt(2);

	switch (choice) {
	    case 0:
		return new DamageBooster();
	    default:
		return new RadiusBooster();

	}
    }

    /**
     * Returnerar ett användarvänligt namn för det givna passiva föremålet.
     *
     * @param item Ett {@link PassiveItem}-objekt
     * @return Namnet på föremålet, eller "Unknown Passive" om det inte är känt
     */
}
