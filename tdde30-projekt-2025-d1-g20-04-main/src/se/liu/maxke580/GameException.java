package se.liu.maxke580;

import se.liu.maxke580.graphics.TileLoadingException;

/**
 * Abstrakt basklass för alla spelrelaterade undantag (exceptions).
 * <p>
 * Denna klass används som en gemensam utgångspunkt för att definiera och hantera specifika typer av fel
 * som kan uppstå under spelets gång. Genom att utgå från {@code GameException} kan man särskilja mellan
 * spelrelaterade fel och mer generella systemfel, vilket underlättar vid felsökning, loggning och
 * felfångst i olika delar av koden.
 * <p>
 * Exempel på specialiserade undantag som kan ärva från denna klass inkluderar {@code TileLoadingException},
 * {@code AudioPlaybackException}, eller liknande.
 *
 * <p>Eftersom klassen är abstrakt kan den inte instansieras direkt utan måste utökas av andra klasser
 * som representerar specifika typer av spelrelaterade fel.
 *
 * @see TileLoadingException
 */
public abstract class GameException extends Exception {
    /**
     * Skapar ett nytt {@code GameException} med ett specifikt felmeddelande och en orsak (annat undantag).
     *
     * @param message En beskrivning av felet.
     * @param cause   Undantaget som orsakade detta fel (kan vara {@code null}).
     */
    protected GameException(String message, Throwable cause) {
	super(message, cause);
    }
}
