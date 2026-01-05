package se.liu.maxke580.ui;

import se.liu.maxke580.entities.Player;
import se.liu.maxke580.items.PassiveItem;
import se.liu.maxke580.items.PassiveItemFactory;
import se.liu.maxke580.items.PassiveType;
import se.liu.maxke580.weapons.Weapon;
import se.liu.maxke580.weapons.WeaponFactory;
import se.liu.maxke580.weapons.WeaponType;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Hanterar ett nivåuppgraderingsmenyn där spelaren kan välja mellan tre olika uppgraderingsalternativ.
 * Alternativen kan vara nya vapen, uppgradering av befintliga vapen eller passiva föremål.
 * När spelaren gör ett val så tillämpas uppgraderingen och menyn stängs.
 */
public class LevelUpMenu {
    private Player player;
    private XPBar xpBar;
    private Runnable onClose = null;

    private List<MenuOption> options = new ArrayList<>();
    private boolean open = false;

    // === Skärm- och layoutkonstanter ===
    private static final int SCREEN_WIDTH = 800;
    private static final int SCREEN_HEIGHT = 600;

    private static final int OPTION_COUNT = 3;
    private static final int OPTION_WIDTH = 200;
    private static final int OPTION_HEIGHT = 100;
    private static final int OPTION_SPACING = 20;
    private static final int START_X = (SCREEN_WIDTH - (OPTION_COUNT * OPTION_WIDTH + (OPTION_COUNT - 1) * OPTION_SPACING)) / 2;
    private static final int START_Y = 200;

    // === Textkonstanter ===
    private static final int TEXT_PADDING = 10;
    private static final int SINGLE_LINE_Y_OFFSET = 0;
    private static final int MULTILINE_Y_OFFSET = 10;

    private static final String FONT_NAME = "Arial";
    private static final int FONT_SIZE = 16;

    // === Slumpgenerator ===
    private static final Random RANDOM = new Random();

    /**
     * Skapar ett nytt {@code LevelUpMenu}-objekt.
     *
     * @param player spelaren som gör valet.
     * @param xpBar erfarenhetsmätaren som ska uppdateras efter val.
     */
    public LevelUpMenu(Player player, XPBar xpBar) {
	this.player = player;
	this.xpBar = xpBar;
    }

    /**
     * Öppnar menyfönstret och genererar nya val. När spelaren gör ett val
     * kommer {@code onClose}-callbacken att köras.
     *
     * @param onClose kod som ska köras när menyn stängs.
     */
    public void open(Runnable onClose) {
	this.onClose = onClose;
	open = true;
	generateOptions();
    }

    /**
     * Genererar uppgraderingsalternativ – slumpmässigt valda vapen eller passiva föremål.
     * Undviker att presentera samma typ mer än en gång.
     */
    private void generateOptions() {
	options.clear();
	List<String> usedTypes = new ArrayList<>();

	while (options.size() < OPTION_COUNT) {
	    boolean isWeapon = RANDOM.nextBoolean();

	    if (isWeapon) {
		Weapon randomWeapon = WeaponFactory.createRandomWeapon();
		String weaponType = String.valueOf(randomWeapon.getType());

		if (usedTypes.contains(weaponType)) continue;
		usedTypes.add(weaponType);

		Weapon existing = player.getLoadOut().findWeaponByType(WeaponType.valueOf(weaponType));

		if (existing != null) {
		    options.add(new MenuOption(
			    weaponType + " Lv " + existing.getLevel() + " → " + (existing.getLevel() + 1),
			    existing::upgrade));
		} else {
		    options.add(new MenuOption("New Weapon: " + weaponType, () -> {
			player.getLoadOut().addWeapon(randomWeapon);
		    }));
		}
	    } else {
		PassiveItem passive = PassiveItemFactory.createRandomPassiveItem();
		String passiveType = String.valueOf(passive.getType());

		if (usedTypes.contains(passiveType)) continue;
		usedTypes.add(passiveType);

		PassiveItem existing = player.getLoadOut().findPassiveByType(PassiveType.valueOf(passiveType));

		if (existing != null) {
		    options.add(new MenuOption(
			    passiveType + " Lv " + existing.getLevel() + " → " + (existing.getLevel() + 1),
			    existing::upgrade));
		} else {
		    options.add(new MenuOption("New Passive: " + passiveType, () -> {
			player.getLoadOut().addPassive(passive);
		    }));
		}
	    }
	}
    }

