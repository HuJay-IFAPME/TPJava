public class Lettre {
    private char caractere, lettreRepresentee;
    private int valeur;
    private boolean joker;

    public Lettre(char caractere, char lettreRepresentee, int valeur, boolean joker) {
        this.caractere = caractere;
        this.lettreRepresentee = lettreRepresentee;
        this.valeur = valeur;
        this.joker = joker;
    }

    public Lettre(char caractere){
        this.caractere = caractere;
    }

    public Lettre(int valeur, char caractere) {
        this.caractere = caractere;
        this.valeur = valeur;
    }

    public char getCaractere() {
        return caractere;
    }

    public int getValeur() {
        return valeur;
    }

    public boolean estJoker(){
        return joker;
    }

    public char getLettreRepresentee() {
        return lettreRepresentee;
    }
}
