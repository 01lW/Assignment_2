/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Represents an Orb in the Bouncing Orb Game.
 * Each Orb is a moving sprite with a position (x, y), a size, and horizontal/vertical speeds.
 * The Orb moves within a rectangular grid and bounces off the walls, losing speed after each bounce.
 * This entity is persisted in the database and supports both JSF and RESTful CRUD operations.
 */
package cst8218.nguy1078.orbgame.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Random;

@Entity
public class Orb implements Serializable {

    // ==========================
    // ====== CONSTANTS =========
    // ==========================
    public static final int X_MAX = 500;          // Width of the game area in pixels
    public static final int Y_MAX = 500;          // Height of the game area in pixels
    public static final int MAX_SPEED = 10;       // Maximum magnitude of speed in pixels per frame
    public static final int SIZE_MAX = 100;       // Maximum orb size
    public static final int INITIAL_SIZE = 25;    // Default orb size in pixels
    public static final int DECAY_RATE = 1;       // Speed reduction on each bounce

    private static final Random rand = new Random();

    // ==========================
    // ====== FIELDS ============
    // ==========================

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotNull
    @Min(0)
    @Max(X_MAX)
    private Integer x;

    @NotNull
    @Min(0)
    @Max(Y_MAX)
    private Integer y;

    @NotNull
    @Min(-MAX_SPEED)
    @Max(MAX_SPEED)
    private Integer xSpeed;

    @NotNull
    @Min(-MAX_SPEED)
    @Max(MAX_SPEED)
    private Integer ySpeed;

    @NotNull
    @Min(1)
    @Max(SIZE_MAX)
    private Integer size;

    // ==========================
    // ====== CONSTRUCTORS ======
    // ==========================

    /** Default constructor that creates an Orb at a random location with random speeds. */
    public Orb() {
        this.size = INITIAL_SIZE;
        this.x = rand.nextInt(X_MAX - size);
        this.y = rand.nextInt(Y_MAX - size);
        this.xSpeed = rand.nextInt(2 * MAX_SPEED + 1) - MAX_SPEED;  // random -MAX_SPEED..MAX_SPEED
        this.ySpeed = rand.nextInt(2 * MAX_SPEED + 1) - MAX_SPEED;
    }

    // ==========================
    // ====== GETTERS/SETTERS ===
    // ==========================
    public Long getId() {
        return id;
    }

    public Integer getX() {
        return x;
    }
    
    public void setId(Long id) {
        this.id = id;
    }

    public void setX(Integer x) {
        this.x = x;
    }

    public Integer getY() {
        return y;
    }

    public void setY(Integer y) {
        this.y = y;
    }

    public Integer getxSpeed() {
        return xSpeed;
    }

    public void setxSpeed(Integer xSpeed) {
        this.xSpeed = xSpeed;
    }

    public Integer getySpeed() {
        return ySpeed;
    }

    public void setySpeed(Integer ySpeed) {
        this.ySpeed = ySpeed;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    // ==========================
    // ====== METHODS ===========
    // ==========================

    /**
     * Simulates the passage of one unit of time.
     * Moves the orb according to its speeds and handles wall bounces with speed decay.
     */
    public void timeStep() {
        // Move the orb based on current speed
        x += xSpeed;
        y += ySpeed;

        // ----- Bounce off LEFT wall -----
        if (x <= 0 && xSpeed < 0) {
            x = 0;
            xSpeed = -xSpeed; // reverse direction
            applyDecay('x');
        }

        // ----- Bounce off TOP wall -----
        if (y <= 0 && ySpeed < 0) {
            y = 0;
            ySpeed = -ySpeed;
            applyDecay('y');
        }

        // ----- Bounce off RIGHT wall -----
        if (x >= X_MAX - size && xSpeed > 0) {
            x = X_MAX - size;
            xSpeed = -xSpeed;
            applyDecay('x');
        }

        // ----- Bounce off BOTTOM wall -----
        if (y >= Y_MAX - size && ySpeed > 0) {
            y = Y_MAX - size;
            ySpeed = -ySpeed;
            applyDecay('y');
        }
    }

    /**
     * Reduces the speed of the orb in the specified axis after a bounce.
     * @param axis 'x' or 'y' indicating which component of velocity to decay.
     */
    private void applyDecay(char axis) {
        if (axis == 'x') {
            if (Math.abs(xSpeed) > DECAY_RATE)
                xSpeed += (xSpeed > 0 ? -DECAY_RATE : DECAY_RATE);
            else
                xSpeed = 0;
        } else if (axis == 'y') {
            if (Math.abs(ySpeed) > DECAY_RATE)
                ySpeed += (ySpeed > 0 ? -DECAY_RATE : DECAY_RATE);
            else
                ySpeed = 0;
        }
    }

    @Override
    public String toString() {
        return "Orb{" +
                "id=" + id +
                ", x=" + x +
                ", y=" + y +
                ", xSpeed=" + xSpeed +
                ", ySpeed=" + ySpeed +
                ", size=" + size +
                '}';
    }
}

