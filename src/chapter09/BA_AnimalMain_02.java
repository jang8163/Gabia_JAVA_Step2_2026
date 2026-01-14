package chapter09;

public class BA_AnimalMain_02 {

	public static void main(String[] args) {

		//Dog dog = new Dog();
		//Cat cat = new Cat();
		//dog.sound();
		//cat.sound();
		
		//public void animalSound 라면? 
		//AnimalMain_02 ani = new AnimalMain_02();
		//ani.animalSound(new Dog());
		
		System.out.println();
		animalSound(new BD_Dog());
		animalSound(new BC_Cat());
	}
	
	//animalSound 메서드 만들어서 사용
	public static void animalSound (BB_Animal animal) {
		animal.sound();
	}
	

}


/*
Animal[] animals = { new Dog(), new Cat() };

for(Animal a : animals) {
	AnimalSound(a);
}
}

static void AnimalSound(Animal animal) {
animal.sound();
}
*/