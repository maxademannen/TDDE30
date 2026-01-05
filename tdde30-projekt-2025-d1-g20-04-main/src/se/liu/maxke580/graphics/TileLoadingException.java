package se.liu.maxke580.graphics;

import se.liu.maxke580.GameException;

/**
 * Undantag som indikerar att ett fel uppstod vid inläsning av tile-bilder till spelets grafiksystem.
 * <p>
 * Denna exception kastas exempelvis om bildresurser saknas, är korrupta eller inte kan laddas korrekt
 * via {@link javax.imageio.ImageIO}. Det är en specialisering av {@link GameException} och används för att
 * särskilja resursrelaterade fel från andra typer av spel- eller systemfel.
 * <p>
 * Fel av denna typ bör loggas och hanteras på ett sätt som ger feedback till användaren eller utvecklaren,
 * exempelvis genom en felruta eller loggfil, eftersom korrekt inläsning av grafik är kritiskt för spelets funktion.
 *
 * <p>Exempel på användning:
 * <pre>{@code
 * try {
 *     tileSpawner = new TileSpawner();
 * } catch (TileLoadingException e) {
 *     LOGGER.log(Level.SEVERE, "Kunde inte ladda tiles", e);
 *     showErrorAndExit("Grafikfel: kunde inte ladda bakgrundstiles.");
 * }
 * }</pre>
 *
 * @see GameException
 */
public class TileLoadingException extends GameException {
    /**
     * Skapar en ny {@code TileLoadingException} med ett specifikt felmeddelande och en orsak.
     *
     * @param message En beskrivning av felet.
     * @param cause   Undantaget som orsakade detta fel (kan vara {@code null}).
     */
    public TileLoadingException(String message, Throwable cause) {
	super(message, cause);
    }
}
