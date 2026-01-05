package se.liu.maxke580.items;

/**
 * Enum som representerar olika typer av föremål som kan användas av spelaren.
 * Varje typ motsvarar en unikt passiv "boost" och kan användas för att identifiera,
 * skapa och uppgradera vapen globalt (boosten påverkar alla spelarens vapen) i spelet.
 *
 * <p>Denna enum används tillsammans med {@link PassiveItem} och {@link PassiveItemFactory}
 * för att hantera logiken för specifika föremål.</p>
 */
public enum PassiveType {
    RADIUS_BOOSTER,
    DAMAGE_BOOSTER
}
