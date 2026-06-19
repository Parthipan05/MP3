package mp3.outils;

import mp3.donnees.FichierMP3;
import mp3.donnees.Playlist;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Permet d'écrire les fichiers de playlist sur l'ordinateur.
 * On a codé les formats M3U8, XSPF et JSPF.
 *
 * @author Parthipan Pirabakaran et Wikerson Mathieu
 * @version 1.0
 */
public class Exportateur {

    public void sauvegarder(Playlist p, String chemin, String format) {
        format = format.toLowerCase();

        try {
            FileWriter fw = new FileWriter(chemin);
            BufferedWriter writer = new BufferedWriter(fw);

            if (format.equals("m3u8")) {
                ecrireM3U8(p, writer);
            }
            else if (format.equals("xspf")) {
                ecrireXSPF(p, writer);
            }
            else if (format.equals("jspf")) {
                ecrireJSPF(p, writer);
            }
            else {
                ecrireM3U8(p, writer); // Par défaut
            }

            writer.close();
            System.out.println("Fichier sauvegardé : " + chemin);

        } catch (IOException e) {
            System.out.println("Erreur d'écriture : " + e.getMessage());
        }
    }

    // Écriture format texte simple (M3U)
    private void ecrireM3U8(Playlist p, BufferedWriter writer) throws IOException {
        writer.write("#EXTM3U");
        writer.newLine();
        for (FichierMP3 mp3 : p.getTout()) {
            int duree = mp3.getInfos().getDuree();
            String artiste = (mp3.getInfos().getArtiste() != null) ? mp3.getInfos().getArtiste() : "Inconnu";
            String titre = (mp3.getInfos().getTitre() != null) ? mp3.getInfos().getTitre() : "Piste";

            writer.write("#EXTINF:" + duree + "," + artiste + " - " + titre);
            writer.newLine();
            writer.write(mp3.getChemin());
            writer.newLine();
        }
    }

    // Écriture manuelle du XML (XSPF)
    private void ecrireXSPF(Playlist p, BufferedWriter writer) throws IOException {
        writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        writer.newLine();
        writer.write("<playlist version=\"1\" xmlns=\"http://xspf.org/ns/0/\">");
        writer.newLine();
        writer.write("  <trackList>");
        writer.newLine();

        for (FichierMP3 mp3 : p.getTout()) {
            // on nettoie les textes pour éviter les bugs XML (ex: "&" devient "&amp")
            String titre = remplaceTexte(mp3.getInfos().getTitre());
            String artiste = remplaceTexte(mp3.getInfos().getArtiste());
            String album = remplaceTexte(mp3.getInfos().getAlbum());
            String chemin = mp3.getChemin();

            writer.write("    <track>");
            writer.newLine();
            writer.write("      <location>file://" + chemin + "</location>");
            writer.newLine();
            writer.write("      <title>" + titre + "</title>");
            writer.newLine();
            writer.write("      <creator>" + artiste + "</creator>");
            writer.newLine();
            writer.write("      <album>" + album + "</album>");
            writer.newLine();
            writer.write("    </track>");
            writer.newLine();
        }
        writer.write("  </trackList>");
        writer.newLine();
        writer.write("</playlist>");
    }

    // Écriture manuelle du JSON
    private void ecrireJSPF(Playlist p, BufferedWriter writer) throws IOException {
        writer.write("{"); writer.newLine();
        writer.write("  \"playlist\": {"); writer.newLine();
        writer.write("    \"track\": ["); writer.newLine();
        int taille = p.getTout().size();
        for (int i = 0; i < taille; i++) {
            FichierMP3 mp3 = p.getTout().get(i);

            // Pour le JSON, il faut faire attention aux guillemets " et aux slashs \
            String titre = mp3.getInfos().getTitre().replace("\"", "\\\"");
            String artiste = mp3.getInfos().getArtiste().replace("\"", "\\\"");
            String album = mp3.getInfos().getAlbum().replace("\"", "\\\"");
            String chemin = mp3.getChemin().replace("\\", "\\\\"); // double slash pour Windows

            writer.write("      {"); writer.newLine();
            writer.write("        \"location\": \"file://" + chemin + "\","); writer.newLine();
            writer.write("        \"title\": \"" + titre + "\","); writer.newLine();
            writer.write("        \"creator\": \"" + artiste + "\","); writer.newLine();
            writer.write("        \"album\": \"" + album + "\""); writer.newLine();
            writer.write("      }");
            if (i < taille - 1) writer.write(",");
            writer.newLine();
        }
        writer.write("    ]"); writer.newLine();
        writer.write("  }"); writer.newLine();
        writer.write("}");
    }

    /**
     * Petite méthode pour corriger les caractères spéciaux qui font planter le XML.
     * Par exemple, ça transforme les "&" en "&amp;" pour que le fichier reste valide.
     */
    private String remplaceTexte(String texte) {
        if (texte == null) return "Inconnu";

        // On remplace les caractères spéciaux par leur code XML
        return texte.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}