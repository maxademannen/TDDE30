package se.liu.maxke580.weapons;

/**
 * Enum som representerar olika typer av vapen som kan användas av spelaren.
 * Varje vapentyp motsvarar ett unikt vapenbeteende och kan användas för att identifiera,
 * skapa och uppgradera vapen i spelet.
 *
 * <p>Denna enum används tillsammans med {@link Weapon} och {@link WeaponFactory}
 * för att hantera vapenspecifik logik.</p>
 */
public enum WeaponType {
    MAGIC_WAND,
    DEATH_FIELD,
    PROXIMITY_MINE,
}
