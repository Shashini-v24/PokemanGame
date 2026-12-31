package PokemonArenaBattle;
import java.util.Scanner;



public class Battle {
	Trainer trainer1;
	Trainer trainer2;
	
	static Scanner scanner = new Scanner(System.in);
	
	public Battle(Trainer trainer1, Trainer trainer2) {
		this.trainer1 = trainer1;
		this.trainer2 = trainer2;
	}
	
//	public static void war(int choice1,Pokemon p1,Pokemon p2) {
//		
//		boolean p1Shield = false;
//		boolean p2Shield = false;
//		
//		if (choice1 == 3) {
//			p1.defend();    
//			p1Shield = true;
//		}else {
//			int damage =0;
//			if (choice1 == 2) {
//				damage = p1.specialAttack(p2);
//				
//			}else {
//				damage = p1.attack(p2);
//			}
//			
//			if (p2Shield) {
//				damage = damage/2;
//				System.out.println(p2.name + "'s shield reduced damage by half!");
//				p2Shield = false;
//			}
//			
//			p2.takeDamage(damage);
//			
//		}
//		
		
//		if (p2.isFainted()) {
//			break;
//		}
//	}
	
	
	private void war(Trainer trainer, Pokemon attacker, Pokemon defender) {
	    System.out.println("\n" + trainer.name + "'s Turn with " + attacker.name );
	    System.out.println("HP: " + attacker.hp + " | Energy: " + attacker.energy);
	    System.out.println("Choose: \n1. Normal Attack  \n2. Special Attack  \n3. Defend");
	    System.out.print("Enter choice: ");
	    int choice = scanner.nextInt();

	    
	    if (choice == 3) {
	        attacker.defend();
//	        return true; 
	        return;
	    }
	    int damage = 0;
	    if (choice == 2) {
	        if (attacker.energy < 20) {
	            System.out.println(attacker.name + " doesn't have enough energy (needs 20)! Turn wasted!");
//	            return false; 
	            return;
	        }
	        damage = attacker.specialAttack(defender);
	    } else {
	       
	        damage = attacker.attack(defender);
	    }
	    if (defender.isShielded) {
	        damage = damage / 2;
	        System.out.println(defender.name + "'s shield reduced damage by half!");
	    }

	    defender.takeDamage(damage);
//	    return false;
	}
	
	
	
