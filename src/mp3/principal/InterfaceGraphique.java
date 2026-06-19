package mp3.principal;

import mp3.donnees.FichierMP3;
import mp3.donnees.Metadonnees;
import mp3.donnees.Playlist;
import mp3.outils.GestionnaireFichier;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;

/**
 * La classe InterfaceGraphique gère l'affichage de la fenêtre principale.
 * Elle permet à l'utilisateur d'interagir avec l'application via des boutons et des listes.
 *
 * @author Parthipan Pirabakaran, Wikerson Mathieu
 * @version 1.0
 */
public class InterfaceGraphique extends JFrame {

    private GestionnaireFichier gestionnaire = new GestionnaireFichier();
    private DefaultListModel<FichierMP3> modeleListe = new DefaultListModel<>();
    private Playlist playlistActuelle = new Playlist();

    // Composants graphiques
    private JList<FichierMP3> listeVisuelle;
    private JLabel labelImage;
    private JLabel labelTitre;
    private JLabel labelArtiste;
    private JLabel labelAlbum;

    // Boutons de la barre d'outils
    private JButton boutonScan;
    private JButton boutonOuvrirPlaylist;
    private JButton boutonAjouterFichier;
    private JButton boutonExportTout;
    private JButton boutonExportSelect;

    /**
     * Constructeur de la fenêtre.
     * Configure les paramètres de base (taille, fermeture) et initialise les composants.
     */
    public InterfaceGraphique() {
        this.setTitle("MP3 Application");
        this.setSize(1000, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); // Centre la fenêtre à l'écran
        this.setLayout(new BorderLayout());

        initComposants();
        initActions();
    }

    /**
     * Crée et place les éléments graphiques dans la fenêtre.
     */
    private void initComposants() {
        //Barre d'outils en haut (NORTH)
        JToolBar barreOutils = new JToolBar();

        boutonScan = new JButton(" Scanner Dossier");
        boutonOuvrirPlaylist = new JButton(" Ouvrir Playlist");
        boutonAjouterFichier = new JButton("+ Ajouter Fichier");
        boutonExportTout = new JButton(" Sauvegarder TOUT");
        boutonExportSelect = new JButton(" Sauvegarder SÉLECTION");

        barreOutils.add(boutonScan);
        barreOutils.add(boutonOuvrirPlaylist);
        barreOutils.add(boutonAjouterFichier);
        barreOutils.addSeparator();
        barreOutils.add(boutonExportTout);
        barreOutils.add(boutonExportSelect);

        this.add(barreOutils, BorderLayout.NORTH);

        // Liste des fichiers à gauche (WEST)
        listeVisuelle = new JList<>(modeleListe);
        listeVisuelle.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane scrollPane = new JScrollPane(listeVisuelle);
        scrollPane.setPreferredSize(new Dimension(350, 0));
        this.add(scrollPane, BorderLayout.WEST);

        //  Panneau de détails au centre (CENTER)
        JPanel panneauDetails = new JPanel();
        panneauDetails.setLayout(new BoxLayout(panneauDetails, BoxLayout.Y_AXIS));
        panneauDetails.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        labelImage = new JLabel("Pas d'image", SwingConstants.CENTER);
        labelImage.setPreferredSize(new Dimension(200, 200));
        labelImage.setAlignmentX(Component.CENTER_ALIGNMENT);
        labelTitre = new JLabel("Titre : -");
        labelTitre.setFont(new Font("Arial", Font.BOLD, 16));
        labelArtiste = new JLabel("Artiste : -");
        labelAlbum = new JLabel("Album : -");

        panneauDetails.add(labelImage);
        panneauDetails.add(Box.createVerticalStrut(20));
        panneauDetails.add(labelTitre);
        panneauDetails.add(labelArtiste);
        panneauDetails.add(labelAlbum);
        this.add(panneauDetails, BorderLayout.CENTER);
    }

