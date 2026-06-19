package mp3.outils;

import com.mpatric.mp3agic.ID3v1;
import com.mpatric.mp3agic.ID3v2;
import com.mpatric.mp3agic.Mp3File;
import mp3.donnees.FichierMP3;
import mp3.donnees.Metadonnees;

/**
 * Cette classe sert à récupérer les infos (Tags ID3) cachées dans les fichiers MP3.
 * On utilise la librairie mp3agic pour faire le travail.
 *
 * @author Parthipan Pirabakaran et Wikerson Mathieu
 * @version 1.0
 */
public class Extracteur {

    /**
     * Extrait les données d'un fichier MP3 et remplit son objet Metadonnees.
     * Gère les versions ID3v1 et ID3v2 (avec image).
     *
     * @param fichier Le fichier MP3 à analyser.
     */
    public void extraireDonnees(FichierMP3 fichier) {
        try {
            Mp3File mp3file = new Mp3File(fichier.getChemin());
            Metadonnees infos = fichier.getInfos();

            if (mp3file.hasId3v2Tag()) {
                ID3v2 tag = mp3file.getId3v2Tag();
                infos.setTitre(tag.getTitle());
                infos.setArtiste(tag.getArtist());
                infos.setAlbum(tag.getAlbum());
                infos.setDuree((int) mp3file.getLengthInSeconds());

                byte[] imageData = tag.getAlbumImage();
                if (imageData != null) {
                    infos.setImageCouverture(imageData);
                }
            }
            else if (mp3file.hasId3v1Tag()) {
                ID3v1 tag = mp3file.getId3v1Tag();
                infos.setTitre(tag.getTitle());
                infos.setArtiste(tag.getArtist());
                infos.setAlbum(tag.getAlbum());
                infos.setDuree((int) mp3file.getLengthInSeconds());
            }
            else {
                System.out.println("Aucun tag trouvé pour : " + fichier.getChemin());
            }

        } catch (Exception e) {
            System.err.println("Erreur lecture MP3 (" + fichier.getChemin() + ") : " + e.getMessage());
        }
    }
}