	public void startBattle() {
		Scanner scanner = new Scanner(System.in);
		int totalRounds = 3;
		
		
	
		System.out.println("\n======POKEMON BATTLE ARENA MATCH======");
		System.out.println(trainer1.name + " VS " + trainer2.name);
		System.out.println("\n======================================");
		
	
		
		for (int i=0; i<totalRounds; i++) {
			int roundNum = i + 1;
			Pokemon p1 = trainer1.pokemons[i];
			Pokemon p2 = trainer2.pokemons[i];
			
			System.out.println("\nROUND " + roundNum + " : "+ "\n" + trainer1.name +"'s" + p1.name + " VS " + trainer2.name +"'s" + p2.name );
			
			if (p1 instanceof Pikachu) {
				Pikachu pikachu = (Pikachu) p1;
				pikachu.thunderstorm();
			}else if (p1 instanceof Charmander) {
				Charmander charmander = (Charmander) p1;
				charmander.flamethrower();
			}else if (p1 instanceof Squirtle) {
				Squirtle squirtle = (Squirtle) p1;
				squirtle.waterGun();
			}else if (p1 instanceof Bulbasaur) {
				Bulbasaur bulbasaur = (Bulbasaur) p1;
				bulbasaur.vineWhip();
			}
			
			
			if (p2 instanceof Pikachu) {
				Pikachu pikachu = (Pikachu) p2;
				pikachu.thunderstorm();
			}else if (p2 instanceof Charmander) {
				Charmander charmander = (Charmander) p2;
				charmander.flamethrower();
			}else if (p2 instanceof Squirtle) {
				Squirtle squirtle = (Squirtle) p2;
				squirtle.waterGun();
			}else if (p2 instanceof Bulbasaur) {
				Bulbasaur bulbasaur = (Bulbasaur) p2;
				bulbasaur.vineWhip();
			}
			
			
//			boolean p1Shield = false;
//			boolean p2Shield = false;
			
			while (!p1.isFainted() && !p2.isFainted()) {
				
//				p1Shield = war(trainer1, p1, p2, p2Shield);
//				p2Shield = false;
				
				
				war(trainer1, p1, p2);
				
				
//				System.out.println("\n" + trainer1.name + "'s trun with " + p1.name );
//				System.out.println("HP : " + p1.hp + ", Energy : " + p1.energy); 
//				System.out.println("Choose : " + "\n1. Normal Attack " + "\n2. Special Attack " + "\n3. Defend");
//				System.out.print("Enter your choice : ");
//				
//				int choice1 = scanner.nextInt();
//				
//				Battle.war(choice1,p1,p2);
				
				
				
//				if (choice1 == 3) {
//					p1.defend();
//					p1Shield = true;
//				}else {
//					int damage =0;
//					if (choice1 == 2) {
//						damage = p1.specialAttack(p2);
//				
//					}else {
//						damage = p1.attack(p2);
//					}
//					
//					if (p2Shield) {
//						damage = damage/2;
//						System.out.println(p2.name + "'s shield reduced damage by half!");
//						p2Shield = false;
//					}
//					
//					p2.takeDamage(damage);
//					
//				}
//				
//				
				if (p2.isFainted()) {
					break;
				}
//				
//				p1Shield = false;
//				p2Shield = war(trainer2, p2, p1, p1Shield);
				
				war(trainer2, p2, p1);
				
				
//				System.out.println("\n" + trainer2.name + "'s trun with " + p2.name );
//				System.out.println("HP : " + p2.hp + ", Energy : " + p2.energy); 
//				System.out.println("Choose : " + "\n1. Normal Attack " + "\n2. Special Attack " + "\n3. Defend");
//				System.out.print("Enter your choice : ");
//				
//				int choice2 = scanner.nextInt();
//				
//				Battle.war(choice2,p2,p1);
				
//				if (choice2 == 3) {
//					p2.defend();
//					p2Shield = true;
//				}else {
//					int damage =0;
//					if (choice2 == 2) {
//						damage = p2.specialAttack(p1);
//				
//					}else {
//						damage = p2.attack(p1);
//					}
//					
//					if (p1Shield) {
//						damage = damage/2;
//						System.out.println(p1.name + "'s shield reduced damage by half!");
//						p1Shield = false;
//					}
//					
//					p1.takeDamage(damage);
//					
//				}
				if (p1.isFainted()) {
					break;
				}
			}
//				
//				
				if (p2.isFainted()) {
					System.out.println("\nRound " + roundNum + " Winner : " + trainer1.name + "'s " + p1.name);
					trainer1.score++;
				}else {
					System.out.println("\nRound " + roundNum + " Winner : " + trainer2.name + "'s " + p2.name);
					trainer2.score++;
				}
				
				
//				System.out.println("\n======ROUND" + (i+1) +"======");
//				System.out.println(trainer1.name + "'s Total points : " + trainer1.score);
//				System.out.println(trainer2.name + "'s Total points : " + trainer2.score);
				
				
				
			
			
			
			System.out.println("\n======ROUND" + (i+1) +"======");
			System.out.println(trainer1.name + "'s Total points : " + trainer1.score);
			System.out.println(trainer2.name + "'s Total points : " + trainer2.score);
			
			
				
		}
		
			
				
				System.out.println("n======FINAL SCOREBOARD======");
				System.out.println(trainer1.name + "'s Total points : " + trainer1.score);
				System.out.println(trainer2.name + "'s Total points : " + trainer2.score);
				
				System.out.println("-----------------------------");
				if (trainer1.score> trainer2.score) {
					System.out.println("Tournament winner : " + trainer1.name);
				}else if (trainer2.score > trainer1.score) {
					System.out.println("Tournament winner : " + trainer2.name);
				}else {
					System.out.println("Tournament ended in DRAW!");
				}	
		
		
	
	}
	
}