    /**
     * C'est ici qu'on gère les événements de l'interface.
     * On dit au programme quoi faire quand on clique sur un bouton ou qu'on sélectionne une musique.
     */
    private void initActions() {
        // SCANNER
        boutonScan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser chooser = new JFileChooser();
                chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                // Si l'utilisateur clique sur Ouvrir
                if (chooser.showOpenDialog(InterfaceGraphique.this) == JFileChooser.APPROVE_OPTION) {
                    playlistActuelle = gestionnaire.scannerDossier(chooser.getSelectedFile().getAbsolutePath());
                    afficherPlaylist(playlistActuelle);
                }
            }
        });

        //OUVRIR PLAYLIST
        boutonOuvrirPlaylist.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser chooser = new JFileChooser();

                // on propose que les fichiers M3U
                chooser.setFileFilter(new FileNameExtensionFilter("Playlist M3U (.m3u, .m3u8)", "m3u", "m3u8"));

                if (chooser.showOpenDialog(InterfaceGraphique.this) == JFileChooser.APPROVE_OPTION) {
                    playlistActuelle = gestionnaire.chargerPlaylist(chooser.getSelectedFile().getAbsolutePath());
                    afficherPlaylist(playlistActuelle);

                    if (playlistActuelle.getTout().isEmpty()) {
                        JOptionPane.showMessageDialog(InterfaceGraphique.this,
                                "Aucune musique trouvée ou format non supporté.");
                    }
                }
            }
        });

        //AJOUTER FICHIER
        boutonAjouterFichier.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser chooser = new JFileChooser();
                chooser.setFileFilter(new FileNameExtensionFilter("Fichiers MP3", "mp3"));

                if (chooser.showOpenDialog(InterfaceGraphique.this) == JFileChooser.APPROVE_OPTION) {
                    FichierMP3 nouveauMp3 = gestionnaire.creerFichierUnique(chooser.getSelectedFile().getAbsolutePath());
                    if (nouveauMp3 != null) {
                        playlistActuelle.ajouter(nouveauMp3);
                        modeleListe.addElement(nouveauMp3);
                        listeVisuelle.setSelectedValue(nouveauMp3, true);
                    } else {
                        JOptionPane.showMessageDialog(InterfaceGraphique.this, "Ce fichier n'est pas un MP3 valide");
                    }
                }
            }
        });

        // LISTE (avec sélection)
        listeVisuelle.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    FichierMP3 selection = listeVisuelle.getSelectedValue();
                    if (selection != null) afficherDetails(selection);
                }
            }
        });

        // SAUVEGARDER TOUT
        boutonExportTout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playlistActuelle.getTout().isEmpty()) {
                    JOptionPane.showMessageDialog(InterfaceGraphique.this, "La liste est vide !");
                    return;
                }
                lancerSauvegarde(playlistActuelle, "Playlist_Complete");
            }
        });

        //SAUVEGARDER SÉLECTION
        boutonExportSelect.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<FichierMP3> selection = listeVisuelle.getSelectedValuesList();
                if (selection.isEmpty()) {
                    JOptionPane.showMessageDialog(InterfaceGraphique.this, "Sélectionnez d'abord des musiques !");
                    return;
                }
                Playlist playlistPartielle = new Playlist();
                for (FichierMP3 mp3 : selection) playlistPartielle.ajouter(mp3);
                lancerSauvegarde(playlistPartielle, "Playlist");
            }
        });
    }

    /**
     * Permet de sauvegarder la playlist actuelle.
     * On choisit le format (M3U, XML, JSON) et ça crée le fichier sur le disque.
     */
    private void lancerSauvegarde(Playlist p, String nomDefaut) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File(nomDefaut));

        FileNameExtensionFilter filtreM3U = new FileNameExtensionFilter("Playlist M3U8 (.m3u8)", "m3u8");
        FileNameExtensionFilter filtreXSPF = new FileNameExtensionFilter("Playlist XSPF (.xspf)", "xspf");
        FileNameExtensionFilter filtreJSPF = new FileNameExtensionFilter("Playlist JSPF (.jspf)", "jspf");

        chooser.addChoosableFileFilter(filtreM3U);
        chooser.addChoosableFileFilter(filtreXSPF);
        chooser.addChoosableFileFilter(filtreJSPF);
        chooser.setFileFilter(filtreM3U); // Défaut

        int resultat = chooser.showSaveDialog(this);

        if (resultat == JFileChooser.APPROVE_OPTION) {
            File fichier = chooser.getSelectedFile();
            String chemin = fichier.getAbsolutePath();
            String format = "m3u8";

            javax.swing.filechooser.FileFilter filtreChoisi = chooser.getFileFilter();

            if (filtreChoisi == filtreXSPF || chemin.endsWith(".xspf")) {
                format = "xspf";
                if (!chemin.endsWith(".xspf")) chemin += ".xspf";
            }
            else if (filtreChoisi == filtreJSPF || chemin.endsWith(".jspf")) {
                format = "jspf";
                if (!chemin.endsWith(".jspf")) chemin += ".jspf";
            }
            else {
                format = "m3u8";
                if (!chemin.endsWith(".m3u8") && !chemin.endsWith(".m3u")) chemin += ".m3u8";
            }

            gestionnaire.sauvegarderPlaylist(p, chemin, format);
            JOptionPane.showMessageDialog(this, "Sauvegarde réussie en format " + format.toUpperCase());
        }
    }

    /**
     * Met à jour la liste affichée dans la fenêtre.
     */    private void afficherPlaylist(Playlist p) {
        modeleListe.clear();
        for (FichierMP3 mp3 : p.getTout()) modeleListe.addElement(mp3);
    }

    /**
     * Met à jour l'interface avec les infos du fichier (Titre, Artiste, Album).
     * Gère aussi l'affichage de la pochette (Cover) si elle existe.
     */
    private void afficherDetails(FichierMP3 mp3) {
        Metadonnees infos = mp3.getInfos();
        labelTitre.setText("Titre : " + infos.getTitre());
        labelArtiste.setText("Artiste : " + infos.getArtiste());
        labelAlbum.setText("Album : " + infos.getAlbum());

        if (infos.aUneImage()) {
            ImageIcon icone = new ImageIcon(infos.getImageCouverture());
            Image imageRedim = icone.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            labelImage.setIcon(new ImageIcon(imageRedim));
            labelImage.setText("");
        } else {
            labelImage.setIcon(null);
            labelImage.setText("Pas d'image");
        }
    }
}