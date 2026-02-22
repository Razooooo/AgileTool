public enum EtatContrainte {
    A_PRENDRE_EN_COMPTE,
    A_VERIFIER,
    VERIFIEE,
    ANNULEE;

    @Override
    public String toString() {
        switch(this) {
            case A_PRENDRE_EN_COMPTE: return "A prendre en compte";
            case A_VERIFIER: return "A verifier";
            case VERIFIEE: return "Verifiee";
            case ANNULEE: return "Annulee";
            default: return super.toString();
        }
    }

    public static EtatContrainte fromString(String str) {
        for (EtatContrainte e : EtatContrainte.values()) {
            if (e.name().equals(str)) return e;
        }
        return A_PRENDRE_EN_COMPTE;
    }
}
