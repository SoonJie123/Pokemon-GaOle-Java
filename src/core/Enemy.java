package core;

public class Enemy {
	Pokemon opponent1;
	Pokemon opponent2;
	
    public Enemy(Pokemon pokemon1, Pokemon pokemon2) {
        opponent1 = pokemon1;
        opponent2 = pokemon2;
    }

    public Pokemon getPokemon1() {
        return opponent1;
    }

    public Pokemon getPokemon2() {
        return opponent2;
    }

    public boolean isEnemyAlive() {
        boolean pokemon1Fainted = opponent1.getHp() >0;
        boolean pokemon2Fainted = opponent2.getHp() >0;
        return pokemon1Fainted || pokemon2Fainted;
    }
}

