package se.liu.maxke580.items;

import se.liu.maxke580.entities.Player;

/**
 * Ett gränssnitt för passiva föremål som ger spelaren kontinuerliga effekter utan att behöva aktiveras.
 * Exempel på effekter inkluderar ökad skada, snabbare rörelse eller högre XP-intag.
 */
public interface PassiveItem
{

    /**
     * Uppdaterar spelarens tillstånd baserat på effekten från detta passiva föremål. Denna metod körs varje uppdateringscykel (tick).
     *
     * @param player Spelaren som påverkas av föremålet
     */
    void update(Player player);

    /**
     * Uppgraderar föremålet, vilket förstärker dess effekt. Hur detta görs definieras av den specifika implementeringen.
     */
    void upgrade();

    /**
     * Returnerar föremålets namn, till exempel för att visas i en meny.
     *
     * @return Namnet på föremålet
     */
    String getName();

    PassiveType getType();

    /**
     * Returnerar föremålets nuvarande nivå. Används ofta för att skala effekten eller visa progression.
     *
     * @return Aktuell nivå som ett heltal
     */
    int getLevel();
}