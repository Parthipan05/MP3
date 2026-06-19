package mp3.outils;

import com.mpatric.mp3agic.Mp3File;
import java.io.File;
import java.nio.file.Files;

/**
 * Classe utilitaire chargée de vérifier la validité des fichiers MP3.
 * Vérifie l'extension, le type MIME et la structure binaire.
 *
 * @author Parthipan Pirabakaran et Wikerson Mathieu
 * @version 1.0
 */
public class Verificateur {

    /**
     * Vérifie si un fichier est un MP3 valide.
     *
     * @param f Le fichier à tester.
     * @return true si c'est un MP3 valide, false sinon.
     */
    public boolean estMP3(File f) {
        // 1. Extension
        if (f == null || !f.isFile() || !f.getName().toLowerCase().endsWith(".mp3")) {
            return false;
        }

        try {
            // 2. Type MIME
            String typeMime = Files.probeContentType(f.toPath());
            if (typeMime != null && !typeMime.equals("audio/mpeg")) {
                return false;
            }
            // 3. Test technique (mp3agic)
            new Mp3File(f.getAbsolutePath());
            return true;

        } catch (Exception e) {
            return false;
        }
    }
}