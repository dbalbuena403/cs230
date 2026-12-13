package com.gamingroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Central service that manages all active games.
 *
 * Singleton pattern:
 * A single private static instance is created and the constructor is private,
 * so other classes cannot create additional GameService objects. The public
 * getInstance() method provides the one shared service to the application.
 * This keeps the active-game registry and its identifiers consistent.
 */
public class GameService {

    /** The one and only GameService instance. */
    private static final GameService INSTANCE = new GameService();

    /** Active games managed by this service. */
    private final List<Game> games = new ArrayList<>();

    /** Identifier assigned to the next newly created game. */
    private static long nextGameId = 1;

    /**
     * Private constructor prevents callers from creating another service.
     */
    private GameService() {
        // Intentionally private: use getInstance().
    }

    /**
     * Returns the one shared GameService instance.
     *
     * @return the singleton GameService
     */
    public static GameService getInstance() {
        return INSTANCE;
    }

    /**
     * Creates a game unless a game with the same name already exists.
     *
     * Iterator pattern:
     * The Iterator traverses the active-game collection without exposing its
     * internal structure. Each existing game's name is checked before a new
     * game is added, preventing duplicate names.
     *
     * @param name unique name requested for the game
     * @return the existing game with that name, or the newly created game
     */
    public synchronized Game addGame(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Game name cannot be null or empty.");
        }

        Iterator<Game> iterator = games.iterator();
        while (iterator.hasNext()) {
            Game existingGame = iterator.next();
            if (existingGame.getName().equalsIgnoreCase(name.trim())) {
                return existingGame;
            }
        }

        Game newGame = new Game(nextGameId++, name.trim());
        games.add(newGame);
        return newGame;
    }

    /**
     * Returns the game at the specified list position.
     *
     * @param index zero-based position of the game
     * @return requested game
     */
    Game getGame(int index) {
        return games.get(index);
    }

    /**
     * Finds a game by its unique identifier.
     *
     * @param id unique game identifier
     * @return matching game, or null when no game has that identifier
     */
    public Game getGame(long id) {
        Iterator<Game> iterator = games.iterator();
        while (iterator.hasNext()) {
            Game currentGame = iterator.next();
            if (currentGame.getId() == id) {
                return currentGame;
            }
        }
        return null;
    }

    /**
     * Finds a game by its unique name, ignoring letter case.
     *
     * @param name unique game name
     * @return matching game, or null when no game has that name
     */
    public Game getGame(String name) {
        if (name == null) {
            return null;
        }

        Iterator<Game> iterator = games.iterator();
        while (iterator.hasNext()) {
            Game currentGame = iterator.next();
            if (currentGame.getName().equalsIgnoreCase(name.trim())) {
                return currentGame;
            }
        }
        return null;
    }

    /**
     * Returns the number of active games.
     *
     * @return active game count
     */
    public int getGameCount() {
        return games.size();
    }
}
