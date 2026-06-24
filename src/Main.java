import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("weight: ");
        float weight = scanner.nextFloat();
        System.out.print("height: ");
        float height = scanner.nextFloat();

        float area = weight * height;
        System.out.printf("Area of circle is: %.2f%n", area);
        float perimeter = 2 * (weight + height);
        System.out.printf("Chu vi : %.2f%n", perimeter );

    }
}
