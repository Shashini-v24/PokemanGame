package PokemonArenaBattle;

public class Bulbasaur extends Pokemon{
	public Bulbasaur() {
		super("Bulbasaur", 110, 20, 40);
	}
	
	@Override
	public int specialAttack(Pokemon opponent) {
		energy = energy - 20;
		int damage= this.attackPower*2;
		System.out.println(name + "uses Vine whip on " + opponent.name);
		return damage;
	}
	
	public void vineWhip() {
		System.out.println("Bulbasaur uses VineWhip special ability.");
	}
}
