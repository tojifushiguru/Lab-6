import java.util.Scanner;

public class SumAverage {

    public static void main(String[] args) {
	
	Scanner input = new Scanner(System.in);

	int[] nums = new int[5];
	int sum = 0;
	int avg = 0;

	System.out.println("Enter 5 numbers: ");
	for(int i = 0; i < nums.length; i++) {
	    nums[i] = input.nextInt();
	}

	for(int i = 0; i < nums.length; i++) {
	    sum += nums[i];	    
	}

	avg = sum / nums.length;

	System.out.println("Sum: " + sum + "\nAverage: " + avg);
    }

}
