import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    /**
     * Affiche le menu en boucle et exécute l'exercice choisi, jusqu'à la saisie de 0.
     *
     * @param args arguments de main() (non utilisés)
     */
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
                case 7 -> exercice7(sc);
                case 8 -> exercice8(sc);
                case 9 -> exercice9();
                case 10 -> exercice10();
                default -> System.out.println("Pas d'exercice correspondant!");
            }
        }
    }

    /**
     * Exercice 1 : affiche un message de bienvenue.
     */
    private static void exercice1() {
        System.out.println("Bonjour l'atelier !");
    }

    /**
     * Exercice 2 : convertit une pression (bar vers psi) puis une température
     * (°C vers °F et K).
     *
     * @param sc scanner utilisé pour lire les saisies
     */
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

    /**
     * Exercice 3 : calcule la cadence horaire et la répartition des pièces
     * en caisses de 24.
     *
     * @param sc scanner utilisé pour lire les saisies
     */
    private static void exercice3(Scanner sc) {
        System.out.print("Pièces: ");
        int p = Integer.parseInt(sc.nextLine());
        System.out.print("Durée (min): ");
        int d = Integer.parseInt(sc.nextLine());
        if (d == 0) System.out.println("La durée ne peut pas valoir 0 !");

        double h = d / 60.0;
        double s = p / h;
        int c = p / 24;
        int r = p % 24;

        System.out.printf("%.2f pièces/h\n", s);
        System.out.printf("%d caisses pleines, %d pièces restantes\n", c, r);
    }

    /**
     * Exercice 4 : contrôle une cote mesurée par rapport à une cote nominale de
     * 50 mm avec une tolérance de ± 0,05 mm.
     *
     * @param sc scanner utilisé pour lire la mesure
     */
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

    /**
     * Exercice 5 : simule la commande d'une machine (démarrer, arrêter, état)
     * à l'aide d'un sous-menu.
     *
     * @param sc scanner utilisé pour lire les choix
     */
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
                default -> System.out.println("Commande inconnue !");
            }
        }
    }

    /**
     * Exercice 6 : affiche le minimum, le maximum, la moyenne, le nombre de mesures
     * d'au moins 85 °C et la liste triée d'une série de températures fixes.
     */
    private static void exercice6() {
        final double[] values = {72.1, 75.4, 81.0, 79.8, 91.2, 88.5, 76.0, 74.3};
        double[] sorted = Arrays.stream(values).sorted().toArray();
        
        double min = sorted[0];
        double max = sorted[7];
        double mean = Arrays.stream(sorted).average().orElse(0.0);
        int n = (int) Arrays.stream(sorted).filter(v -> v >= 85.0).count();
        String s = Arrays.toString(sorted);
        
        System.out.printf("Min : %.1f Max : %.1f Moyenne : %.2f\n%d mesure(s) au-dessus de 85°C\n%s\n", min, max, mean, n, s);
    }

    /**
     * Exercice 7 : saisit des références jusqu'à une ligne vide, ignore les doublons,
     * puis affiche la liste obtenue.
     *
     * @param sc scanner utilisé pour lire les références
     */
    private static void exercice7(Scanner sc) {
        List<String> refs = new ArrayList<>();
        System.out.print("Référence : ");
        String ref = sc.nextLine();

        if (ref.isEmpty()) System.out.println("Aucune référence!");
        
        while (!ref.isEmpty()) {
            if (refs.contains(ref)) {
                System.out.println("Déjà présente");
            } else {
                refs.add(ref);
            }
            System.out.print("Référence : ");
            ref = sc.nextLine();
        }
        int n = refs.size();
        System.out.printf("%d référence(s) :\n", n);
        for (int i = 0; i < n; i++) {
            System.out.printf("  - %s\n", refs.get(i));
        }
    }

    /**
     * Recherche la position d'une référence dans une liste.
     *
     * @param refs liste des références
     * @param ref référence recherchée
     * @return l'indice de la première occurrence, ou -1 si la référence est absente
     */
    private static int indexDe(List<String> refs, String ref) {
        // inutile mais demandé donc bon
        return refs.indexOf(ref);
    }

    /**
     * Retourne les références qui contiennent un texte donné, sans tenir compte
     * de la casse.
     *
     * @param refs liste des références à filtrer
     * @param morceau texte recherché
     * @return une nouvelle liste des références correspondantes (éventuellement vide)
     */
    private static List<String> contenant(List<String> refs, String morceau) {
        String m = morceau.toLowerCase();
        // j'imagine qu'on peut pas utiliser stream() ou toutes les méthodes de List donc on va faire une autre version
        // return refs.stream().filter(ref -> ref.toLowerCase().contains(m)).toList();
        List<String> resultat = new ArrayList<>();
        for (String ref : refs) {
            if (ref.toLowerCase().contains(m)) {
                resultat.add(ref);
            }
        }
        return resultat;
    }

    /**
     * Exercice 8 : recherche des références dans un catalogue fixe jusqu'à la saisie
     * d'une ligne vide.
     *
     * @param sc scanner utilisé pour lire les recherches
     */
    private static void exercice8(Scanner sc) {
        List<String> refs = List.of("VIS-M6-120", "ecrou-M6", "VIS-M8-040", "Rondelle-M6", "boulon-M10", "VIS-M10-200");

        System.out.print("Recherche (<Enter> pour quitter) : ");
        String ref = sc.nextLine();

        while (!ref.isEmpty()) {
            System.out.println(contenant(refs, ref));
            System.out.print("Recherche (<Enter> pour quitter) : ");
            ref = sc.nextLine();
        }
    }

    /**
     * Exercice 9 : teste les méthodes de {@link Calculs} sur trois jeux de valeurs,
     * dont des cas avec une durée ou une production nulle.
     */
    private static void exercice9() {
        int pieces, minutes, produites, rebuts;
        double cote, nominal, tol;

        pieces = 120; minutes = 60;
        produites = 200; rebuts = 8;
        cote = 50.02; nominal = 50.0; tol = 0.05;
        System.out.printf("Pièces : %d, minutes : %d\n", pieces, minutes);
        System.out.printf("Produites : %d, rebuts : %d\n", produites, rebuts);
        System.out.printf("Cote : %.2f, nominal : %.1f, tolérance : %.2f\n", cote, nominal, tol);
        System.out.printf("Cadence : %.1f p/h\n", Calculs.cadenceHoraire(pieces, minutes));
        System.out.printf("Taux de rebut : %.1f %%\n", Calculs.tauxRebut(produites, rebuts));
        System.out.printf("%.2f dans la tolérance : %b\n\n", cote, Calculs.dansTolerance(cote, nominal, tol));

        pieces = 50; minutes = 30;
        produites = 1000; rebuts = 0;
        cote = 49.90; nominal = 50.0; tol = 0.05;
        System.out.printf("Pièces : %d, minutes : %d\n", pieces, minutes);
        System.out.printf("Produites : %d, rebuts : %d\n", produites, rebuts);
        System.out.printf("Cote : %.2f, nominal : %.1f, tolérance : %.2f\n", cote, nominal, tol);
        System.out.printf("Cadence : %.1f p/h\n", Calculs.cadenceHoraire(pieces, minutes));
        System.out.printf("Taux de rebut : %.1f %%\n", Calculs.tauxRebut(produites, rebuts));
        System.out.printf("%.2f dans la tolérance : %b\n\n", cote, Calculs.dansTolerance(cote, nominal, tol));

        pieces = 10; minutes = 0;
        produites = 0; rebuts = 0;
        cote = 50.10; nominal = 50.0; tol = 0.05;
        System.out.printf("Pièces : %d, minutes : %d\n", pieces, minutes);
        System.out.printf("Produites : %d, rebuts : %d\n", produites, rebuts);
        System.out.printf("Cote : %.2f, nominal : %.1f, tolérance : %.2f\n", cote, nominal, tol);
        System.out.printf("Cadence : %.1f p/h\n", Calculs.cadenceHoraire(pieces, minutes));
        System.out.printf("Taux de rebut : %.1f %%\n", Calculs.tauxRebut(produites, rebuts));
        System.out.printf("%.2f dans la tolérance : %b\n\n", cote, Calculs.dansTolerance(cote, nominal, tol));
    }

    private static void exercice10() {
        System.out.println("Bonjour l'atelier !");
    }
}

/**
 * Calculs utilitaires de production et de contrôle qualité.
 */
class Calculs {
    /**
     * Calcule la cadence de production.
     *
     * @param pieces nombre de pièces produites
     * @param minutes durée de production en minutes
     * @return la cadence en pièces par heure, ou 0 si la durée est nulle
     */
    public static double cadenceHoraire(int pieces, int minutes) {
        if (minutes == 0) return 0;
        return (double) pieces / minutes * 60.0;
    }

    /**
     * Calcule le taux de rebut.
     *
     * @param produites nombre de pièces produites
     * @param rebuts nombre de pièces rebutées
     * @return le taux de rebut en pourcentage, ou 0 si rien n'a été produit
     */
    public static double tauxRebut(int produites, int rebuts) {
        if (produites == 0) return 0;
        return (double) rebuts / produites * 100.0;
    }

    /**
     * Indique si une cote respecte la tolérance, bornes incluses.
     *
     * @param cote valeur mesurée
     * @param nominal valeur visée
     * @param tol écart maximal autorisé de part et d'autre
     * @return true si la cote est dans l'intervalle, false sinon
     */
    public static boolean dansTolerance(double cote, double nominal, double tol) {
        return cote <= nominal + tol && cote >= nominal - tol;
    }
}
