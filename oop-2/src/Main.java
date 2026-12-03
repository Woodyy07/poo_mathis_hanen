import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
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

                if (note <= 100 && note >= 80) {
                    System.out.println("Très Bien");
                } else if (note < 80 && note >= 60) {
                    System.out.println("Bien");
                } else if (note < 60 && note >= 50) {
                    System.out.println("Passable");
                } else if (note < 50 && note >= 0) {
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
