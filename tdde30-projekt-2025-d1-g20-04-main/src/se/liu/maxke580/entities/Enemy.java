package se.liu.maxke580.entities;

import se.liu.maxke580.graphics.Camera;

import java.awt.*;

/**
 * {@code Enemy} representerar en fiende i spelet som förföljer spelaren
 * och kan ta skada tills den dör. Varje fiende har ett visst antal liv (HP)
 * och en rörelsehastighet, samt renderas med sin position i världen i förhållande till kameran.
 */
public class Enemy extends Entity {

    /** Referens till spelaren som fienden förföljer. */
    private Player target;

    /** Om fienden fortfarande lever. */
    private boolean alive = true;

    /** Fiendens bredd i pixlar. */
    private static final int WIDTH = 34;

    /** Fiendens höjd i pixlar. */
    private static final int HEIGHT = 34;

    /** Fiendens färg. */
    private Color color;

    /**
     * Skapar en ny fiende.
     *
     * @param x     Startposition X
     * @param y     Startposition Y
     * @param target Spelaren som fienden ska jaga
     * @param hp    Fiendens hälsa
     * @param color Färg för fienden (användbar för framtida utvidgning)
     */
    public Enemy(float x, float y, Player target, int healthPoint, Color color) {
	super(x, y, healthPoint);
	this.target = target;
	this.color = color;
    }

    /**
     * Minskar fiendens hälsa med angiven mängd. Markerar fienden som död om hälsan når noll.
     *
     * @param amount Skada som tas
     */
    public void takeDamage(int amount) {
	health -= amount;
	if (health <= 0) {
	    alive = false;
	}
    }

    /**
     * Returnerar om fienden fortfarande lever.
     *
     * @return {@code true} om fienden lever, annars {@code false}
     */
    public boolean isAlive() {
	return alive;
    }

    /**
     * Returnerar fiendens bredd.
     *
     * @return Bredden i pixlar
     */
    public int getWidth() {
	return WIDTH;
    }

    /**
     * Returnerar fiendens höjd.
     *
     * @return Höjden i pixlar
     */
    public int getHeight() {
	return HEIGHT;
    }

    /**
     * Uppdaterar fiendens position genom att röra den mot spelaren.
     * Beräknar riktning mot spelaren och applicerar hastighet.
     */
    public void update() {
	float dx = target.x - this.x;
	float dy = target.y - this.y;
	float length = (float) Math.sqrt(dx * dx + dy * dy);

	if (length != 0) {
	    /** Fiendens rörelsehastighet i pixlar per uppdatering. */
	    float speed = 1.5f;
	    this.dx = (dx / length) * speed;
	    this.dy = (dy / length) * speed;
	} else {
	    this.dx = this.dy = 0;
	}

	move();
    }

    /**
     * Renderar fienden på skärmen med röd rektangel och HP-text ovanför.
     *
     * @param g       Graphics-objektet att rita med
     * @param camera  Kameran för att justera renderingsposition i världen
     */
    public void render(Graphics g, Camera camera) {
	int drawX = (int)(x - camera.getPosition().x);
	int drawY = (int)(y - camera.getPosition().y);

	g.setColor(color); // ANVÄND DIREKT
	g.fillRect(drawX, drawY, WIDTH, HEIGHT);

	g.setColor(Color.WHITE);
	g.drawString("HP: " + health, drawX, drawY - 5);
    }

}
