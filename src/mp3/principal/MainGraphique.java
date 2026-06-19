package mp3.principal;

/**
 * Classe principale pour la version Graphique.
 * Elle lance l'application avec l'interface visuelle (les fenêtres).
 */
public class MainGraphique {

    public static void main(String[] args) {
        System.out.println("Démarrage du mode graphique...");
        InterfaceGraphique fenetre = new InterfaceGraphique();
        fenetre.setVisible(true);
    }
}