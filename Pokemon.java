package PokemonArenaBattle;

public class Pokemon {
	protected String name;
	protected int hp;
	protected int attackPower;
	protected int energy;
	protected boolean isShielded;
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getHp() {
		return hp;
	}
	public void setHp(int hp) {
		this.hp = hp;
	}
	public int getAttackPower() {
		return attackPower;
	}
	public void setAttackPower(int attackPower) {
		this.attackPower = attackPower;
	}
	public int getEnergy() {
		return energy;
	}
	public void setEnergy(int energy) {
		this.energy = energy;
	}
	
	
	Pokemon(String name, int hp, int attackPower, int energy){
		this.name = name;
		this.hp = hp;
		this.attackPower = attackPower;
		this.energy = energy;
		this.isShielded = false;
	}
	
	public int attack(Pokemon opponent) {
		System.out.println(name + " uses a Normal attack on " + opponent.name);
		return this.attackPower;
	}
	
	public int specialAttack(Pokemon opponent) {
		if (this.energy < 20 ) {
			System.out.println(name + " does not have 20 energy. So it uses normal attack. ");
			return attack(opponent);
		}
		int damage = this.attackPower * 2;
		this.energy = this.energy - 20;
		System.out.println(name + " uses a Special attack on " + opponent.name);
		return damage;
	}
	
	
	
	public void defend() {
		this.isShielded = true;
		System.out.println(name + "uses defend. ");
	}
	
	
	
	
	public void takeDamage(int damage) {
		this.hp = this.hp - damage;
		if (this.hp < 0 ) {
			this.hp = 0;
		}
		System.out.println( name + "took " + damage + " damage. Remaining HP : " + this.hp );
		
		if (isFainted()) {
			System.out.println (name + " has fainted! ");
		}
	}
	
	
	
	public boolean isFainted() {
		if (this.hp <=0) {
			return true;
		}
		return false;
		
	}
	
	
	
	public void displayStatus() {
		System.out.println(name + "-->\n HP : " + hp + "\nEnergy : " + energy + "\nAttack : " + attackPower); 
	}
	
}
