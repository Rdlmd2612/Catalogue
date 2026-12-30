package com.example.cataloguefromage;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class HelloApplication extends Application {

    // 1. Le modèle : ce qui définit un fromage
    static class Fromage {
        String nom;
        String lieu;
        String lait;
        String date;
        String resume;
        String fichierImage;

        public Fromage(String nom, String lieu, String lait, String date, String resume, String fichierImage) {
            this.nom = nom;
            this.lieu = lieu;
            this.lait = lait;
            this.date = date;
            this.resume = resume;
            this.fichierImage = fichierImage;
        }
    }

    // Les variables de notre catalogue
    private List<Fromage> catalogue = new ArrayList<>();
    private int pageActuelle = 0;

    // Les éléments visuels de la page
    private ImageView imageView = new ImageView();
    private Label lblNom = new Label();
    private Label lblInfos = new Label();
    private Label lblResume = new Label();
    private Label lblNumeroPage = new Label();
    private Button btnPrecedent = new Button("⬅ Page précédente");
    private Button btnSuivant = new Button("Page suivante ➔");

    @Override
    public void start(Stage stage) {
        // 2. Remplissage de ton catalogue (tes 11 fromages)
        catalogue.add(new Fromage(
                "Brie de Meaux",
                "Brie (Seine-et-Marne, Île-de-France)",
                "Lait cru de vache",
                "VIIIe siècle (mentionné dès 774)",
                "Fromage à pâte molle et croûte fleurie, surnommé le « roi des fromages », doux et légèrement noisetté.",
                "brie.jpg"
        ));

        catalogue.add(new Fromage(
                "Bûche de Chèvre (Sainte-Maure)",
                "Touraine (Indre-et-Loire)",
                "Lait cru de chèvre",
                "VIIIe - IXe siècle",
                "Fromage à pâte molle et croûte cendrée, traversé par une paille de seigle, au goût caprin fin et frais.",
                "buchechevre.jpg"
        ));

        catalogue.add(new Fromage(
                "Burrata",
                "Pouilles (Italie)",
                "Lait de vache",
                "XXe siècle (vers 1920)",
                "Poche de mozzarella à pâte filée renfermant un cœur crémeux de stracciatella et de crème fraîche.",
                "burrata.jpg"
        ));

        catalogue.add(new Fromage(
                "Camembert de Normandie",
                "Normandie (Orne)",
                "Lait cru de vache",
                "XVIIIe siècle (1791)",
                "Fromage emblématique à pâte molle et croûte fleurie, crémeux, au parfum de terroir prononcé.",
                "camembert.jpg"
        ));

        catalogue.add(new Fromage(
                "Cancoillotte",
                "Franche-Comté",
                "Lait écrémé de vache",
                "XVIe siècle",
                "Spécialité fromagère fondue très fluide et légère, souvent parfumée à l'ail, au beurre ou au vin jaune.",
                "cancoillote.jpg"
        ));

        catalogue.add(new Fromage(
                "Crottin de Chavignol",
                "Berry (Cher, Centre-Val de Loire)",
                "Lait cru de chèvre",
                "XVIe siècle",
                "Petit fromage de chèvre à pâte molle et croûte naturelle, qui devient sec et puissant en s'affinant.",
                "crottin.jpg"
        ));

        catalogue.add(new Fromage(
                "Fourme d'Ambert",
                "Auvergne (Puy-de-Dôme)",
                "Lait de vache",
                "VIIIe - IXe siècle",
                "Fromage cylindrique à pâte persillée, l'un des plus doux des bleus, aux arômes souples et fruités.",
                "fourme.jpg"
        ));

        catalogue.add(new Fromage(
                "Gorgonzola",
                "Lombardie et Piémont (Italie)",
                "Lait entier de vache",
                "XIe siècle)",
                "Célèbre fromage italien à pâte persillée, existant en version douce et crémeuse (Dolce) ou piquante (Piccante).",
                "gorgonzola.jpg"
        ));

        catalogue.add(new Fromage(
                "Mozzarella di Bufala",
                "Campanie (Italie)",
                "Lait entier de bufflonne",
                "XIIe siècle",
                "Fromage frais à pâte filée, blanc porcelaine, à la texture élastique et au goût délicatement acidulé.",
                "mozzarella.jpg"
        ));

        catalogue.add(new Fromage(
                "Reblochon",
                "Haute-Savoie et Savoie",
                "Lait cru de vache",
                "XIIIe - XIVe siècle",
                "Fromage à pâte pressée non cuite et croûte lavée, onctueux avec un subtil goût de noisette.",
                "reblochon.jpg"
        ));

        catalogue.add(new Fromage(
                "Saint-Nectaire",
                "Monts Dore (Puy-de-Dôme et Cantal)",
                "Lait de vache",
                "XVIIe siècle",
                "Fromage fermier à pâte pressée non cuite, à la croûte fleurie grise-orangée et au goût de terroir et de noisette.",
                "stnectaire.jpg"
        ));

        // 3. Mise en page et style de la fiche (façon livre)
        imageView.setFitWidth(280);
        imageView.setFitHeight(180);
        imageView.setPreserveRatio(true);

        lblNom.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #3e2723;");
        lblInfos.setStyle("-fx-font-size: 14px; -fx-text-fill: #5d4037; -fx-font-weight: bold;");

        lblResume.setStyle("-fx-font-size: 14px; -fx-text-fill: #212121;");
        lblResume.setWrapText(true);
        lblResume.setMaxWidth(380);
        lblResume.setAlignment(Pos.CENTER);

        // Barre de navigation en bas
        HBox barreNavigation = new HBox(20, btnPrecedent, lblNumeroPage, btnSuivant);
        barreNavigation.setAlignment(Pos.CENTER);

        // Conteneur principal (la page)
        VBox page = new VBox(15, lblNom, imageView, lblInfos, lblResume, barreNavigation);
        page.setAlignment(Pos.CENTER);
        page.setPadding(new Insets(25));
        page.setStyle("-fx-background-color: #fdf8ee;");

        // 4. Actions quand on clique sur les boutons pour tourner les pages
        btnPrecedent.setOnAction(e -> {
            if (pageActuelle > 0) {
                pageActuelle--;
                afficherPage();
            }
        });

        btnSuivant.setOnAction(e -> {
            if (pageActuelle < catalogue.size() - 1) {
                pageActuelle++;
                afficherPage();
            }
        });

        // Afficher la première page au démarrage
        afficherPage();

        // Création de la fenêtre
        Scene scene = new Scene(page, 480, 520);
        stage.setTitle("Mon Catalogue des Fromages");
        stage.setScene(scene);
        stage.show();
    }

    // Fonction qui met à jour l'écran à chaque changement de page
    private void afficherPage() {
        Fromage f = catalogue.get(pageActuelle);

        lblNom.setText(f.nom);
        lblInfos.setText("📍 " + f.lieu + "\n🥛 Lait : " + f.lait + "\n📅 Création : " + f.date);
        lblResume.setText(f.resume);
        lblNumeroPage.setText("Page " + (pageActuelle + 1) + " / " + catalogue.size());

        // Chargement de l'image
        InputStream fluxImage = getClass().getResourceAsStream("/images/" + f.fichierImage);
        if (fluxImage != null) {
            imageView.setImage(new Image(fluxImage));
        } else {
            imageView.setImage(null);
        }

        // Griser les boutons si on est au début ou à la fin du livre
        btnPrecedent.setDisable(pageActuelle == 0);
        btnSuivant.setDisable(pageActuelle == catalogue.size() - 1);
    }

    public static void main(String[] args) {
        launch();
    }
}

