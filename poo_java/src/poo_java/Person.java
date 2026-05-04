package poo_java;

import java.time.OffsetDateTime;

public class Person {
	
	private final String name; //declarar como private
	private int age;
	
	private int lastYearAgeInc = OffsetDateTime.now().getYear();
	
	//construtor
	
	public Person(String name) {
		this.name = name;
		this.age = 1;
	}

	//método get - ler e pega valor
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	//metodo set - altera e define valor
	
	public void incAge() {
		if (this.lastYearAgeInc >= OffsetDateTime.now().getYear()) return;
		
		this.age +=1;
		this.lastYearAgeInc = OffsetDateTime.now().getYear();
	}
	
	


}
