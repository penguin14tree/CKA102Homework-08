package hw7;

import java.io.Serializable;

public class Dog implements Serializable, Speakable {
	private String name;
	private static final long serialVersionUID = 1L;
	
	public Dog(String name) {
			this.name = name;
	}
	
	//have  to override abstract met.
	public void speak() {
			System.out.println("This is Dog " + name + " speaking.");
	}
}
