import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean x = true;

        while (x) {
            System.out.print("Choisissez l'exercice (0 pour quitter): ");
            int n = Integer.parseInt(sc.nextLine());

            switch (n) {
                case 0 -> {
                    x = false;
                    System.out.println("Au revoir!");
                }
                case 1 -> exercice1();
                case 2 -> exercice2(sc);
                case 3 -> exercice3();
                case 4 -> exercice4();
                case 5 -> exercice5();
                case 6 -> exercice6();
                case 7 -> exercice7();
                case 8 -> exercice8();
                case 9 -> exercice9();
                case 10 -> exercice10();
                default -> System.out.println("Pas d'exercice correspondant!");
            }
        }
    }

    public static void exercice1() {
        System.out.println("Bonjour l'atelier !");
    }

    public static void exercice2(Scanner sc) {
        System.out.print("Pression (bar): ");
        double p = Double.parseDouble(sc.nextLine());
        double b = p * 14.5038;
        System.out.printf("%.2fbar = %.2fpsi\n", p, b);

        System.out.print("Température (°C): ");
        double t = Double.parseDouble(sc.nextLine());
        double f = t * 9.0 / 5.0 + 32;
        double k = t + 273.15;
        System.out.printf("%.2f°C = %.2f°F = %.2fK\n", t, f, k);
    }

    public static void exercice3() {
        System.out.println("Bonjour l'atelier !");
    }

    public static void exercice4() {
        System.out.println("Bonjour l'atelier !");
    }

    public static void exercice5() {
        System.out.println("Bonjour l'atelier !");
    }

    public static void exercice6() {
        System.out.println("Bonjour l'atelier !");
    }

    public static void exercice7() {
        System.out.println("Bonjour l'atelier !");
    }

    public static void exercice8() {
        System.out.println("Bonjour l'atelier !");
    }

    public static void exercice9() {
        System.out.println("Bonjour l'atelier !");
    }

    public static void exercice10() {
        System.out.println("Bonjour l'atelier !");
    }
}
