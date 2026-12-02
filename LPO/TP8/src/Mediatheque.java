import java.util.*;

public class Mediatheque {
    protected ArrayList<Client> clients;
    private static int tabGenre[] = new int[10];

    public void ajoutClient(String nom){
        Client c = new Client(nom);
        clients.add(c);
    }

    public void ajoutEmprunt(String nomClient, int numDoc){
        for (int i = 0; i < clients.size(); i++) {
            Client c = clients.get(i);
            if (c.getNom().equals(nomClient)) {
                c.ajoutEmprunt(numDoc);
                break;
            }
        }
//        Document d =
//        int genre = d.getGenre();
//        tabGenre[genre-1]++;
    }

    public void afficheStat(){

    }

    public void afficheClients(){
        for(Client c : clients){
            System.out.println(c.toString());
        }
    }

    public static int[] getTabGenre() {
        return tabGenre;
    }
}
