package mp3.principal;

/**
 * Classe principale pour la version Console.
 * Elle permet de lancer l'application directement dans le terminal.
 */
public class MainConsole {

    public static void main(String[] args) {
        Console console = new Console();

        // Si aucun argument n'est donné, on respecte le sujet : Erreur.
        if (args.length == 0) {
            System.err.println("Erreur : Aucun paramètre spécifié.");
            System.out.println("Utilisez l'option -h pour obtenir de l'aide.");
        } else {
            console.traiterCommande(args);
        }
    }
}