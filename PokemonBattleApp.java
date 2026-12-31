package PokemonArenaBattle;

public class PokemonBattleApp {
	public static void main(String[] args) {
		Trainer ash  = new Trainer("Ash");
		Trainer misty = new Trainer ("Misty");
		
		ash.addPokemon((new Pikachu()));
		ash.addPokemon(new Charmander());
		ash.addPokemon(new Bulbasaur());
		
		misty.addPokemon((new Squirtle()));
		misty.addPokemon(new Bulbasaur());
		misty.addPokemon(new Pikachu());
		
		ash.displayAvailablePokemon();
		System.out.println();
		misty.displayAvailablePokemon();
		
		Battle arena = new Battle (ash,misty);
		arena.startBattle();
		
	}
}
