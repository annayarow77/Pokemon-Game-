package module_1;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class PokemonMain {
    // Main application logic for a Pokemon game.
// It handles the overall flow, including player selection, main menu interactions,
// and delegating specific game actions like battles and team management to other classes.
// The main loop continues until the user chooses to exit the game.
// It includes error handling for invalid user input and exceptions.
    private static final int MAX_PLAYERS = 5;
    private static final int EXIT_OPTION = 6;
    private static final int BATTLE_OPTION = 1;
    private static final int VIEW_TEAM_OPTION = 2;
    private static final int DELETE_POKEMON_OPTION = 3;
    private static final int VIEW_SCORES_OPTION = 4;
    private static final int RETURN_TO_MAIN_OPTION = 5;

    private static Displayer displayer = new Displayer();


    /**
     * The main entry point for the Pokemon game application.
     * This method initializes the game state, presents the main menu to the user,
     * and enters a loop to handle user input and game logic until the user
     * decides to exit the application. It manages player selection,
     * initial Pokemon assignment, and delegates to other methods
     * for specific game actions.
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PokemonSys ps = new PokemonSys();

        int option = 0, playerId, playerOption;
        int pokemonOpt;
        String p1, p2, p3;

        do {
            try {
                displayer.PrintMainMenu();
                option = input.nextInt();
                if (option >= 1 && option <= 5) {
                    System.out.println("Success! PlayerID found");
                    playerId = option - 1;
                    if (ps.GetPlayer(playerId).GetTeam()[0] == null) {
                        System.out.println("Seems like you don't have a Pokemon in your team, so choose one random Pokemon");
                        p1 = ps.StarterPokemon(null, null);
                        p2 = ps.StarterPokemon(p1, null);
                        p3 = ps.StarterPokemon(p1, p2);
                        while (true) {
                            System.out.println("[1]" + p1);
                            displayer.DisplayPokemonStats(p1);
                            System.out.println("[2]" + p2);
                            displayer.DisplayPokemonStats(p2);
                            System.out.println("[3]" + p3);
                            displayer.DisplayPokemonStats(p3);
                            System.out.println("Select which Pokemon you want to start with.");
                            pokemonOpt = input.nextInt();
                            if (pokemonOpt < 1 || pokemonOpt > 3) {
                                System.out.println("Invalid option");
                            } else {
                                switch (pokemonOpt) {
                                    case 1:
                                        ps.AddPokemon(playerId, p1);
                                        break;
                                    case 2:
                                        ps.AddPokemon(playerId, p2);
                                        break;
                                    case 3:
                                        ps.AddPokemon(playerId, p3);
                                        break;
                                }
                                break;
                            }
                        }
                    }
                    do {
                        Player player = ps.GetPlayer(playerId);
                        ps.RefillPokemon(playerId);
                        displayer.PrintMenu();
                        playerOption = input.nextInt();

                        if (playerOption == BATTLE_OPTION) { // Battle
                            handleBattle(player, ps, displayer, input);
                        } else if (playerOption == VIEW_TEAM_OPTION) {
                            displayer.PrintTeam(player);
                        } else if (playerOption == DELETE_POKEMON_OPTION) {
                            displayer.PrintTeam(player);
                            do {
                                System.out.println("Enter the Pokemon ID to delete the Pokemon");
                                System.out.println("Enter 0 to go back");
                                playerOption = input.nextInt();
                                if (playerOption == 0) {
                                    break;
                                }
                                if (playerOption >= 1 && playerOption <= 5) {
                                    try {
                                        Pokemon[] team = player.GetTeam();
                                        int nonNullPokemonCount = 0;

                                        for (Pokemon pokemon : team) {
                                            if (pokemon != null) {
                                                nonNullPokemonCount++;
                                            }
                                        }
                                        if (team[playerOption - 1] != null) {
                                            if (nonNullPokemonCount > 1) {
                                                ps.DeletePokemon(playerId, playerOption - 1);
                                                break; // Exit the loop after successful deletion
                                            } else {
                                                System.out.println("You cannot delete the last Pokemon in your team.");
                                            }
                                        } else {
                                            System.out.println("No Pokemon at this slot.");
                                        }
                                    } catch (Exception e) {
                                        System.out.println("An error occurred: " + e.getMessage());
                                    }
                                } else {
                                    System.out.println("No Pokemon at this slot.\n");
                                }
                            } while (true);
                        } else if (playerOption == VIEW_SCORES_OPTION) {
                            ps.DisplayTopScorers();
                        } else if (playerOption <= 0 || playerOption > 6) {
                            System.out.println("Invalid Option!!!");
                        }
                    } while (playerOption != RETURN_TO_MAIN_OPTION);
                } else if (option <= 0 || option > 6) {
                    System.out.println("Invalid PlayerID! Try again");
                }
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
                input.nextLine(); // Clear the scanner buffer
            }
        } while (option != EXIT_OPTION);
        System.out.println("Thank you for playing");
    }

    /**
     * Handles the battle logic between a player's Pokemon and an enemy Pokemon.
     * This method orchestrates the selection of the battle stage, the enemy Pokemon,
     * and the player's battle team. It then enters a battle loop,
     * allowing the player to choose actions like attacking or switching Pokemon,
     * and checks for the end of the battle.
     * @param player The current player.
     * @param ps The Pokemon system object for game logic.
     * @param displayer The displayer object for printing game information.
     * @param input The scanner object for user input.
     */
    private static void handleBattle(Player player, PokemonSys ps, Displayer displayer, Scanner input) {
        int stage = selectStage(input);
        Pokemon enemyPokemon = getEnemyPokemon(ps, stage);
        if (enemyPokemon == null) return;

        Pokemon[] battleTeam = selectBattleTeam(player, ps, displayer, input);
        if (battleTeam == null) return;

        player.SetBattlePokemon(battleTeam[0], battleTeam[1]);
        player.SetCurPokemon(battleTeam[0]);

        handleBattleMenu(player, enemyPokemon, ps, displayer, input);
    }

    /**
     * Prompts the user to select a battle stage and validates the input.
     * @param input The scanner object for user input.
     * @return The selected stage (0 or 1).
     */
    private static int selectStage(Scanner input) {
        int stage;
        displayer.PrintStage();
        while (true) {
            stage = input.nextInt() - 1;
            if (stage == 0 || stage == 1) {
                System.out.println("You chose Stage " + (stage + 1));
                break;
            } else {
                System.out.println("Invalid Stage!");
            }
        }
        return stage;
    }

    /**
     * Retrieves a random enemy Pokemon for the specified stage.
     * It includes a retry mechanism to handle potential failures in obtaining the Pokemon.
     * @param ps The Pokemon system object.
     * @param stage The selected battle stage.
     * @return A Pokemon object representing the enemy, or null if retrieval fails.
     */
    private static Pokemon getEnemyPokemon(PokemonSys ps, int stage) {
        int maxAttempts = 3;
        int attempts = 0;

        while (attempts < maxAttempts) {
            try {
                Pokemon enemyPokemon = ps.GetEnemyPokemon(stage);
                if (enemyPokemon != null) {
                    return enemyPokemon;
                }
                System.out.println("Retrying to get enemy Pokemon... Attempt " + (attempts + 1));
                attempts++;
            } catch (Exception e) {
                System.out.println("Error getting enemy Pokemon: " + e.getMessage());
                return null;
            }
        }
        System.out.println("Failed to get enemy Pokemon after " + maxAttempts + " attempts");
        return null;
    }

    /**
     * Guides the player through the process of selecting two Pokemon for their battle team.
     * It allows for the selection of a rental Pokemon if the player doesn't have a second one.
     * @param player The current player.
     * @param ps The Pokemon system object.
     * @param displayer The displayer object.
     * @param input The scanner object for user input.
     * @return An array of two Pokemon objects representing the selected battle team.
     */
    private static Pokemon[] selectBattleTeam(Player player, PokemonSys ps, Displayer displayer, Scanner input) {
        displayer.PrintTeam(player);
        System.out.println("Choose which 2 Pokemon you want in your team for this battle");
        int battle1, battle2;
        Pokemon battlePokemon1, battlePokemon2;
        while (true) {
            System.out.println("Choose your first Pokemon! (Will be your current Pokemon, can change to second Pokemon during battle)");
            battle1 = input.nextInt();
            if (battle1 >= 1 && battle1 <= player.GetTeam().length && player.GetPokemonAtPos(battle1 - 1) != null) {
                battlePokemon1 = player.GetPokemonAtPos(battle1 - 1);
                player.SetCurPokemon(battlePokemon1);
                break;
            } else {
                System.out.println("Invalid option. Please enter a valid Pokemon ID.");
            }
        }
        while (true) {
            System.out.println("Choose your second Pokemon! (If you don't have a second Pokemon enter 0 for a random rental Pokemon)");
            battle2 = input.nextInt();
            if (battle2 == 0) {
                battlePokemon2 = ps.RentalPokemon();
                break;
            }
            if (battle2 == battle1) {
                System.out.println("Cannot choose the same Pokemon!!");
            } else if (battle2 >= 1 && battle2 <= player.GetTeam().length && player.GetPokemonAtPos(battle2 - 1) != null) {
                battlePokemon2 = player.GetPokemonAtPos(battle2 - 1);
                break;
            } else {
                System.out.println("Invalid option. Please enter a valid Pokemon ID.");
            }
        }
        return new Pokemon[]{battlePokemon1, battlePokemon2};
    }

    /**
     * Manages the core battle menu and turn-based actions.
     * It displays the battle status, prompts the player for an action (attack or switch),
     * and processes the chosen action until the battle concludes.
     * @param player The current player.
     * @param enemyPokemon The enemy Pokemon in the battle.
     * @param ps The Pokemon system object.
     * @param displayer The displayer object.
     * @param input The scanner object for user input.
     */
    private static void handleBattleMenu(Player player, Pokemon enemyPokemon, PokemonSys ps, Displayer displayer, Scanner input) {
        while (true) {
            displayer.PrintBattle(player, enemyPokemon);
            int battleOption = getValidInput(input, 1, 2, "Choose your action (1: Attack, 2: Switch Pokemon)");

            if (battleOption == 1) {
                ps.BattlePokemon(player.GetCurPokemon(), enemyPokemon, player);
            } else {
                switchPokemon(player, displayer, input);
            }

            if (checkBattleEnd(player, enemyPokemon, ps, displayer, input)) {
                break;
            }
        }
    }
    /**
     * Handles the player's action to switch their current Pokemon during a battle.
     * It validates the switch choice and updates the player's current Pokemon
     * if the selected one is not fainted.
     * @param player The current player.
     * @param displayer The displayer object.
     * @param input The scanner object for user input.
     */
    private static void switchPokemon(Player player, Displayer displayer, Scanner input) {
        Pokemon[] battlePokemon = player.GetBattlePokemon();
        displayer.DisplayCurrentTeam(battlePokemon[0], battlePokemon[1]);
        int switchTo = getValidInput(input, 1, 2, "Select which Pokemon you want to switch to. 1 or 2");

        if (switchTo == 1 && !battlePokemon[0].GetIsFaint()) {
            player.SetCurPokemon(battlePokemon[0]);
        } else if (switchTo == 2 && !battlePokemon[1].GetIsFaint()) {
            player.SetCurPokemon(battlePokemon[1]);
        } else {
            System.out.println("Invalid Pokemon ID or Pokemon has fainted");
        }
    }
    /**
     * Checks for the conditions to end a battle, such as a Pokemon fainting.
     * It determines if the player or the enemy has won, handles the aftermath
     * (like catching a Pokemon), and returns a boolean indicating if the battle is over.
     * @param player The current player.
     * @param enemyPokemon The enemy Pokemon.
     * @param ps The Pokemon system object.
     * @param displayer The displayer object.
     * @param input The scanner object for user input.
     * @return true if the battle has ended, false otherwise.
     */
    private static boolean checkBattleEnd(Player player, Pokemon enemyPokemon, PokemonSys ps, Displayer displayer, Scanner input) {
        Pokemon[] battlePokemon = player.GetBattlePokemon();

        if (player.GetCurPokemon().GetIsFaint() && !player.AllBattlePokemonFainted()) {
            System.out.println(player.GetCurPokemon().GetName() + " has fainted. Change to another Pokemon.");
            // Automatically switch to the other Pokemon
            if (player.GetBattlePokemon()[0].GetIsFaint()) {
                player.SetCurPokemon(battlePokemon[1]);  // Use array index instead of battlePokemon2
            } else {
                player.SetCurPokemon(battlePokemon[0]);  // Use array index instead of battlePokemon1
            }
        }

        if (enemyPokemon.GetIsFaint()) {
            System.out.println("You win! Now you have a chance to catch " + enemyPokemon.GetName());
            displayer.PrintPokeball();
            input.nextLine();
            input.nextLine();
            ps.CatchPokemon(player, enemyPokemon);
            return true;
        } else if (player.AllBattlePokemonFainted()) {
            System.out.println("You lost!");
            return true;
        }
        return false;
    }
    /**
     * A utility method to get and validate integer input from the user within a specified range.
     * It handles `InputMismatchException` to prevent the program from crashing on invalid input.
     * @param input The scanner object.
     * @param min The minimum valid integer value.
     * @param max The maximum valid integer value.
     * @param prompt The message to display to the user.
     * @return A valid integer entered by the user.
     */
    private static int getValidInput(Scanner input, int min, int max, String prompt) {
        while (true) {
            System.out.println(prompt);
            try {
                int value = input.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("Please enter a number between %d and %d%n", min, max);
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                input.nextLine(); // Clear invalid input
            }
        }
    }
}
