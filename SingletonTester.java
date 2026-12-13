package com.gamingroom;

/**
 * Demonstrates that the GameService singleton is shared across classes.
 */
public class SingletonTester {

    /**
     * Retrieves the singleton and prints all games currently registered.
     */
    public void testSingleton() {
        System.out.println("\nAbout to test the singleton...");

        // This returns the same object that ProgramDriver received.
        GameService service = GameService.getInstance();

        System.out.println("GameService singleton available: "
                + (service == GameService.getInstance()));

        // Print all games registered in the shared service.
        for (int index = 0; index < service.getGameCount(); index++) {
            System.out.println(service.getGame(index));
        }
    }
}
