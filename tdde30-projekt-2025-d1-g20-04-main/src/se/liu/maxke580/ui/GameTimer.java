package se.liu.maxke580.ui;

/**
 * En timer-klass för att mäta tid i spelet med stöd för paus och återupptagning.
 * Kan startas, pausas, återupptas och återställas.
 */
public class GameTimer {
    private long startTime;
    private long pausedTime;
    private boolean running;
    private boolean paused;

    /**
     * Skapar en ny instans av GameTimer. Timern är initialt inte igång.
     */
    public GameTimer() {
	this.running = false;
	this.paused = false;
	this.startTime = 0;
	this.pausedTime = 0;
    }

    /**
     * Startar timern om den inte redan körs.
     * Sätter starttid till aktuell tid.
     */
    public void start() {
	if (!running) {
	    this.startTime = System.currentTimeMillis();
	    this.running = true;
	    this.paused = false;
	}
    }

    /**
     * Pausar timern om den är igång och inte redan pausad.
     * Sparar tidpunkten för paus.
     */
    public void pause() {
	if (running && !paused) {
	    this.pausedTime = System.currentTimeMillis();
	    this.paused = true;
	}
    }

    /**
     * Återupptar timern om den är pausad.
     * Justerar starttiden så att pausens längd inte räknas med.
     */
    public void resume() {
	if (running && paused) {
	    long pauseDuration = System.currentTimeMillis() - pausedTime;
	    this.startTime += pauseDuration;
	    this.paused = false;
	}
    }

    /**
     * Återställer timern och startar om den från nuvarande tidpunkt.
     */
    public void reset() {
	this.startTime = System.currentTimeMillis();
	this.paused = false;
	this.running = true;
    }

    /**
     * Returnerar antalet millisekunder som gått sedan timern startades,
     * exklusive tiden när timern var pausad.
     *
     * @return Elapsed time i millisekunder, 0 om timern inte körs
     */
    public long getElapsedMillis() {
	if (!running) return 0;
	if (paused) {
	    return pausedTime - startTime;
	}
	return System.currentTimeMillis() - startTime;
    }

    /**
     * Returnerar den förflutna tiden i formatet "mm:ss".
     *
     * @return Formaterad tid som sträng, t.ex. "02:15"
     */
    public String getFormattedTime() {
	long millis = getElapsedMillis();
	long seconds = (millis / 1000) % 60;
	long minutes = (millis / 1000) / 60;
	return String.format("%02d:%02d", minutes, seconds);
    }
}
