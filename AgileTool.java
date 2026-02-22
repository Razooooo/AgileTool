import java.util.List;

public class AgileTool {
    private List<Besoin> besoins;
    private List<Contrainte> contraintes;
    private List<RapportReunion> rapports;
    private DataManager dataManager;
    private UIHandler ui;

    public AgileTool() {
        this.dataManager = new DataManager();
        this.ui = new UIHandler();
        this.besoins = dataManager.loadBesoins();
        this.contraintes = dataManager.loadContraintes();
        this.rapports = dataManager.loadRapports();
    }

    public void run() {
        boolean running = true;
        while (running) {
            ui.clearScreen();
            ui.displayHeader();
            ui.displayMainMenu();
            int choice = ui.readInt("");
            switch (choice) {
                case 1: gestionBesoins(); break;
                case 2: gestionContraintes(); break;
                case 3: gestionRapports(); break;
                case 0:
                    ui.displaySuccess("Au revoir !");
                    running = false;
                    break;
                default:
                    ui.displayError("Choix invalide !");
                    ui.pause();
            }
        }
        ui.close();
    }

    // ==================== BESOINS ====================

    private void gestionBesoins() {
        boolean running = true;
        while (running) {
            ui.clearScreen();
            ui.displayHeader();
            ui.displayBesoinsMenu();
            int choice = ui.readInt("");
            switch (choice) {
                case 1: ajouterBesoin(); break;
                case 2: listerBesoins(); break;
                case 3: modifierEtatBesoin(); break;
                case 0: running = false; break;
                default:
                    ui.displayError("Choix invalide !");
                    ui.pause();
            }
        }
    }

    private void ajouterBesoin() {
        ui.clearScreen();
        ui.displayHeader();
        System.out.println("--- AJOUTER UN BESOIN ---\n");
        String description = ui.readLine("Description du besoin : ");
        if (description.trim().isEmpty()) {
            ui.displayError("La description ne peut pas etre vide !");
            ui.pause();
            return;
        }
        Besoin besoin = new Besoin(description);
        besoins.add(besoin);
        dataManager.saveBesoins(besoins);
        ui.displaySuccess("Besoin ajoute avec succes ! (ID: " + besoin.getId() + ")");
        ui.pause();
    }

    private void listerBesoins() {
        ui.clearScreen();
        ui.displayHeader();
        System.out.println("--- LISTE DES BESOINS ---\n");
        if (besoins.isEmpty()) {
            ui.displayMessage("Aucun besoin enregistre.");
        } else {
            System.out.println("┌──────┬────────────────────────────────┬─────────────────┬─────────┐");
            System.out.println("│  ID  │ Description                    │ Etat            │ Progr.  │");
            System.out.println("├──────┼────────────────────────────────┼─────────────────┼─────────┤");
            for (Besoin b : besoins) System.out.println(b.toString());
            System.out.println("└──────┴────────────────────────────────┴─────────────────┴─────────┘");
        }
        ui.pause();
    }

    private void modifierEtatBesoin() {
        ui.clearScreen();
        ui.displayHeader();
        System.out.println("--- MODIFIER L'ETAT D'UN BESOIN ---\n");
        if (besoins.isEmpty()) {
            ui.displayError("Aucun besoin enregistre !");
            ui.pause();
            return;
        }
        listerBesoins();
        int id = ui.readInt("\nID du besoin a modifier : ");
        Besoin besoin = findBesoinById(id);
        if (besoin == null) {
            ui.displayError("Besoin introuvable !");
            ui.pause();
            return;
        }
        ui.displayEtatBesoinMenu();
        int choixEtat = ui.readInt("");
        switch (choixEtat) {
            case 1:
                besoin.setEtat(EtatBesoin.A_ANALYSER);
                besoin.setTauxProgression(0);
                besoin.setRaison("");
                break;
            case 2:
                besoin.setEtat(EtatBesoin.EN_COURS);
                int taux = ui.readInt("Taux de progression (0-100) : ");
                besoin.setTauxProgression(taux);
                break;
            case 3:
                besoin.setEtat(EtatBesoin.ANNULE);
                String raison = ui.readLine("Raison de l'annulation : ");
                besoin.setRaison(raison);
                break;
            case 4:
                besoin.setEtat(EtatBesoin.TERMINE);
                besoin.setTauxProgression(100);
                break;
            default:
                ui.displayError("Choix invalide !");
                ui.pause();
                return;
        }
        dataManager.saveBesoins(besoins);
        ui.displaySuccess("Etat du besoin mis a jour !");
        ui.pause();
    }

