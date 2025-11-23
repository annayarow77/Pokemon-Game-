package module_1;

public class Player {
    private Pokemon[] ownPokemon;
    private Pokemon[] battlePokemon;
    private Pokemon curPokemon;
    private final int playerId;
    private int score;


    public Player(int id) {
        this.playerId = id;
        ownPokemon = new Pokemon[5];
        battlePokemon = new Pokemon[2];
        this.score = 0;
    }

    //================== PRIVATE METHODS ====================//


    private void AddPoints(int points) {
        score += points;
    }

    //================== PUBLIC METHODS ====================//

    public int GetId() {
        return playerId;
    }

    public Pokemon GetPokemonAtPos(int pokemonId) {
        return ownPokemon[pokemonId];
    }

    public void SetCurPokemon(Pokemon pokemon) {
        this.curPokemon = pokemon;
    }

    public Pokemon GetCurPokemon() {
        return curPokemon;
    }

    public Pokemon[] GetTeam() {
        return ownPokemon;
    }

    public Pokemon[] GetBattlePokemon(){
        return battlePokemon;
    }

    public void SetBattlePokemon(Pokemon p1, Pokemon p2){
        battlePokemon[0] = p1;
        battlePokemon[1] = p2;
    }

    public void SetTeam(Pokemon pokemonNew, int teamPos) {
        this.ownPokemon[teamPos] = pokemonNew;
    }

    public int GetScore(){
        return score;
    }

    public boolean AllBattlePokemonFainted() {
        return battlePokemon[0].GetIsFaint() && battlePokemon[1].GetIsFaint();
    }

    public int GetPlayerId() {
        return playerId;
    }

    /**
     * Calculates and adds points to the player's score for catching a Pokemon.
     * The number of points awarded is determined by the star level of the caught Pokemon.
     * @param enemyPokemon The Pokemon that was successfully caught.
     */
    public void CatchPokemonScore(Pokemon enemyPokemon) {
        // Assuming pokemon has a method getStarLevel() that returns its star level
        int points = switch (enemyPokemon.GetStar()+1) {
            case 1 -> 1000;
            case 2 -> 2000;
            case 3 -> 2500;
            case 4 -> 3500;
            default -> 0;
        };
        AddPoints(points);
        System.out.println("Earn score for catching Pokemon: "+points);
    }
    /**
     * Calculates and adds points to the player's score for defeating a Pokemon in battle.
     * The number of points awarded is determined by the star level of the defeated Pokemon.
     * @param enemyPokemon The Pokemon that was defeated in battle.
     */
    public void BattlePokemonScore(Pokemon enemyPokemon) {
        // Assuming pokemon has a method getStarLevel() that returns its star level
        int points = switch (enemyPokemon.GetStar()+1) {
            case 1 -> 1500;
            case 2 -> 2500;
            case 3 -> 3500;
            case 4 -> 5000;
            default -> 0;
        };
        AddPoints(points);
        System.out.println("Earn score for defeating Pokemon: "+points);

    }

}