public class DVD extends Document{
    protected int duree;


    public DVD(int numDoc, String titre, int genre, int duree) {
        super(numDoc, titre, genre);
        this.duree = duree;
    }

    @Override
    public String toString() {
        return super.toString()+"\n Durée: "+duree;
    }
}
