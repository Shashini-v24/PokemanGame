package PokemonArenaBattle;

public class Charmander extends Pokemon{
	public Charmander() {
		super("Charmander", 100, 25, 40);
	}
	
	@Override
	public int specialAttack(Pokemon opponent) {
		energy = energy - 20;
		int damage= this.attackPower*2;
		System.out.println(name + "uses flame thrower on " + opponent.name);
		return damage;
	}
	
	public void flamethrower() {
		System.out.println("Charmander uses Flamethrower special ability.");
	}

}
