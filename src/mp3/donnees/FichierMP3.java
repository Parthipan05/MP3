package mp3.donnees;

/**
 * Représente un fichier MP3 physique sur le disque.
 * Contient son chemin d'accès et ses métadonnées (Titre, Artiste, etc.).
 *
 * @author Parthipan Pirabakaran et Wikerson Mathieu
 * @version 1.0
 */
public class FichierMP3 {
    private String chemin;
    private Metadonnees infos;

    /**
     * Constructeur du FichierMP3.
     * Initialise le chemin et prépare un objet vide pour les métadonnées.
     *
     * @param chemin Le chemin absolu du fichier sur le disque.
     */
    public FichierMP3(String chemin) {
        this.chemin = chemin;
        this.infos = new Metadonnees();
    }

    /**
     * Récupère le chemin du fichier.
     * @return Le chemin sous forme de chaîne de caractères.
     */
    public String getChemin() { return chemin; }

    /**
     * Récupère les métadonnées associées.
     * @return L'objet Metadonnees.
     */
    public Metadonnees getInfos() { return infos; }

    /**
     * Définit les métadonnées du fichier.
     * @param infos Les nouvelles métadonnées.
     */
    public void setInfos(Metadonnees infos) { this.infos = infos; }

    /**
     * Sert à afficher proprement les infos du MP3 dans l'interface.
     * * @return Le texte formaté (ex: "[Album] Titre - Artiste").
     */
    @Override
    public String toString() {
        return infos.toString();
    }
}