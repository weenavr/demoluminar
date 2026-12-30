package practiseprogram1;

public class Monkey {
	
	
	void jump() {
		System.out.println("Monkey is jumping");
		
	}
	
	void bite() {
		System.out.println("Monkey is biting");
		
	}

}

interface BasicAnimal{
	void eat();
	void sleep();
	
}

class Human extends Monkey implements BasicAnimal{
	
	void speak() {
		
		System.out.println("Human is speaking");
	}

	@Override
	public void eat() {
		System.out.println("human is eating");
		
	}

	@Override
	public void sleep() {
		System.out.println("human is sleeping");
		
	}


	public static void main(String[] args) {
		
		Human human = new Human();
		human.bite();
		human.sleep();
		human.speak();
		human.jump();
		

}
	
	
}
