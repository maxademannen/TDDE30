package se.liu.maxke580.logging;

import java.io.File;
import java.io.IOException;
import java.util.logging.*;

/**
 * Hjälpklass för att skapa och hantera logger-objekt som skriver till en loggfil.
 * Loggarna använder en enkel formattering och loggar till {@code logs/logging.log}.
 */
public class ErrorLog
{
    private static final String LOG_DIR = "logs";
    private static final String LOG_FILE = "logging.log";

    /**
     * Skapar (eller återanvänder) en {@link Logger} med angivet namn.
     * Loggningen konfigureras så att den skriver till en fil med enkel formattering,
     * utan att duplicera utdata i konsolen.
     *
     * @param name Namnet på loggern, ofta klassens namn (t.ex. {@code MyClass.class.getName()})
     * @return Ett konfigurerat {@link Logger}-objekt
     * @throws LoggerInitializationException om loggning inte kan initieras
     */
    public static Logger getLogger(String name) {
	Logger logger = Logger.getLogger(name);
	logger.setUseParentHandlers(false);

	try {
	    ensureLogDirectoryExists();
	    FileHandler fh = new FileHandler(LOG_DIR + File.separator + LOG_FILE, true);
	    fh.setFormatter(new SimpleFormatter());
	    logger.addHandler(fh);
	} catch (IOException e) {
	    Logger fallbackLogger = Logger.getLogger("FallbackLogger");
	    fallbackLogger.setUseParentHandlers(true);
	    fallbackLogger.log(Level.SEVERE, "Kunde inte skapa FileHandler för loggning", e);
	    throw new LoggerInitializationException("Logger kunde inte initieras", e);
	}

	return logger;
    }

    /**
     * Skapar loggmappen om den inte redan finns.
     *
     * @throws IOException om mappen inte kunde skapas
     */
    private static void ensureLogDirectoryExists() throws IOException {
	File logDir = new File(LOG_DIR);
	if (!logDir.exists() && !logDir.mkdirs()) {
	    throw new IOException("Kunde inte skapa loggmapp: " + LOG_DIR);
	}
    }
}
