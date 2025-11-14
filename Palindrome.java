import java.util.Scanner;

public class Palindrome {

    public static void main(String[] args) {
	
	Scanner input = new Scanner(System.in);

	System.out.print("Enter a string: ");
	String str = input.nextLine();
	String reverseStr = "";

	for(int i = str.length() - 1; i >= 0; i--) {
	    reverseStr += str.charAt(i);
	}
	
	if(str.toLowerCase().equals(reverseStr.toLowerCase())) {
	   System.out.println("This string is a palindrome: " + str);
	} else {
	   System.out.println("This string is not a palindrome: " + str);
	}
    }

}
