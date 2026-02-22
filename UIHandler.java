import java.util.Scanner;

public class UIHandler {
    private Scanner scanner;

    public UIHandler() {
        this.scanner = new Scanner(System.in);
    }

    public void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        for (int i = 0; i < 50; i++) System.out.println();
    }

    public void displayHeader() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                              AGILE TOOL                                    ║");
        System.out.println("║                    Gestion de Projets Informatiques                        ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    public void displayMainMenu() {
        System.out.println("┌────────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│                            MENU PRINCIPAL                                  │");
        System.out.println("├────────────────────────────────────────────────────────────────────────────┤");
        System.out.println("│  1. Gestion des Besoins (Specifications)                                  │");
        System.out.println("│  2. Gestion des Contraintes                                                │");
        System.out.println("│  3. Rapports de Reunion                                                    │");
        System.out.println("│  0. Quitter                                                                │");
        System.out.println("└────────────────────────────────────────────────────────────────────────────┘");
        System.out.print("\nVotre choix : ");
    }

    public void displayBesoinsMenu() {
        System.out.println("┌────────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│                       GESTION DES BESOINS                                  │");
        System.out.println("├────────────────────────────────────────────────────────────────────────────┤");
        System.out.println("│  1. Ajouter un besoin                                                      │");
        System.out.println("│  2. Lister tous les besoins                                               │");
        System.out.println("│  3. Modifier l'etat d'un besoin                                           │");
        System.out.println("│  0. Retour au menu principal                                               │");
        System.out.println("└────────────────────────────────────────────────────────────────────────────┘");
        System.out.print("\nVotre choix : ");
    }

    public void displayEtatBesoinMenu() {
        System.out.println("\n┌────────────────────────────────────────┐");
        System.out.println("│      SELECTION DE L'ETAT               │");
        System.out.println("├────────────────────────────────────────┤");
        System.out.println("│  1. A analyser                         │");
        System.out.println("│  2. En cours                           │");
        System.out.println("│  3. Annule                             │");
        System.out.println("│  4. Termine                            │");
        System.out.println("└────────────────────────────────────────┘");
        System.out.print("\nVotre choix : ");
    }

    public void displayContraintesMenu() {
        System.out.println("┌────────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│                      GESTION DES CONTRAINTES                               │");
        System.out.println("├────────────────────────────────────────────────────────────────────────────┤");
        System.out.println("│  1. Ajouter une contrainte                                                 │");
        System.out.println("│  2. Lister toutes les contraintes                                         │");
        System.out.println("│  3. Modifier l'etat d'une contrainte                                      │");
        System.out.println("│  0. Retour au menu principal                                               │");
        System.out.println("└────────────────────────────────────────────────────────────────────────────┘");
        System.out.print("\nVotre choix : ");
    }

    public void displayEtatContrainteMenu() {
        System.out.println("\n┌────────────────────────────────────────────┐");
        System.out.println("│         SELECTION DE L'ETAT                │");
        System.out.println("├────────────────────────────────────────────┤");
        System.out.println("│  1. A prendre en compte                    │");
        System.out.println("│  2. Prise en compte a verifier             │");
        System.out.println("│  3. Verifiee                               │");
        System.out.println("│  4. Annulee                                │");
        System.out.println("└────────────────────────────────────────────┘");
        System.out.print("\nVotre choix : ");
    }

    public void displayRapportsMenu() {
        System.out.println("┌────────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│                     RAPPORTS DE REUNION                                    │");
        System.out.println("├────────────────────────────────────────────────────────────────────────────┤");
        System.out.println("│  1. Creer un rapport                                                       │");
        System.out.println("│  2. Lister les rapports                                                    │");
        System.out.println("│  3. Voir un rapport                                                        │");
        System.out.println("│  0. Retour au menu principal                                               │");
        System.out.println("└────────────────────────────────────────────────────────────────────────────┘");
        System.out.print("\nVotre choix : ");
    }

    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide.");
            }
        }
    }

    public void displayMessage(String message) {
        System.out.println("\n" + message);
    }

    public void displayError(String message) {
        System.out.println("\nERREUR: " + message);
    }

    public void displaySuccess(String message) {
        System.out.println("\n" + message);
    }

    public void pause() {
        System.out.print("\nAppuyez sur Entree pour continuer...");
        scanner.nextLine();
    }

    public void close() {
        scanner.close();
    }
}
