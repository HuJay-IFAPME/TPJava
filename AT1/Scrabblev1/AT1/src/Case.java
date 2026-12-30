import Exceptions.CaseOccupeeException;

public class Case {
    private Lettre lettre;
    private int poids;

    public Case(Lettre lettre, int poids) {
        this.poids = poids;
        this.lettre = lettre;
    }

    public Case() {
        this.lettre = null;
    }

    public Lettre getLettre() {
        return lettre;
    }

    public boolean estOccupee(){
        return lettre != null;
    }

    public void placerLettre(Lettre l) throws CaseOccupeeException {
        if(estOccupee()){
            throw new CaseOccupeeException("Case occupée");
        }
        lettre = l;
    }

    public void retirerLettre(){
        lettre = null;
    }

    @Override
    public String toString() {
        return "Case{" +
                "lettre=" + lettre +
                ", poids=" + poids +
                '}';
    }
}
