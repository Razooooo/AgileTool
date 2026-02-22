import java.util.ArrayList;
import java.util.List;

public class RapportReunion {
    private static int compteur = 1;
    private int id;
    private String auteur;
    private String participants;
    private String date;
    private List<ActionItem> actions;

    public RapportReunion(String auteur, String participants, String date) {
        this.id = compteur++;
        this.auteur = auteur;
        this.participants = participants;
        this.date = date;
        this.actions = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getAuteur() { return auteur; }
    public String getParticipants() { return participants; }
    public String getDate() { return date; }
    public List<ActionItem> getActions() { return actions; }
    public static void setCompteur(int value) { compteur = value; }

    public void addAction(String quoi, String qui, String quand) {
        actions.add(new ActionItem(quoi, qui, quand));
    }

    public String toCSV() {
        StringBuilder sb = new StringBuilder();
        sb.append(id).append(";").append(auteur).append(";")
          .append(participants).append(";").append(date).append(";");
        for (int i = 0; i < actions.size(); i++) {
            if (i > 0) sb.append("~");
            sb.append(actions.get(i).toSerialised());
        }
        return sb.toString();
    }

    public static RapportReunion fromCSV(String line) {
        String[] parts = line.split(";", -1);
        if (parts.length >= 4) {
            RapportReunion r = new RapportReunion(parts[1], parts[2], parts[3]);
            r.id = Integer.parseInt(parts[0]);
            if (parts.length > 4 && !parts[4].isEmpty()) {
                for (String ap : parts[4].split("~")) {
                    ActionItem item = ActionItem.fromSerialised(ap);
                    if (item != null) r.actions.add(item);
                }
            }
            return r;
        }
        return null;
    }

    public String toTextContent() {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("        RAPPORT DE REUNION\n");
        sb.append("========================================\n\n");
        sb.append("AUTEUR       : ").append(auteur).append("\n");
        sb.append("DATE         : ").append(date).append("\n");
        sb.append("PARTICIPANTS : ").append(participants).append("\n\n");
        sb.append("+----------------------+-----------------+--------------+\n");
        sb.append("| QUOI                 | QUI             | QUAND        |\n");
        sb.append("+----------------------+-----------------+--------------+\n");
        for (ActionItem item : actions) {
            sb.append(item.toString()).append("\n");
        }
        sb.append("+----------------------+-----------------+--------------+\n");
        return sb.toString();
    }
}
