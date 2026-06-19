package mp3.outils;

import mp3.donnees.FichierMP3;
import mp3.donnees.Playlist;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/**
 * C'est la classe principale qui gère un peu tout.
 * Elle fait le lien entre nos données et les outils (scan, sauvegarde, chargement).
 *
 * @author Parthipan Pirabakaran, Wikerson Mathieu
 * @version 1.0
 */
public class GestionnaireFichier {

    private Verificateur verificateur = new Verificateur();
    private Extracteur extracteur = new Extracteur();
    private Exportateur exportateur = new Exportateur();

    /**
     * Parcourt un dossier pour trouver les MP3.
     */
    public Playlist scannerDossier(String cheminDossier) {
        Playlist playlist = new Playlist();
        File racine = new File(cheminDossier);

        if (racine.exists() && racine.isDirectory()) {
            traiterRepertoireRecursif(racine, playlist);
        }
        return playlist;
    }

    /**
     * C'est la méthode récursive qui fouille dans les sous-dossiers.
     * Elle regarde le contenu, et si elle trouve un autre dossier, elle rentre dedans.
     *
     * @param dossierActuel Le dossier qu'on est en train de scanner.
     * @param playlist La liste où on ajoute les musiques trouvées.
     */
    private void traiterRepertoireRecursif(File dossierActuel, Playlist playlist) {
        File[] contenu = dossierActuel.listFiles();

        if (contenu != null) {
            for (File f : contenu) {
                if (f.isDirectory()) {
                    // Appel récursif si c'est un dossier
                    traiterRepertoireRecursif(f, playlist);
                }
                else if (verificateur.estMP3(f)) {
                    // Ajout si c'est un MP3 valide
                    ajouterFichier(f, playlist);
                }
            }
        }
    }

    /**
     * Sert à créer un seul fichier MP3 à partir de son chemin.
     * On vérifie si c'est bien un MP3 et on récupère ses infos (titre, artiste...).
     */
    public FichierMP3 creerFichierUnique(String chemin) {
        File f = new File(chemin);
        if (verificateur.estMP3(f)) {
            FichierMP3 mp3 = new FichierMP3(f.getAbsolutePath());
            extracteur.extraireDonnees(mp3);
            return mp3;
        }
        return null;
    }
    /**
     * Petite méthode pour préparer le MP3 (extraire les tags) et l'ajouter à la playlist.
     */
    private void ajouterFichier(File f, Playlist p) {
        FichierMP3 mp3 = new FichierMP3(f.getAbsolutePath());
        extracteur.extraireDonnees(mp3);
        p.ajouter(mp3);
    }
    /**
     * Lance la sauvegarde de la playlist dans le format choisi (M3U, XML, JSON).
     */
    public void sauvegarderPlaylist(Playlist p, String chemin, String format) {
        exportateur.sauvegarder(p, chemin, format);
    }

    /**
     * Permet de réouvrir une playlist existante (format M3U).
     * On lit le fichier ligne par ligne pour retrouver les chemins des musiques.
     */
    public Playlist chargerPlaylist(String cheminFichier) {
        Playlist p = new Playlist();

        try (BufferedReader br = new BufferedReader(new FileReader(cheminFichier))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                ligne = ligne.trim();
                // On ignore les lignes vides et les commentaires
                if (!ligne.isEmpty() && !ligne.startsWith("#")) {
                    File f = new File(ligne);
                    if (f.exists() && verificateur.estMP3(f)) {
                        ajouterFichier(f, p);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Impossible de lire la playlist : " + e.getMessage());
        }
        return p;
    }
}