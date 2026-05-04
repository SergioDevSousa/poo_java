package poo_java;



public class Main {

	public static void main(String[] args) {
		
		//construtor male
		var male = new Person("João");
		male.incAge();
		//construtor female
		var female = new Person("Maria");
		female.incAge();
		
		System.out.println("Nome masculino: " + male.getName() + " idade: " + male.getAge());
		System.out.println("Nome feminino: " + female.getName() + " idade: " + female.getAge());
		
		}
		
}


