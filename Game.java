package com.gamingroom;

/**
 * Immutable data object representing one game.
 */
public class Game {

    private final long id;
    private final String name;

    /**
     * Hide the no-argument constructor so every game has an id and name.
     */
    private Game() {
        this(0, "");
    }

    /**
     * Creates a game with its unique identifier and name.
     *
     * @param id unique game identifier
     * @param name game name
     */
    public Game(long id, String name) {
        this.id = id;
        this.name = name;
    }

    /** @return the unique game identifier */
    public long getId() {
        return id;
    }

    /** @return the game name */
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Game [id=" + id + ", name=" + name + "]";
    }
}
