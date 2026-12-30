# 🧀 Catalogue de Fromages (JavaFX)

Une application de bureau développée en **Java** avec **JavaFX** permettant d'explorer un catalogue visuel et interactif de fromages.

## ✨ Aperçu et fonctionnalités

- **Catalogue illustré** : Affichage de fiches fromages accompagnées de visuels haute qualité (`brie`, `camembert`, `reblochon`, `burrata`, etc.).
- **Interface graphique native** : Développée avec JavaFX et FXML.
- **Modèle de données intégré** : Gestion structurée des fromages directement au sein de l'application (`Fromage`).

### 🧀 Fromages inclus dans le catalogue
Le projet intègre actuellement **11 variétés** de fromages :
- Brie
- Bûche de chèvre
- Burrata
- Camembert
- Cancoillotte
- Crottin de Chavignol
- Fourme d'Ambert
- Gorgonzola
- Mozzarella
- Reblochon
- Saint-Nectaire

## 🛠️ Technologies utilisées

- **Langage** : Java
- **Framework UI** : JavaFX (`javafx-controls`, `javafx-fxml`)
- **Outil de build** : Apache Maven (avec Maven Wrapper inclus)

## 📋 Prérequis

- **JDK** (Java Development Kit) installé (version 17 ou supérieure recommandée).
- Aucune installation préalable de Maven n'est requise grâce aux scripts `mvnw` inclus.

## 🚀 Installation et lancement

1. **Cloner le dépôt**
   ```bash
   git clone https://github.com
   cd Catalogue/catalogueFromage
   ```

2. **Lancer l'application avec Maven Wrapper**

   - **Sur Linux / macOS :**
     ```bash
     ./mvnw clean javafx:run
     ```
   - **Sur Windows (PowerShell ou CMD) :**
     ```cmd
     mvnw.cmd clean javafx:run
     ```

   *(Alternativement, tu peux ouvrir le dossier `catalogueFromage` dans **IntelliJ IDEA** ou **Eclipse** en tant que projet Maven et exécuter la classe `Launcher.java`).*

## 📁 Structure du projet

```text
catalogueFromage/
├── src/main/
│   ├── java/
│   │   ├── module-info.java
│   │   └── com/example/cataloguefromage/
│   │       ├── Launcher.java           # Point d'entrée de l'application
│   │       ├── HelloApplication.java   # Logique principale et modèle Fromage
│   │       └── HelloController.java    # Contrôleur de la vue FXML
│   └── resources/
│       ├── com/example/cataloguefromage/
│       │   └── hello-view.fxml         # Interface graphique FXML
│       └── images/                     # Photos des fromages (.jpg)
├── mvnw / mvnw.cmd                     # Scripts Maven Wrapper
└── pom.xml                             # Dépendances et configuration Maven
```

## 💡 Conseil Git (Optionnel)
> Pense à ajouter `target/` dans ton fichier `.gitignore` afin d'éviter de versionner les fichiers compilés (`.class`) sur GitHub.

## 📄 Licence

Ce projet est libre d'utilisation à des fins éducatives et personnelles.
