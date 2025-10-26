import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] grocerys = {"Молоко", "Хлеб", "Гречка", "Куринное филе", "Сосиски"};
        int[] costs = {50, 14, 80, 400, 250};
        int[] basket = new int[costs.length];

        showTitle(grocerys, costs);
        while (true) {
            System.out.println("Выберите товар и количество или введите end");
            String command = scanner.nextLine();
            if (command.equals("end")) {
                break;
            }
            String[] input = command.split(" ");
            int productNumber  = Integer.parseInt(input[0]) - 1;
            int productCount  = Integer.parseInt(input[1]);

            // Проверим допустимасть введенного номера строки товара
            // Если номер за приделами диапазона [0..размер массива цен]
            // ообщим об ошибке и повторим ввод
            if (productNumber >= 0  && productNumber < costs.length ) {
                basket[productNumber] += productCount ;
            } else System.out.println("Неизвестная команда!");

        }
        
        showResult(grocerys, costs, basket);
    }

    private static void showResult(String[] grocerys, int[] costs, int[] basket) {
        int sumProducts = 0;
        System.out.println("\nВаша корзина:");
        for (int i=0; i < basket.length; i++) {
            if (basket[i] > 0) {
                int sum = basket[i] * costs[i];
                System.out.printf("%s %d штук %d руб/шт %d руб в сумме",
                        grocerys[i],
                        basket[i],
                        costs[i],
                        sum);
                sumProducts += sum;
                System.out.println();
            }
        }
        System.out.println("Итого " + sumProducts + " руб");

    }


    private static void showTitle(String[] grocerys, int[] costs) {
        System.out.println("Список возможных товаров для покупки:\n");
        int printIndex = 1;
        for (String product: grocerys) {
           System.out.println(printIndex+". "+product+ " " + costs[printIndex-1]+ " руб/шт");
           printIndex ++;
        }
        System.out.println();
    }
}