import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

class Products {

   String name = "";
   double price = 0.00;

   public Products(String name, double price) {
       this.name = name;
       this.price = price;
   }

}

public class ArrayListAndProducts {

    public static void main(String[] args) {

	Scanner input = new Scanner(System.in);

	Products prod1 = new Products("Banana", 50.00);
	Products prod2 = new Products("Apple" , 40.00);
	Products prod3 = new Products("Grapes", 60.00);

	System.out.print("Enter a number: ");
	double num = input.nextDouble();

	ArrayList<Products> products = new ArrayList<>(Arrays.asList(prod1, prod2, prod3));

	long totalProds = products.stream().filter(product -> product.price > num).count();

	System.out.println("Total products: " + totalProds);

    }

}
