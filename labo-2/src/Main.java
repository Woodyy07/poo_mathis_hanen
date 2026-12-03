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
                case 3 -> exercice3(sc);
                case 4 -> exercice4(sc);
                case 5 -> exercice5(sc);
                case 6 -> exercice6();
                case 7 -> exercice7();
                case 8 -> exercice8();
                case 9 -> exercice9();
                case 10 -> exercice10();
                default -> System.out.println("Pas d'exercice correspondant!");
            }
        }
    }

    private static void exercice1() {
        System.out.println("Bonjour l'atelier !");
    }

    private static void exercice2(Scanner sc) {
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

    private static void exercice3(Scanner sc) {
        System.out.print("Pièces: ");
        int p = Integer.parseInt(sc.nextLine());
        System.out.print("Durée (min): ");
        int d = Integer.parseInt(sc.nextLine());

        double h = d / 60.0;
        double s = p / h;
        int c = p / 24;
        int r = p % 24;

        System.out.printf("%.2f pièces/h\n", s);
        System.out.printf("%d caisses pleines, %d pièces restantes\n", c, r);
    }

    private static void exercice4(Scanner sc) {
        final int c = 50;
        final double t = 0.05;
        System.out.print("Cote mesurée: ");
        double m = Double.parseDouble(sc.nextLine());
        double e = m - c;

        if (m <= c + t && m >= c - t) {
            System.out.printf("CONFORME (écart: %.2fmm)\n", e);
        } else if (e < 0) {
            System.out.printf("TROP COURT (écart: %.2fmm)\n", e);
        } else if (e > 0) {
            System.out.printf("TROP LONG (écart: %.2fmm)\n", e);
        }
    }

    private static void exercice5(Scanner sc) {
        boolean running= true;
        boolean s = false;
        System.out.println("1. Démarrer 2. Arrêter 3. État 0. Quitter");

        while (running) {
            System.out.print("Choix: ");
            int n = Integer.parseInt(sc.nextLine());

            switch (n) {
                case 0 -> running = false;
                case 1 -> {
                    s = true;
                    System.out.println("Machine démarrée");
                }
                case 2 -> {
                    s = false;
                    System.out.println("Machine arrêtée");
                }
                case 3 -> {
                    if (s) {
                        System.out.println("Machine en marche");
                    } else {
                        System.out.println("Machine à l'arrêt");
                    }
                }
            }
        }
    }

    private static void exercice6() {
        System.out.println("Bonjour l'atelier !");
    }

    private static void exercice7() {
        System.out.println("Bonjour l'atelier !");
    }

    private static void exercice8() {
        System.out.println("Bonjour l'atelier !");
    }

    private static void exercice9() {
        System.out.println("Bonjour l'atelier !");
    }

    private static void exercice10() {
        System.out.println("Bonjour l'atelier !");
    }
}
