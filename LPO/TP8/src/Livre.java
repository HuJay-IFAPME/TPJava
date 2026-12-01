public class Livre extends Document{

    protected int nbPages;

    public Livre(int numDoc, String titre, int genre, int nbPages) {
        super(numDoc, titre, genre);
        this.nbPages = nbPages;
    }

    @Override
    public String toString() {
        return super.toString()+"\n Pages: "+nbPages;
    }
}
