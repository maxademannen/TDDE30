package se.liu.maxke580;

/**
 * Innehåller globala konstanter för spelet, inklusive mått, positioner,
 * skador, XP-värden, och UI-inställningar.
 */
public final class GameConstants {
    private GameConstants() {
        // Förhindra instansiering
    }

    /** Bredd på spelfönstret i pixlar. */
    public static final int WIDTH = 800;

    /** Höjd på spelfönstret i pixlar. */
    public static final int HEIGHT = 600;

    /** Teckenstorlek för timertext. */
    public static final int TIMER_FONT_SIZE = 16;

    /** Vertikal Y-position för timertext. */
    public static final int TIMER_TEXT_Y = 20;

    /** Teckenstorlek för "Game Over"-text. */
    public static final int GAME_OVER_FONT_SIZE = 48;

    /** Själva texten som visas vid "Game Over". */
    public static final String GAME_OVER_TEXT = "GAME OVER";

    /** Y-förskjutning för "Game Over"-text. */
    public static final int GAME_OVER_TEXT_Y_OFFSET = 0;

    /** Bredd på knappen för att starta om spelet. */
    public static final int RESTART_BUTTON_WIDTH = 150;

    /** Höjd på knappen för att starta om spelet. */
    public static final int RESTART_BUTTON_HEIGHT = 40;

    /** Y-förskjutning för restart-knappen. */
    public static final int RESTART_BUTTON_Y_OFFSET = 30;

    /** Spelarens startposition i X-led. */
    public static final float PLAYER_START_X = WIDTH / 2.0f;

    /** Spelarens startposition i Y-led. */
    public static final float PLAYER_START_Y = HEIGHT / 2.0f;

    /** Skada som spelaren tar vid kollision med fiende. */
    public static final int DAMAGE_FROM_ENEMY_COLLISION = 1;

    /** Hur mycket XP spelaren får från en XP-ORB. */
    public static final int XP_ORB_VALUE = 10;
}
