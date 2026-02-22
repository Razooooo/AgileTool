public enum EtatBesoin {
    A_ANALYSER,
    EN_COURS,
    ANNULE,
    TERMINE;

    @Override
    public String toString() {
        switch(this) {
            case A_ANALYSER: return "A analyser";
            case EN_COURS: return "En cours";
            case ANNULE: return "Annule";
            case TERMINE: return "Termine";
            default: return super.toString();
        }
    }

    public static EtatBesoin fromString(String str) {
        for (EtatBesoin etat : EtatBesoin.values()) {
            if (etat.name().equals(str)) return etat;
        }
        return A_ANALYSER;
    }
}
