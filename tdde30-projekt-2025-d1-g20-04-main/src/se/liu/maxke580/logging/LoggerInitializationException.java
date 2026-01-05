package se.liu.maxke580.logging;

/**
 * Ett undantag som kastas när {@link java.util.logging.Logger} inte kunde initieras korrekt.
 * <p>
 * Detta kan t.ex. ske om {@link java.util.logging.FileHandler} inte kan skapa eller öppna loggfilen.
 * Undantaget är unchecked (ärver från {@link RuntimeException}) och används främst vid allvarliga
 * fel i systeminitialisering där återhämtning inte är möjlig eller önskvärd.
 * </p>
 *
 * @see java.util.logging.Logger
 * @see java.util.logging.FileHandler
 */
public class LoggerInitializationException extends RuntimeException {
    /**
     * Skapar ett nytt {@code LoggerInitializationException} med ett felmeddelande och orsakande undantag.
     *
     * @param message Beskrivning av felet
     * @param cause   Det ursprungliga undantaget som orsakade detta fel
     */
    public LoggerInitializationException(String message, Throwable cause) {
	super(message, cause);
    }
}
