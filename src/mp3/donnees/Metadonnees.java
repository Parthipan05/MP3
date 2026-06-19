package mp3.donnees;

/**
 * Stocke les informations extraites des tags ID3 d'un fichier MP3.
 * Gère le titre, l'artiste, l'album, la durée et l'image de couverture.
 *
 * @author Parthipan Pirabakaran et Wikerson Mathieu
 * @version 1.0
 */
public class Metadonnees {
    private String titre;
    private String artiste;
    private String album;
    private int duree;
    private byte[] imageCouverture;

    /**
     * Constructeur complet.
     *
     * @param titre Titre de la chanson.
     * @param artiste Nom de l'artiste.
     * @param album Nom de l'album.
     * @param duree Durée en secondes.
     */
    public Metadonnees(String titre, String artiste, String album, int duree){
        this.titre = titre;
        this.artiste = artiste;
        this.album = album;
        this.duree = duree;
        this.imageCouverture = null;
    }

    /**
     * Constructeur par défaut.
     * Initialise toutes les valeurs à "Inconnu" ou 0.
     */
    public Metadonnees() {
        this.titre = "Titre Inconnu";
        this.artiste = "Artiste Inconnu";
        this.album = "Album Inconnu";
        this.duree = 0;
        this.imageCouverture = null;
    }

    // --- GETTERS ET SETTERS ---

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getArtiste() { return artiste; }
    public void setArtiste(String artiste){ this.artiste = artiste; }

    public String getAlbum() { return album; }
    public void setAlbum(String album){ this.album = album; }

    public int getDuree() { return duree; }
    public void setDuree(int duree){ this.duree = duree; }

    public byte[] getImageCouverture() { return imageCouverture; }
    public void setImageCouverture(byte[] imageCouverture) { this.imageCouverture = imageCouverture; }

    /**
     * Vérifie si le fichier possède une image de couverture.
     * @return true si une image est présente, false sinon.
     */
    public boolean aUneImage() {
        return imageCouverture != null && imageCouverture.length > 0;
    }

    /**
     * Met en forme les infos pour que ce soit joli à l'affichage.
     * @return Le texte bien présenté.
     */
    @Override
    public String toString() {
        String temps = String.format("%02dm%02ds", duree / 60, duree % 60);
        String infoImage = aUneImage() ? "[Avec Cover]" : "[Sans Cover]";

        String affTitre = (titre != null) ? titre : "Titre Inconnu";
        String affArtiste = (artiste != null) ? artiste : "Artiste Inconnu";
        String affAlbum = (album != null) ? album : "Album Inconnu";

        return "[" + affAlbum + "] " + affTitre + " - " + affArtiste + " (" + temps + ") " + infoImage;
    }
}