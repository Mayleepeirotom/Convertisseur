# SAE 3.2 — PIF (Primitive Image Format) 

Bienvenue sur notre projet **"PIF"**, une paire d'applications de compression et de visualisation d'images. Ce projet a été réalisé dans le cadre de la SAE 3.2 de l'IUT Sénart-Fontainebleau.

## Table des matières

- [Introduction](#introduction)
- [Structure du projet](#structure-du-projet)
- [Compilation et exécution](#compilation-et-exécution)
- [Nettoyage des fichiers](#nettoyage-des-fichiers)
- [Documentation](#documentation)

---

## Introduction

PIF est un format d'image compressé basé sur le codage de Huffman canonique. Le projet fournit deux programmes :

- **Convertisseur** : convertit une image (PNG, JPG, etc.) en fichier `.pif` en appliquant la compression de Huffman sur chacune des trois composantes couleur (rouge, vert, bleu). Il affiche également les tables de fréquences, les codes initiaux et les codes canoniques. Les images pouvant être converties sont issues de formats supportés par la méthode **read** de la classe **ImageIO** 


- **Visualisateur** : lit un fichier `.pif` et affiche l'image décompressée dans une fenêtre. L'image peut être déplacée à la souris si elle dépasse la taille de la fenêtre. 


---

## Structure du projet

```
.
├── src/                          # Code source Java
│   └── fr/iutfbleau/sae32/
│       ├── pif/                  # Logique de compression et de lecture/écriture PIF
│       ├── convertisseur/        # Programme convertisseur
│       └── visualisateur/        # Programme visualisateur
├── img/                          # Images de test (PNG, JPG, BMP, GIF, etc.)
├── Documentation/                # Documentation du projet
|   └── Rapport.pdf
│   └── Sujet sae
│       
├── Makefile                      # Automatisation de la compilation
├── ManifestConvertisseur.MF      # Manifest pour le JAR convertisseur
├── ManifestVisualisateur.MF      # Manifest pour le JAR visualisateur
└── README.md                     # Ce fichier
```

---

## Compilation et exécution

### Compilation

Compile toutes les classes Java :

```bash
make
```

ou

```bash
make all
```

### Génération des fichiers .jar

Génère les fichiers `.jar` exécutables (`visualisateur.jar` et `convertisseur.jar`) :

```bash
make jar
```

**Note** : Les commandes `make run-visualisateur` et `make run-convertisseur` génèrent automatiquement les `.jar` si nécessaire.

### Exécution du visualisateur

Sans argument (sélection du fichier via une boîte de dialogue) :

```bash
make run-visualisateur
```

Avec un fichier `.pif` en argument :

```bash
make run-visualisateur fichier.pif
```

**Exemple** :
```bash
make run-visualisateur img/image.pif
```

### Exécution du convertisseur

Sans argument (sélection interactive) :

```bash
make run-convertisseur
```

Avec une image source uniquement :

```bash
make run-convertisseur image.png
```

Avec une image source et un fichier de sortie :

```bash
make run-convertisseur image.png sortie.pif
```

**Exemples** :
```bash
make run-convertisseur img/paysage.bmp
make run-convertisseur img/oiseau.png img/oiseau.pif
```

### Exécution directe via les .jar

Une fois les `.jar` générés, vous pouvez aussi les exécuter directement :

```bash
java -jar visualisateur.jar [fichier.pif]
java -jar convertisseur.jar [image.png [sortie.pif]]
```

---

## Nettoyage des fichiers

Supprime les fichiers compilés, les `.jar` et la Javadoc :

```bash
make clean
```

---

## Documentation

```bash
make javadoc
```

Ouvre la Javadoc dans le navigateur :

```bash
make seedoc
```

Le rapport du projet est disponible dans le dossier `Documentation/`.

---

*Auteurs : Sarah et Maylee — IUT Sénart-Fontainebleau, 2026*