    /**
     * Hanterar musinmatning för att välja ett alternativ i menyn.
     *
     * @param mouseX x-koordinaten för musklicket
     * @param mouseY y-koordinaten för musklicket
     */
    public void handleMouseClick(int mouseX, int mouseY) {
	if (!open) return;

	for (int i = 0; i < options.size(); i++) {
	    int x = START_X + i * (OPTION_WIDTH + OPTION_SPACING);
	    int y = START_Y;

	    if (mouseX >= x && mouseX <= x + OPTION_WIDTH &&
		mouseY >= y && mouseY <= y + OPTION_HEIGHT) {
		options.get(i).select();
		xpBar.levelUp();
		open = false;
		if (onClose != null) onClose.run();
		break;
	    }
	}
    }

    /**
     * Renderar menyfönstret och tillhörande alternativ.
     *
     * @param g grafikobjektet som används för att rita
     */
    public void render(Graphics g) {
	if (!open) return;

	g.setColor(new Color(0, 0, 0, 200));
	g.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

	g.setFont(new Font(FONT_NAME, Font.BOLD, FONT_SIZE));

	for (int i = 0; i < options.size(); i++) {
	    int x = START_X + i * (OPTION_WIDTH + OPTION_SPACING);
	    int y = START_Y;

	    g.setColor(Color.WHITE);
	    g.fillRect(x, y, OPTION_WIDTH, OPTION_HEIGHT);

	    g.setColor(Color.BLACK);
	    drawCenteredString(g, options.get(i).getText(), new Rectangle(x, y, OPTION_WIDTH, OPTION_HEIGHT));
	}
    }

    /**
     * Ritar text centrerad i en rektangel. Dela upp texten i två rader om den är för lång.
     *
     * @param g    grafikobjekt
     * @param text texten som ska ritas
     * @param rect rektangel där texten ska centreras
     */
    private void drawCenteredString(Graphics g, String text, Rectangle rect) {
	FontMetrics metrics = g.getFontMetrics(g.getFont());

	if (metrics.stringWidth(text) <= rect.width - TEXT_PADDING) {
	    int x = rect.x + (rect.width - metrics.stringWidth(text)) / 2;
	    int y = rect.y + ((rect.height - metrics.getHeight()) / 2) + metrics.getAscent() + SINGLE_LINE_Y_OFFSET;
	    g.drawString(text, x, y);
	} else {
	    List<String> parts = splitText(text);
	    int y = rect.y + rect.height / 2 - MULTILINE_Y_OFFSET;

	    for (String part : parts) {
		int x = rect.x + (rect.width - metrics.stringWidth(part)) / 2;
		g.drawString(part, x, y);
		y += metrics.getHeight();
	    }
	}
    }

    /**
     * Dela upp en sträng i två delar för visning på två rader. Delningen sker närmast mitten, helst vid ett mellanslag.
     *
     * @param text textsträngen som ska delas
     * @return en lista med två delar
     */
    private List<String> splitText(String text) {
	int mid = text.length() / 2;
	int spaceIdx = text.indexOf(' ', mid);
	if (spaceIdx == -1) spaceIdx = mid;

	String first = text.substring(0, spaceIdx).trim();
	String second = text.substring(spaceIdx).trim();
	List<String> parts = new ArrayList<>();
	parts.add(first);
	parts.add(second);
	return parts;
    }

    /**
     * Representerar ett menyval i nivåuppgraderingsmenyn.
     */
    private static class MenuOption {
	private String text;
	private Runnable action;

	/**
	 * Skapar ett nytt menyval med tillhörande åtgärd.
	 *
	 * @param text   texten som ska visas
	 * @param action vad som ska hända när spelaren väljer detta val
	 */
	private MenuOption(String text, Runnable action) {
	    this.text = text;
	    this.action = action;
	}

	/**
	 * Returnerar texten som visas i menyn.
	 *
	 * @return visningstexten
	 */
	public String getText() {
	    return text;
	}

	/**
	 * Utför den definierade åtgärden för detta menyval.
	 */
	public void select() {
	    action.run();
	}
    }
}
