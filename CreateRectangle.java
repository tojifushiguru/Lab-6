class Rectangle {
    int length = 10;
    int width = 5;

    public void calculateArea() {
        System.out.println(length * width);
    }
}

public class CreateRectangle {

    public static void main(String[] args) {
	Rectangle rect = new Rectangle();

	rect.calculateArea();
    }
}
