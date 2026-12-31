package PokemonArenaBattle;

public class Pikachu extends Pokemon{
	public Pikachu() {
		super("Pikachu", 90, 20, 60);
	}
	
	@Override
	public int specialAttack(Pokemon opponent) {
		energy = energy - 20;
		int damage= this.attackPower*2;
		System.out.println(name + "uses Thunderbolt on " + opponent.name);
		return damage;
		
		
	
	}
	
	
	
	
	public void thunderstorm() {
		System.out.println("Pikachu uses Thunderstorm special ability.");
	}
	
	
}
