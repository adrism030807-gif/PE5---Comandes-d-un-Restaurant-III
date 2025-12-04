import java.util.Scanner;

public class Tiquet {

    // VARIABLES GLOBALS
    static String client = "";        // Si està buit = no hi ha comanda
    static String comanda = "";       // S'anirà afegint tot en un sol String
    static double totalSenseIVA = 0;
    static double iva = 0;
    static double totalAmbIVA = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcio = 0;
        boolean sortir = false;   // Variable per controlar quan sortim del menú

        // Bucle del menú principal
        while (!sortir) {

            mostrarMenu();

            try {
                System.out.print("> Tria una opció: ");
                opcio = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Entrada no vàlida. Has d'introduir un número.");
                opcio = 0; 
            }

            switch (opcio) {
                case 1:
                    crearNovaComanda(sc);
                    break;

                case 2:
                    actualitzarComanda(sc);
                    break;

                case 3:
                    visualitzarTiquet();
                    break;

                case 4:
                    System.out.println("______________________________________");
                    System.out.println("========== FINS LA PROPERA! ==========");
                    sortir = true;   // SORTIM DEL BUCLE
                    break;

                default:
                    System.out.println("Opció no vàlida.");
            }
        }

        sc.close();
    }

    // ------------------------------------------------------

    static void mostrarMenu() { //Metode
        System.out.println("______________________________________");
        System.out.println("===== GESTIÓ COMANDES RESTAURANT =====");
        System.out.println("______________________________________");
        System.out.println("1. Crear nova comanda");
        System.out.println("2. Actualitzar comanda anterior");
        System.out.println("3. Visualitzar últim tiquet");
        System.out.println("4. Sortir");
    }

    // ------------------------------------------------------

    static void crearNovaComanda(Scanner sc) {

        client = "";
        comanda = "";
        totalSenseIVA = 0;

        System.out.println("______________________________________");
        System.out.println("============  NOVA COMANDA ===========");
        System.out.println("______________________________________");

        System.out.print("> Introdueix el nom del client: ");
        client = sc.nextLine();

        afegirProductes(sc);
        calcularTotals();

        System.out.println("S’està generant el tiquet…");
        mostrarTiquet("============== TIQUET ==============");

        System.out.println("Comanda enregistrada correctament.");
    }

    // ------------------------------------------------------

    static void actualitzarComanda(Scanner sc) {
        if (client.equals("")) {
            System.out.println(" No hi ha cap comanda enregistrada.");
            return;
        }

        System.out.println("> Afegirem productes nous a la comanda...");
        afegirProductes(sc);
        calcularTotals();

        System.out.println("S'està actualitzant la comanda…");
        mostrarTiquet("========= TIQUET ACTUALITZAT =========");

        System.out.println("Comanda actualitzada correctament.");
    }

    // ------------------------------------------------------

    static void afegirProductes(Scanner sc) {
        String resposta;

        do {
            try {
                System.out.print("> Introdueix el producte: ");
                String producte = sc.nextLine();

                System.out.print("> Preu unitari (€): ");
                double preu = Double.parseDouble(sc.nextLine());

                System.out.print("> Quantitat: ");
                int quantitat = Integer.parseInt(sc.nextLine());

                double subtotal = preu * quantitat;
                totalSenseIVA += subtotal;

                // Afegim al gran String
                comanda += String.format("%-15s %-10d %-12.2f %-10.2f\n",
                        producte, quantitat, preu, subtotal);

                System.out.print("> Vols afegir un altre producte? (s/n): ");
                resposta = sc.nextLine();

            } catch (Exception e) {
                System.out.println(" Error en les dades. Torna-ho a intentar.");
                resposta = "s"; // per repetir
            }

        } while (resposta.equalsIgnoreCase("s"));
    }

    // ------------------------------------------------------

    static void visualitzarTiquet() {
        if (client.equals("")) {
            System.out.println("No hi ha cap comanda enregistrada.");
            return;
        }

        mostrarTiquet("============= ÚLTIM TIQUET ===========");
    }

    // ------------------------------------------------------

    static void calcularTotals() {
        iva = totalSenseIVA * 0.10;
        totalAmbIVA = totalSenseIVA + iva;
    }

    // ------------------------------------------------------

    static void mostrarTiquet(String tittle) {
        System.out.println("______________________________________");
        System.out.println(tittle);
        System.out.println("______________________________________");

        System.out.println("Client: " + client + "\n");
        System.out.println("Producte        Quantitat   Preu unit.   Subtotal");
        System.out.println("--------------------------------------------------");

        System.out.print(comanda);

        System.out.println("--------------------------------------------------");
        System.out.printf("Total sense IVA:%28.2f €\n", totalSenseIVA);
        System.out.printf("IVA (10%%):%35.2f €\n", iva);
        System.out.printf("TOTAL A PAGAR:%30.2f €\n", totalAmbIVA);
        System.out.println("==================================================\n");
    }
}

