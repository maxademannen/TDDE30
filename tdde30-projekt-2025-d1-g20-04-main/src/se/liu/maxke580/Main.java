package se.liu.maxke580;

import se.liu.maxke580.logging.ErrorLog;
import se.liu.maxke580.ui.GamePanel;
import se.liu.maxke580.graphics.TileLoadingException;

import javax.swing.*;
import java.util.logging.*;

/**
 * Startpunkt för spelet "Vampiric Survival!".
 * <p>
 * Skapar och visar fönstret med {@link GamePanel}. Om något fel uppstår under
 * laddningen av spelets resurser visas ett felmeddelande, felet loggas, och
 * programmet avslutas.
 * </p>
 *
 * @param args Kommandoradsargument (används ej)
 */
public class Main {
    private static final Logger LOGGER = ErrorLog.getLogger("ErrorLog");

    private static final int FRAME_WIDTH = 1440;
    private static final int FRAME_HEIGHT = 1080;
    private static final int EXIT_CODE_ERROR = 1;

    private static final String GAME_TITLE = "Vampiric Survival!";
    private static final String ERROR_DIALOG_TITLE = "Fel vid uppstart";
    private static final String ERROR_DIALOG_MESSAGE_PREFIX = "Kunde inte ladda bakgrundsgrafik:\n";

    public static void main(String[] args) {
	SwingUtilities.invokeLater(() -> {
	    try {
		JFrame frame = new JFrame(GAME_TITLE);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		GamePanel panel = new GamePanel();
		frame.setContentPane(panel);

		frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
		frame.setLocationRelativeTo(null); // Centrerar fönstret
		frame.setVisible(true);

		panel.startGame(); // Startar spelloopen

	    }
	    /** Här har jag en catch som stänger ned programmet. Denna uppfylls om, och endast om, en bugg med grafikresurser infaller
	     * i vilket fall programmet inte går att fixa i samma instans. Jag bedömde därför att en nedstängning/crasch för för det bästa.
	     * */
	    catch (TileLoadingException e) {
		LOGGER.log(Level.SEVERE, "Misslyckades med att ladda grafikresurser.", e);

		JOptionPane.showMessageDialog(
			null,
			ERROR_DIALOG_MESSAGE_PREFIX + e.getMessage(),
			ERROR_DIALOG_TITLE,
			JOptionPane.ERROR_MESSAGE
		);
		System.exit(EXIT_CODE_ERROR);
	    }
	});
    }
}
