import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean x = true;

        while (x) {
            System.out.print("Choisissez l'exercice (0 pour quitter): ");
            int n = Integer.parseInt(sc.nextLine());

            if (n==0) {
                x = false;
                System.out.println("Au revoir!");
            } else if (n==1) {
                exercice1(sc);
            } else {
                System.out.println("Pas d'exercice correspondant!");
            }
        }
    }

    public static void exercice1(Scanner sc) {
        boolean running = true;

        while (running) {
            System.out.print("Votre choix (1/2/3): ");
            int n = Integer.parseInt(sc.nextLine());

            if (n == 1) {
                for (int i = 0; i <= 100; i += 2) {
                    System.out.println(i);
                }
            } else if (n == 2) {
                System.out.print("Votre note: ");
                double note = Double.parseDouble(sc.nextLine());

                if (note <= 100.0 && note >= 80.0) {
                    System.out.println("Très Bien");
                } else if (note < 80.0 && note >= 60.0) {
                    System.out.println("Bien");
                } else if (note < 60.0 && note >= 50.0) {
                    System.out.println("Passable");
                } else if (note < 50.0 && note >= 0) {
                    System.out.println("Echec");
                } else {
                    System.out.println("Choisissez une note entre 0 et 100!");
                }
            } else if (n==3) {
                running = false;
            } else {
                System.out.println("Veuillez choisir un nombre parmis [1/2/3]!");
            }
        }
    }
}
