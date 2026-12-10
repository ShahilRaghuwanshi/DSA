package Java_OOPS.Constructors_And_This;

public class Main {
	public static class Person{
		int age;
		String name;
		void saysHi() {
			System.out.println(name + "[" + age + "] says hi");
		}
		
		//If we forget, java provides our class a default constructor
		Person(){
			//constructor
		}
		
		//Parameterized constructor
		Person(int age, String name){
			this.age = age;
			this.name = name;
		}
	}
	
	public static void main(String[] args) {
		Person p1 = new Person();
		p1.age = 10;
		p1.name = "A";
		p1.saysHi();
		
		Person p2 = new Person(20, "B");
		p2.saysHi();
		
	}
}
