package se.liu.maxke580.ui;

import se.liu.maxke580.GameEngine;
import se.liu.maxke580.graphics.TileLoadingException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

/**
 * GamePanel är huvudkomponenten för rendering och input-hantering i spelet.
 * Den innehåller skärmbuffert, skalning, input och en referens till {@link GameEngine}.
 * Panelen ansvarar även för att köra spelets huvudloop i en separat tråd.
 */
public class GamePanel extends JPanel implements Runnable {
    /** Intern logisk bredd för spelet (används för att rita grafiken). */
    public static final int GAME_WIDTH = 800;

    /** Intern logisk höjd för spelet. */
    public static final int GAME_HEIGHT = 600;

    private final BufferedImage gameImage;
    private final Graphics2D gameGraphics;
    private final GameEngine engine;

    /**
     * Hjälpklass för att hantera skalning och koordinatomvandling mellan panelens storlek
     * och spelets interna koordinatsystem.
     */
    private static class ScreenTransform {
	/** Skalningsfaktorn mellan spelytan och fönstrets storlek. */
	private final double scale;

	/** Horisontell offset (marginal till vänster). */
	private final int xOffset;

	/** Vertikal offset (marginal till toppen). */
	private final int yOffset;

	/**
	 * Skapar en ny transform baserat på panelens aktuella bredd och höjd.
	 *
	 * @param panelWidth den faktiska bredden på panelen
	 * @param panelHeight den faktiska höjden på panelen
	 */
	private ScreenTransform(int panelWidth, int panelHeight) {
	    double scaleX = panelWidth / (double) GAME_WIDTH;
	    double scaleY = panelHeight / (double) GAME_HEIGHT;
	    this.scale = Math.min(scaleX, scaleY);

	    int drawWidth = (int) (GAME_WIDTH * scale);
	    int drawHeight = (int) (GAME_HEIGHT * scale);

	    this.xOffset = (panelWidth - drawWidth) / 2;
	    this.yOffset = (panelHeight - drawHeight) / 2;
	}

	/** Konverterar musens X-position till spelkoordinat. */
	public int toGameX(int screenX) {
	    return (int) ((screenX - xOffset) / scale);
	}

	/** Konverterar musens Y-position till spelkoordinat. */
	public int toGameY(int screenY) {
	    return (int) ((screenY - yOffset) / scale);
	}

	/** Returnerar bredden på den ritade ytan efter skalning. */
	public int getDrawWidth() {
	    return (int) (GAME_WIDTH * scale);
	}

	/** Returnerar höjden på den ritade ytan efter skalning. */
	public int getDrawHeight() {
	    return (int) (GAME_HEIGHT * scale);
	}
    }


    /**
     * Skapar en ny GamePanel och initierar spelmotorn, grafiken och input-hanteringen.
     *
     * @throws TileLoadingException om bakgrundsgrafiken inte kunde laddas.
     */
    public GamePanel() throws TileLoadingException {
	setPreferredSize(new Dimension(GAME_WIDTH, GAME_HEIGHT));
	setLayout(null);
	setFocusable(true);
	requestFocus();

	gameImage = new BufferedImage(GAME_WIDTH, GAME_HEIGHT, BufferedImage.TYPE_INT_ARGB);
	gameGraphics = gameImage.createGraphics();

	engine = new GameEngine(this);
	setupInput();
    }

    /**
     * Startar spelloopen i en ny tråd.
     */
    public void startGame() {
	new Thread(this).start();
    }

    /**
     * Sätter upp tangent- och muslyssnare för spelkontroller och menyer.
     */
    private void setupInput() {
	addKeyListener(new KeyAdapter() {
	    @Override
	    public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
		    int choice = JOptionPane.showConfirmDialog(
			    null,
			    "Vill du avsluta spelet?",
			    "Avsluta",
			    JOptionPane.YES_NO_OPTION
		    );
		    if (choice == JOptionPane.YES_OPTION) {
			System.exit(0);
		    }
		}
		engine.getPlayer().keyPressed(e.getKeyCode());
	    }

	    @Override
	    public void keyReleased(KeyEvent e) {
		engine.getPlayer().keyReleased(e.getKeyCode());
	    }
	});

	addMouseListener(new MouseAdapter() {
	    @Override
	    public void mousePressed(MouseEvent e) {
		if (engine.isLevelUpMenuOpen()) {
		    ScreenTransform transform = new ScreenTransform(getWidth(), getHeight());
		    int gameX = transform.toGameX(e.getX());
		    int gameY = transform.toGameY(e.getY());
		    engine.getLevelUpMenu().handleMouseClick(gameX, gameY);
		}
	    }
	});
    }

    /**
     * Sköter rendering av den interna spelbilden till panelen,
     * inklusive korrekt skalning för att fylla fönstret proportionerligt.
     *
     * @param g Grafikobjektet som tillhandahålls av Swing
     */
    @Override
    protected void paintComponent(Graphics g) {
	super.paintComponent(g);
	Graphics2D g2d = (Graphics2D) g.create();

	ScreenTransform transform = new ScreenTransform(getWidth(), getHeight());

	g2d.drawImage(
		gameImage,
		transform.xOffset,
		transform.yOffset,
		transform.getDrawWidth(),
		transform.getDrawHeight(),
		null
	);
	g2d.dispose();
    }

    /**
     * Spelets huvudloop. Uppdaterar speltillståndet, renderar grafik
     * och pausar kort för att uppnå stabil bilduppdatering (ca 60 FPS).
     */
    @Override
    public void run() {
	while (true) {
	    engine.update();

	    gameGraphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	    gameGraphics.setColor(Color.BLACK);
	    gameGraphics.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);

	    engine.render(gameGraphics);

	    repaint();

	    try {
		Thread.sleep(16); // ungefär 60 FPS
	    } catch (InterruptedException e) {
		e.printStackTrace();
	    }
	}
    }

}
