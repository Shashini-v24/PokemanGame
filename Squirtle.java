package PokemonArenaBattle;

public class Squirtle extends Pokemon{
	public Squirtle() {
		super("Squirtle", 120, 15, 60);
	}
	
	@Override
	public int specialAttack(Pokemon opponent) {
		energy = energy - 20;
		int damage= this.attackPower*2;
		System.out.println(name + "uses water gun on " + opponent.name);
		return damage;
	}
	
	public void waterGun() {
		System.out.println("Squirtle uses WaterGun special ability.");
	}
}
