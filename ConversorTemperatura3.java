import java.util.Scanner;

public class ConversorTemperatura3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a temperatura em graus Celsius: ");
        double celsius = scanner.nextDouble();

        double fahrenheit = (celsius * 9/5) + 32;
        double kelvin = celsius + 273.15;

        System.out.println(celsius + " graus Celsius equivalem a:");
        System.out.println(fahrenheit + " graus Fahrenheit");
        System.out.println(kelvin + " Kelvin");

        scanner.close();
    }
}