    private Besoin findBesoinById(int id) {
        for (Besoin b : besoins) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    // ==================== CONTRAINTES ====================

    private void gestionContraintes() {
        boolean running = true;
        while (running) {
            ui.clearScreen();
            ui.displayHeader();
            ui.displayContraintesMenu();
            int choice = ui.readInt("");
            switch (choice) {
                case 1: ajouterContrainte(); break;
                case 2: listerContraintes(); break;
                case 3: modifierEtatContrainte(); break;
                case 0: running = false; break;
                default:
                    ui.displayError("Choix invalide !");
                    ui.pause();
            }
        }
    }

    private void ajouterContrainte() {
        ui.clearScreen();
        ui.displayHeader();
        System.out.println("--- AJOUTER UNE CONTRAINTE ---\n");
        String description = ui.readLine("Description de la contrainte : ");
        if (description.trim().isEmpty()) {
            ui.displayError("La description ne peut pas etre vide !");
            ui.pause();
            return;
        }
        Contrainte c = new Contrainte(description);
        contraintes.add(c);
        dataManager.saveContraintes(contraintes);
        ui.displaySuccess("Contrainte ajoutee avec succes ! (ID: " + c.getId() + ")");
        ui.pause();
    }

    private void listerContraintes() {
        ui.clearScreen();
        ui.displayHeader();
        System.out.println("--- LISTE DES CONTRAINTES ---\n");
        if (contraintes.isEmpty()) {
            ui.displayMessage("Aucune contrainte enregistree.");
        } else {
            System.out.println("┌──────┬──────────────────────────────┬─────────────────────┬────────────────────┐");
            System.out.println("│  ID  │ Description                  │ Etat                │ Info               │");
            System.out.println("├──────┼──────────────────────────────┼─────────────────────┼────────────────────┤");
            for (Contrainte c : contraintes) System.out.println(c.toString());
            System.out.println("└──────┴──────────────────────────────┴─────────────────────┴────────────────────┘");
        }
        ui.pause();
    }

    private void modifierEtatContrainte() {
        ui.clearScreen();
        ui.displayHeader();
        System.out.println("--- MODIFIER L'ETAT D'UNE CONTRAINTE ---\n");
        if (contraintes.isEmpty()) {
            ui.displayError("Aucune contrainte enregistree !");
            ui.pause();
            return;
        }
        listerContraintes();
        int id = ui.readInt("\nID de la contrainte a modifier : ");
        Contrainte c = findContrainteById(id);
        if (c == null) {
            ui.displayError("Contrainte introuvable !");
            ui.pause();
            return;
        }
        ui.displayEtatContrainteMenu();
        int choix = ui.readInt("");
        switch (choix) {
            case 1:
                c.setEtat(EtatContrainte.A_PRENDRE_EN_COMPTE);
                c.setVerifieepar("");
                c.setDateVerification("");
                c.setRaison("");
                break;
            case 2:
                c.setEtat(EtatContrainte.A_VERIFIER);
                break;
            case 3:
                c.setEtat(EtatContrainte.VERIFIEE);
                c.setVerifieepar(ui.readLine("Verifiee par : "));
                c.setDateVerification(ui.readLine("Date de verification : "));
                break;
            case 4:
                c.setEtat(EtatContrainte.ANNULEE);
                c.setRaison(ui.readLine("Raison de l'annulation : "));
                break;
            default:
                ui.displayError("Choix invalide !");
                ui.pause();
                return;
        }
        dataManager.saveContraintes(contraintes);
        ui.displaySuccess("Etat de la contrainte mis a jour !");
        ui.pause();
    }

    private Contrainte findContrainteById(int id) {
        for (Contrainte c : contraintes) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    // ==================== RAPPORTS ====================

    private void gestionRapports() {
        boolean running = true;
        while (running) {
            ui.clearScreen();
            ui.displayHeader();
            ui.displayRapportsMenu();
            int choice = ui.readInt("");
            switch (choice) {
                case 1: creerRapport(); break;
                case 2: listerRapports(); break;
                case 3: voirRapport(); break;
                case 0: running = false; break;
                default:
                    ui.displayError("Choix invalide !");
                    ui.pause();
            }
        }
    }

    private void creerRapport() {
        ui.clearScreen();
        ui.displayHeader();
        System.out.println("--- CREER UN RAPPORT DE REUNION ---\n");
        String auteur = ui.readLine("Auteur : ");
        String participants = ui.readLine("Participants (ex: Pierre, Paul, Eric) : ");
        String date = ui.readLine("Date de la reunion (ex: 12/01/2025) : ");

        RapportReunion rapport = new RapportReunion(auteur, participants, date);

        System.out.println("\nAjout des actions (laisser 'Quoi' vide pour terminer) :");
        System.out.println("+----------------------+-----------------+--------------+");
        System.out.println("| QUOI                 | QUI             | QUAND        |");
        System.out.println("+----------------------+-----------------+--------------+");

        while (true) {
            String quoi = ui.readLine("Quoi : ");
            if (quoi.trim().isEmpty()) break;
            String qui = ui.readLine("Qui  : ");
            String quand = ui.readLine("Quand: ");
            rapport.addAction(quoi, qui, quand);
            System.out.println("+----------------------+-----------------+--------------+");
        }

        rapports.add(rapport);
        dataManager.saveRapports(rapports);
        ui.displaySuccess("Rapport cree ! (ID: " + rapport.getId() + ", fichier: rapport_" + rapport.getId() + ".txt)");
        ui.pause();
    }

    private void listerRapports() {
        ui.clearScreen();
        ui.displayHeader();
        System.out.println("--- LISTE DES RAPPORTS ---\n");
        if (rapports.isEmpty()) {
            ui.displayMessage("Aucun rapport enregistre.");
        } else {
            System.out.println("┌──────┬─────────────────────┬──────────────────────────────┬────────────┐");
            System.out.println("│  ID  │ Auteur              │ Participants                 │ Date       │");
            System.out.println("├──────┼─────────────────────┼──────────────────────────────┼────────────┤");
            for (RapportReunion r : rapports) {
                String auteur = r.getAuteur().length() > 19 ? r.getAuteur().substring(0, 16) + "..." : r.getAuteur();
                String parts = r.getParticipants().length() > 28 ? r.getParticipants().substring(0, 25) + "..." : r.getParticipants();
                System.out.printf("| %-4d | %-19s | %-28s | %-10s |%n",
                    r.getId(), auteur, parts, r.getDate());
            }
            System.out.println("└──────┴─────────────────────┴──────────────────────────────┴────────────┘");
        }
        ui.pause();
    }

    private void voirRapport() {
        ui.clearScreen();
        ui.displayHeader();
        System.out.println("--- VOIR UN RAPPORT ---\n");
        if (rapports.isEmpty()) {
            ui.displayError("Aucun rapport enregistre !");
            ui.pause();
            return;
        }
        listerRapports();
        int id = ui.readInt("\nID du rapport a afficher : ");
        RapportReunion rapport = findRapportById(id);
        if (rapport == null) {
            ui.displayError("Rapport introuvable !");
            ui.pause();
            return;
        }
        System.out.println();
        System.out.print(rapport.toTextContent());
        ui.pause();
    }

    private RapportReunion findRapportById(int id) {
        for (RapportReunion r : rapports) {
            if (r.getId() == id) return r;
        }
        return null;
    }

    public static void main(String[] args) {
        AgileTool app = new AgileTool();
        app.run();
    }
}
