package PokemonArenaBattle;

public class Trainer {
	String name;
	Pokemon[] pokemons;
	int pokemonCount;
	int score;
	
	public Trainer (String name) {
		this.name = name;
		this.pokemons = new Pokemon[3];
		this.pokemonCount = 0;
		this.score = 0;
		
	}
	
	public void addPokemon(Pokemon p) {
		if (pokemonCount < pokemons.length) {
			pokemons[pokemonCount] = p;
			pokemonCount++;
		}
	}
	
	public void displayAvailablePokemon() {
		System.out.println("Trainer " + name + "'s Pokemon --- >");
		for (int i=0; i<pokemonCount; i++) {
			System.out.print((i+1) + ". ");
			pokemons[i].displayStatus();
		}
	}
	
}
