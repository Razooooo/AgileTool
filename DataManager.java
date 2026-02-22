import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static final String BESOINS_FILE = "besoins.csv";
    private static final String CONTRAINTES_FILE = "contraintes.csv";
    private static final String RAPPORTS_FILE = "rapports.csv";

    // --- Besoins ---
    public void saveBesoins(List<Besoin> besoins) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(BESOINS_FILE))) {
            for (Besoin b : besoins) writer.println(b.toCSV());
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde besoins: " + e.getMessage());
        }
    }

    public List<Besoin> loadBesoins() {
        List<Besoin> list = new ArrayList<>();
        File file = new File(BESOINS_FILE);
        if (!file.exists()) return list;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int maxId = 0;
            while ((line = reader.readLine()) != null) {
                Besoin b = Besoin.fromCSV(line);
                if (b != null) {
                    list.add(b);
                    if (b.getId() > maxId) maxId = b.getId();
                }
            }
            Besoin.setCompteur(maxId + 1);
        } catch (IOException e) {
            System.err.println("Erreur chargement besoins: " + e.getMessage());
        }
        return list;
    }

    // --- Contraintes ---
    public void saveContraintes(List<Contrainte> contraintes) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CONTRAINTES_FILE))) {
            for (Contrainte c : contraintes) writer.println(c.toCSV());
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde contraintes: " + e.getMessage());
        }
    }

    public List<Contrainte> loadContraintes() {
        List<Contrainte> list = new ArrayList<>();
        File file = new File(CONTRAINTES_FILE);
        if (!file.exists()) return list;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int maxId = 0;
            while ((line = reader.readLine()) != null) {
                Contrainte c = Contrainte.fromCSV(line);
                if (c != null) {
                    list.add(c);
                    if (c.getId() > maxId) maxId = c.getId();
                }
            }
            Contrainte.setCompteur(maxId + 1);
        } catch (IOException e) {
            System.err.println("Erreur chargement contraintes: " + e.getMessage());
        }
        return list;
    }

    // --- Rapports ---
    public void saveRapports(List<RapportReunion> rapports) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(RAPPORTS_FILE))) {
            for (RapportReunion r : rapports) writer.println(r.toCSV());
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde rapports: " + e.getMessage());
        }
        for (RapportReunion r : rapports) writeRapportTxt(r);
    }

    private void writeRapportTxt(RapportReunion r) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("rapport_" + r.getId() + ".txt"))) {
            writer.print(r.toTextContent());
        } catch (IOException e) {
            System.err.println("Erreur ecriture fichier rapport: " + e.getMessage());
        }
    }

    public List<RapportReunion> loadRapports() {
        List<RapportReunion> list = new ArrayList<>();
        File file = new File(RAPPORTS_FILE);
        if (!file.exists()) return list;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int maxId = 0;
            while ((line = reader.readLine()) != null) {
                RapportReunion r = RapportReunion.fromCSV(line);
                if (r != null) {
                    list.add(r);
                    if (r.getId() > maxId) maxId = r.getId();
                }
            }
            RapportReunion.setCompteur(maxId + 1);
        } catch (IOException e) {
            System.err.println("Erreur chargement rapports: " + e.getMessage());
        }
        return list;
    }
}
