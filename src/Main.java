import java.util.Scanner;

public class Main {

    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int option;
        Taxes taxes = null;
        while (true) {
            System.out.println("==============================\n" +
                    " CALCULADORA DE TRIBUTOS\n" +
                    "==============================");
            System.out.println("1 - Alimentação");
            System.out.println("2 - Saúde e bem estar");
            System.out.println("3 - Vestuário");
            System.out.println("4 - Cultura");
            System.out.println("5 -Sair");
            System.out.println("Escolha:");
            option = scanner.nextInt();
            switch (option) {
                case 1 -> taxes = createNutrition();
                case 2 -> taxes = createHealth();
                case 3 -> taxes = createClothing();
                case 4 -> taxes = createCulture();
                case 5 -> {
                    System.out.println("Obrigado por utilizar a Calculadora de Tributos!");
                    scanner.close();
                    return;
                }
                default -> {
                    System.out.println("Opção Inválida");
                    continue;
                }
            }
            double total = taxes.getValue() + taxes.getTaxes();
            System.out.printf("""
                ==============================
                Valor do produto : R$ %.2f
                Valor do tributo : R$ %.2f
                Total            : R$ %.2f
                ==============================

            """, taxes.getValue(), taxes.getTaxes(),total);
        }


    }


    private static Taxes createNutrition() {
        System.out.println("Informe o valor do produto:");
        double value = scanner.nextDouble();
        return new Nutrition(value);
    }

    private static Taxes createHealth() {
        System.out.println("Informe o valor do produto:");
        double value = scanner.nextDouble();
        return new Health(value);
    }

    private static Taxes createClothing() {
        System.out.println("Informe o valor do produto:");
        double value = scanner.nextDouble();
        return new Clothing(value);
    }

    private static Taxes createCulture() {
        System.out.println("Informe o valor do produto:");
        double value = scanner.nextDouble();
        return new Culture(value);
    }

}
