public class Main {
    public static void main(String[] args) {

        Client c1 = new Client("Jean");
        Client c2 = new Client("Poule");
        Client c3 = new Client("Sartre");


        Document d1 = new Livre("Harry Potter", 1, 312);
        Document d2 = new DVD("Star Wars", 2, 95);
        Document d3 = new Livre("Le Seigneur des anneaux", 1, 312);
        Document d4 = new DVD("Jaw", 2, 95);
        Document d5 = new Livre("Red Rising", 1, 312);
        Document d6 = new DVD("Gladiator", 2, 95);
        System.out.println(Document.compteur);

        try {
            c1.ajoutEmprunt(d1);
            c1.ajoutEmprunt(d2);
            c1.ajoutEmprunt(d3);
            c1.ajoutEmprunt(d4);
            c1.ajoutEmprunt(d5);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Erreur ajout");
        }

        System.out.println(c1.toString());

    }
}
