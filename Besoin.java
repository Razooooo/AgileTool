public class Besoin {
    private static int compteur = 1;
    private int id;
    private String description;
    private EtatBesoin etat;
    private int tauxProgression;
    private String raison;

    public Besoin(String description) {
        this.id = compteur++;
        this.description = description;
        this.etat = EtatBesoin.A_ANALYSER;
        this.tauxProgression = 0;
        this.raison = "";
    }

    public int getId() { return id; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public EtatBesoin getEtat() { return etat; }
    public void setEtat(EtatBesoin etat) { this.etat = etat; }
    public int getTauxProgression() { return tauxProgression; }
    public void setTauxProgression(int taux) {
        if (taux >= 0 && taux <= 100) this.tauxProgression = taux;
    }
    public String getRaison() { return raison; }
    public void setRaison(String raison) { this.raison = raison; }
    public static void setCompteur(int value) { compteur = value; }

    @Override
    public String toString() {
        String descDisplay = description.length() > 30 ? description.substring(0, 27) + "..." : description;
        String etatDisplay = etat.toString();
        if (etat == EtatBesoin.ANNULE && !raison.isEmpty()) {
            String full = etat.toString() + " [" + raison + "]";
            etatDisplay = full.length() > 15 ? full.substring(0, 12) + "..." : full;
        }
        return String.format("| %-4d | %-30s | %-15s | %3d%% |",
            id, descDisplay, etatDisplay, tauxProgression);
    }

    public String toCSV() {
        return id + ";" + description + ";" + etat.name() + ";" + tauxProgression + ";" + raison;
    }

    public static Besoin fromCSV(String csvLine) {
        String[] parts = csvLine.split(";", -1);
        if (parts.length >= 4) {
            Besoin besoin = new Besoin(parts[1]);
            besoin.id = Integer.parseInt(parts[0]);
            besoin.etat = EtatBesoin.fromString(parts[2]);
            besoin.tauxProgression = Integer.parseInt(parts[3]);
            besoin.raison = parts.length > 4 ? parts[4] : "";
            return besoin;
        }
        return null;
    }
}
