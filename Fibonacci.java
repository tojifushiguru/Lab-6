import java.util.Scanner;

public class Fibonacci {

    public static void main(String[] args) {

	Scanner input = new Scanner(System.in);
	System.out.print("Enter a number: ");	
	int num = input.nextInt();

	int firstTerm = 0, secondTerm = 1;

	for(int i = 1; i <= num; i++) {
	    System.out.print(firstTerm + ", ");

	    int nextTerm = firstTerm + secondTerm;
	    firstTerm = secondTerm;
	    secondTerm = nextTerm;
	}
    }	

}
