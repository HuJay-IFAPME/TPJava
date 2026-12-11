import java.util.*;

public class Mediatheque {
    protected ArrayList<Client> clients;
    private final int tabGenre[] = new int[]{1,2,3,4,5,6,7,8,9,10};
    private int stat[];

    public Mediatheque(ArrayList<Client> clients, int[] stat) {
        this.clients = clients;
        this.stat = stat;
    }

    public void ajoutClient(Client nom){
        clients.add(nom);
    }

    public void ajoutEmprunt(String nomClient, Document d) {
        for (int i = 0; i < clients.size(); i++) {
            Client c = clients.get(i);
            if (c.getNom().equals(nomClient)) {
                try {
                    c.ajoutEmprunt(d);
                    int genre = d.getGenre() - 1;
                    tabGenre[genre]++;
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Erreur ajout");
                }
                break;
            }
        }
    }

    public void afficheStat(){
        String str="";
        for(int i=0;i<=tabGenre.length;i++){
            str+=tabGenre[i]+" : "+stat[i]+" ";
        }
    }

    public void afficheClients(){
        for(Client c : clients){
            System.out.println(c.toString());
        }
    }

    public int[] getTabGenre() {
        return tabGenre;
    }
}
