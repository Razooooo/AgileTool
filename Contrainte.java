public class Contrainte {
    private static int compteur = 1;
    private int id;
    private String description;
    private EtatContrainte etat;
    private String verifieepar;
    private String dateVerification;
    private String raison;

    public Contrainte(String description) {
        this.id = compteur++;
        this.description = description;
        this.etat = EtatContrainte.A_PRENDRE_EN_COMPTE;
        this.verifieepar = "";
        this.dateVerification = "";
        this.raison = "";
    }

    public int getId() { return id; }
    public String getDescription() { return description; }
    public EtatContrainte getEtat() { return etat; }
    public void setEtat(EtatContrainte etat) { this.etat = etat; }
    public String getVerifieepar() { return verifieepar; }
    public void setVerifieepar(String v) { this.verifieepar = v; }
    public String getDateVerification() { return dateVerification; }
    public void setDateVerification(String d) { this.dateVerification = d; }
    public String getRaison() { return raison; }
    public void setRaison(String r) { this.raison = r; }
    public static void setCompteur(int value) { compteur = value; }

    @Override
    public String toString() {
        String info = "";
        if (etat == EtatContrainte.VERIFIEE) info = verifieepar + " " + dateVerification;
        else if (etat == EtatContrainte.ANNULEE) info = raison;
        if (info.length() > 18) info = info.substring(0, 15) + "...";
        String descDisplay = description.length() > 28 ? description.substring(0, 25) + "..." : description;
        return String.format("| %-4d | %-28s | %-19s | %-18s |",
            id, descDisplay, etat.toString(), info);
    }

    public String toCSV() {
        return id + ";" + description + ";" + etat.name() + ";" + verifieepar + ";" + dateVerification + ";" + raison;
    }

    public static Contrainte fromCSV(String csvLine) {
        String[] parts = csvLine.split(";", -1);
        if (parts.length >= 3) {
            Contrainte c = new Contrainte(parts[1]);
            c.id = Integer.parseInt(parts[0]);
            c.etat = EtatContrainte.fromString(parts[2]);
            c.verifieepar = parts.length > 3 ? parts[3] : "";
            c.dateVerification = parts.length > 4 ? parts[4] : "";
            c.raison = parts.length > 5 ? parts[5] : "";
            return c;
        }
        return null;
    }
}
