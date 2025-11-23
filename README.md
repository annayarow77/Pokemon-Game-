# Pokémon Ga-Olé Java Game

A turn-based Pokémon battle and catch game implemented in Java with a simple GUI for battle interactions.

## Project Overview

Pokémon Ga-Olé is a game where players can:

- Choose from different Pokémon types (Fire, Water, Grass, Electric)
- Battle wild Pokémon in different stages
- Catch Pokémon using various Pokeballs
- Build and manage a team of up to 5 Pokémon
- Compete for high scores

## Core Classes and Relationships

### Main Classes

1. [`PokemonMain`](src/PokemonMain.java)

   - Main game loop and user interface
   - Manages player interactions and game flow
   - Integrates all other components

2. [`PokemonSys`](src/PokemonSys.java)

   - Core game system managing battles, catching, and player data
   - Maintains player roster and stage information
   - Handles Pokemon creation and management

3. [`Player`](src/Player.java)
   - Stores player information
   - Manages player's Pokémon team
   - Tracks player score

### Pokémon Classes

4. [`Pokemon`](src/Pokemon.java) (Abstract Class)
   - Base class for all Pokémon types
   - Defines common attributes (health, damage, name, etc.)
   - Abstract methods for element-specific behavior

Element-specific implementations:

- [`Fire`](src/Fire.java)
- [`Water`](src/Water.java)
- [`Grass`](src/Grass.java)
- [`Electric`](src/Electric.java)

### Support Classes

5. [`StorePokemon`](src/StorePokemon.java)

   - Database of all available Pokémon
   - Manages Pokémon names and their element/star relationships

6. [`Stage`](src/Stage.java)

   - Defines battle environments
   - Controls which Pokémon types appear in each stage

7. [`Pokeball`](src/Pokeball.java)

   - Implements different types of Pokeballs
   - Manages catch rates and probabilities

8. [`BattleButton`](src/BattleButton.java)

   - Handles the button-mashing mini-game
   - Used in battles and catching mechanics

9. [`Displayer`](src/Displayer.java)
   - Manages all game text output
   - Formats and displays game information

## Game Mechanics

### Battle System

- Turn-based battles using button-mashing mechanics
- Type effectiveness system (Fire, Water, Grass, Electric)
- Damage calculation based on:
  - Base damage
  - Element multipliers
  - Button press count

### Catching System

- Different Pokeball types with varying catch rates
- Star level affects catch difficulty
- Button-mashing affects catch probability
- Team size limit of 5 Pokémon

### Scoring System

- Points awarded for:
  - Catching Pokémon (1000-3500 points)
  - Winning battles (1500-5000 points)
- Higher star Pokémon worth more points
- Leaderboard tracking top 3 players

## Type Effectiveness

- Fire:

  - Strong against: Grass
  - Weak against: Water
  - Normal against: Electric

- Water:

  - Strong against: Fire
  - Weak against: Grass, Electric
  - Normal against: None

- Grass:

  - Strong against: Water
  - Weak against: Fire
  - Normal against: Electric

- Electric:
  - Strong against: Water
  - Weak against: Grass
  - Normal against: Fire

## Star Levels

- 1 Star: Base stats
- 2 Star: 20% stat increase
- 3 Star: 30% stat increase
- 4 Star: 40% stat increase

## How to Play

1. Select a player ID (1-5)
2. Choose initial Pokémon from three random options
3. Enter battles in either Volcano or Forest stage
4. Choose two Pokémon for your battle team
5. Battle using spacebar mini-game
6. Attempt to catch defeated Pokémon
7. Manage your team and aim for high scores
