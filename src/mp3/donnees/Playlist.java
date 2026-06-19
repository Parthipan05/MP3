package mp3.donnees;

import java.util.ArrayList;
import java.util.List;

/**
 * Gère le stockage des musiques.
 * On l'utilise pour ajouter des fichiers MP3 et obtenir la liste complète.
 *
 * @author Parthipan Pirabakaran et Wikerson Mathieu
 * @version 1.0
 */
public class Playlist {
    private List<FichierMP3> liste;

    /**
     * Constructeur. Initialise une liste vide.
     */
    public Playlist() {
        this.liste = new ArrayList<>();
    }

    /**
     * Ajoute un fichier MP3 à la playlist.
     * @param mp3 L'objet FichierMP3 à ajouter.
     */
    public void ajouter(FichierMP3 mp3) {
        this.liste.add(mp3);
    }

    /**
     * Retourne la liste complète des fichiers.
     * @return Une liste d'objets FichierMP3.
     */
    public List<FichierMP3> getTout() {
        return this.liste;
    }

    /**
     * Permet de voir le contenu de la playlist directement dans le terminal.
     */
    public void afficherTout() {
        for (FichierMP3 mp3 : liste) {
            Metadonnees infos = mp3.getInfos();
            String titre = infos.getTitre();
            if (titre == null) titre = "Titre Inconnu";
            System.out.println(titre);
        }
    }
}