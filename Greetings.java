import java.util.Scanner;

public class Greetings {

    public static void main(String[] args) {

	Scanner input = new Scanner(System.in);

	System.out.println("Using a Scanner");

	System.out.print("Enter name: ");
	String name = input.nextLine();
	System.out.print("Enter age: ");
	String age = input.nextLine();

	System.out.println("Greetings " + name + "! you are " +  age + " years old!");

	System.out.println("Using IO: ");
	name = IO.readln("Enter name: ");
	age = IO.readln("Enter age: ");

	IO.println("Greetings " + name + "! you are "  + age + " years old");

    }

}
