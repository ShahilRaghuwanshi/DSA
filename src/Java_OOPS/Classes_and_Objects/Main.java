package Java_OOPS.Classes_and_Objects;

public class Main {

	public static class Person{
		int age;			//data member-1
		String name;		//data member-2
		
		void saysHi() {		//member function/function
			System.out.println(name + "[" + age + "] says hi");
		}
	}
	
	public static void main(String[] args) {
		Person p1 = new Person();
		p1.age = 10;
		p1.name = "A";
		p1.saysHi();
		
		Person p2 = new Person();
		p2.age = 20;
		p2.name = "B";
		p2.saysHi();
		
		Person p3 = p1;
		p3.age = 30;
		p3.saysHi();
		p1.saysHi();
	}
}
