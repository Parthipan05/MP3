package mp3.principal;

import mp3.donnees.FichierMP3;
import mp3.donnees.Playlist;
import mp3.outils.GestionnaireFichier;

/**
 * Gère l'interface en ligne de commande (CLI).
 * Analyse les arguments passés au programme pour exécuter les actions (scan, export, help).
 *
 * @author Parthipan Pirabakaran et Wikerson Mathieu
 * @version 1.0
 */
public class Console {

    private GestionnaireFichier gestionnaire = new GestionnaireFichier();

    /**
     * Analyse les arguments reçus dans la console pour savoir quoi faire.
     * Par exemple, ça regarde si on a mis "-d" pour un dossier ou "-o" pour exporter.
     *
     * @param args La liste des options écrites par l'utilisateur.
     */
    public void traiterCommande(String[] args) {
        String fichierUnique = null;
        String dossierSource = null;
        String fichierSortie = null;
        String format = "m3u8";

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            switch (arg) {
                case "-h": afficherAide(); return;
                case "-f": if (i + 1 < args.length) fichierUnique = args[i + 1]; break;
                case "-d": if (i + 1 < args.length) dossierSource = args[i + 1]; break;
                case "-o": if (i + 1 < args.length) fichierSortie = args[i + 1]; break;
                case "--xspf": format = "xspf"; break;
                case "--jspf": format = "jspf"; break;
                case "--m3u8": format = "m3u8"; break;
            }
        }

        if (fichierUnique != null) {
            FichierMP3 mp3 = gestionnaire.creerFichierUnique(fichierUnique);
            if (mp3 != null) System.out.println(mp3.toString());
            else System.out.println("Erreur : Fichier invalide.");
            return;
        }

        if (dossierSource != null) {
            System.out.println(" Scan du dossier : " + dossierSource);
            Playlist p = gestionnaire.scannerDossier(dossierSource);

            if (fichierSortie != null) {
                if (!p.getTout().isEmpty()) {
                    System.out.println(" Export vers : " + fichierSortie);
                    gestionnaire.sauvegarderPlaylist(p, fichierSortie, format);
                    System.out.println(" Terminé.");
                } else {
                    System.out.println(" Aucune musique trouvée.");
                }
            } else {
                p.afficherTout();
            }
        }

        if (fichierUnique == null && dossierSource == null) {
            afficherAide();
        }
    }

    /**
     * Affiche l'aide et les options disponibles dans la console.
     */
    public void afficherAide() {
        System.out.println("=== AIDE APPLICATION ===");
        System.out.println("usage: java -jar cli.jar [options]");
        System.out.println("Options:");
        System.out.println("  -h             : Afficher l'aide");
        System.out.println("  -f <fichier>   : Analyser un fichier MP3");
        System.out.println("  -d <dossier>   : Scanner un dossier");
        System.out.println("  -o <fichier>   : Fichier de sortie");
        System.out.println("  --xspf / --jspf / --m3u8 : Choix du format");
    }
}