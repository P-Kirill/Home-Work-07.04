import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Здравствуйте");
        System.out.print("Введите цену товара (в руб.):");
        int price = scanner.nextInt();
        System.out.print("Введите вес товара (в кг.):");
        int weight = scanner.nextInt();
        System.out.print("Размер пошлины (в руб.) составит: " + calculateCustoms(price, weight));
    }
    public static int calculateCustoms(int price, int weight){
        int payment = price / 100 + weight * 100;
        return payment;
    }
}

