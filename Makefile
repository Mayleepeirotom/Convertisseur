# Définition des variables

JC = javac

JVM = java

VISJAR = visualisateur.jar

COMJAR = convertisseur.jar

VISENTRY = fr.iutfbleau.sae32.visualisateur.MainVisualisateur

COMENTRY = fr.iutfbleau.sae32.convertisseur.MainConvertisseur

PACKAGE = build/fr/iutfbleau/sae32

SRC = src/fr/iutfbleau/sae32

DOCDIR = documentation/javadoc

JCFLAGS = -d build -classpath "build" -sourcepath src



# Cible principale : compile toutes les classes



all: ${PACKAGE}/visualisateur/MainVisualisateur.class \
     ${PACKAGE}/convertisseur/MainConvertisseur.class



# -----------------------------#



# Compilation — package pif

${PACKAGE}/pif/FrequenceTable.class: ${SRC}/pif/FrequenceTable.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/FrequenceTable.java

${PACKAGE}/pif/CodeHuffman.class: ${SRC}/pif/CodeHuffman.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/CodeHuffman.java

${PACKAGE}/pif/NoeudHuffman.class: ${SRC}/pif/NoeudHuffman.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/NoeudHuffman.java

${PACKAGE}/pif/FeuilleHuffman.class: ${SRC}/pif/FeuilleHuffman.java ${PACKAGE}/pif/NoeudHuffman.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/FeuilleHuffman.java

${PACKAGE}/pif/NoeudInterneHuffman.class: ${SRC}/pif/NoeudInterneHuffman.java ${PACKAGE}/pif/NoeudHuffman.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/NoeudInterneHuffman.java

${PACKAGE}/pif/PaireLongueurValeur.class: ${SRC}/pif/PaireLongueurValeur.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/PaireLongueurValeur.java

${PACKAGE}/pif/ArbreHuffman.class: ${SRC}/pif/ArbreHuffman.java ${PACKAGE}/pif/NoeudHuffman.class ${PACKAGE}/pif/FeuilleHuffman.class ${PACKAGE}/pif/NoeudInterneHuffman.class ${PACKAGE}/pif/FrequenceTable.class ${PACKAGE}/pif/CodeHuffman.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/ArbreHuffman.java

${PACKAGE}/pif/TableCodesInitiaux.class: ${SRC}/pif/TableCodesInitiaux.java ${PACKAGE}/pif/CodeHuffman.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/TableCodesInitiaux.java

${PACKAGE}/pif/TableCodesCanoniques.class: ${SRC}/pif/TableCodesCanoniques.java ${PACKAGE}/pif/PaireLongueurValeur.class ${PACKAGE}/pif/TableCodesInitiaux.class ${PACKAGE}/pif/CodeHuffman.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/TableCodesCanoniques.java

${PACKAGE}/pif/DonneesAnalyse.class: ${SRC}/pif/DonneesAnalyse.java ${PACKAGE}/pif/FrequenceTable.class ${PACKAGE}/pif/TableCodesInitiaux.class ${PACKAGE}/pif/TableCodesCanoniques.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/DonneesAnalyse.java

${PACKAGE}/pif/LecteurBits.class: ${SRC}/pif/LecteurBits.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/LecteurBits.java

${PACKAGE}/pif/EcrivainBits.class: ${SRC}/pif/EcrivainBits.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/EcrivainBits.java

${PACKAGE}/pif/LecteurPIF.class: ${SRC}/pif/LecteurPIF.java ${PACKAGE}/pif/LecteurBits.class ${PACKAGE}/pif/CodeHuffman.class ${PACKAGE}/pif/TableCodesCanoniques.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/LecteurPIF.java

${PACKAGE}/pif/EcrivainPIF.class: ${SRC}/pif/EcrivainPIF.java ${PACKAGE}/pif/EcrivainBits.class ${PACKAGE}/pif/FrequenceTable.class ${PACKAGE}/pif/ArbreHuffman.class ${PACKAGE}/pif/TableCodesInitiaux.class ${PACKAGE}/pif/TableCodesCanoniques.class ${PACKAGE}/pif/CodeHuffman.class ${PACKAGE}/pif/DonneesAnalyse.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/pif/EcrivainPIF.java


# -----------------------------#


# Compilation — package visualisateur

${PACKAGE}/visualisateur/PanneauImage.class: ${SRC}/visualisateur/PanneauImage.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/visualisateur/PanneauImage.java

${PACKAGE}/visualisateur/FenetreVisualisateur.class: ${SRC}/visualisateur/FenetreVisualisateur.java ${PACKAGE}/visualisateur/PanneauImage.class ${PACKAGE}/pif/LecteurPIF.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/visualisateur/FenetreVisualisateur.java

${PACKAGE}/visualisateur/MainVisualisateur.class: ${SRC}/visualisateur/MainVisualisateur.java ${PACKAGE}/visualisateur/FenetreVisualisateur.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/visualisateur/MainVisualisateur.java


# -----------------------------#



# Compilation — package convertisseur

${PACKAGE}/convertisseur/SousPanneauDessin.class: ${SRC}/convertisseur/SousPanneauDessin.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/convertisseur/SousPanneauDessin.java

${PACKAGE}/convertisseur/PanneauApercu.class: ${SRC}/convertisseur/PanneauApercu.java ${PACKAGE}/convertisseur/SousPanneauDessin.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/convertisseur/PanneauApercu.java

${PACKAGE}/convertisseur/PanneauFrequences.class: ${SRC}/convertisseur/PanneauFrequences.java ${PACKAGE}/pif/FrequenceTable.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/convertisseur/PanneauFrequences.java

${PACKAGE}/convertisseur/PanneauCodesInitiaux.class: ${SRC}/convertisseur/PanneauCodesInitiaux.java ${PACKAGE}/pif/TableCodesInitiaux.class ${PACKAGE}/pif/CodeHuffman.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/convertisseur/PanneauCodesInitiaux.java

${PACKAGE}/convertisseur/PanneauCodesCanoniques.class: ${SRC}/convertisseur/PanneauCodesCanoniques.java ${PACKAGE}/pif/TableCodesCanoniques.class ${PACKAGE}/pif/CodeHuffman.class ${PACKAGE}/pif/PaireLongueurValeur.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/convertisseur/PanneauCodesCanoniques.java

${PACKAGE}/convertisseur/ControleurNavigation.class: ${SRC}/convertisseur/ControleurNavigation.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/convertisseur/ControleurNavigation.java

${PACKAGE}/convertisseur/ControleurConversion.class: ${SRC}/convertisseur/ControleurConversion.java ${PACKAGE}/pif/EcrivainPIF.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/convertisseur/ControleurConversion.java

${PACKAGE}/convertisseur/FenetreConvertisseur.class: ${SRC}/convertisseur/FenetreConvertisseur.java ${PACKAGE}/convertisseur/PanneauApercu.class ${PACKAGE}/convertisseur/PanneauFrequences.class ${PACKAGE}/convertisseur/PanneauCodesInitiaux.class ${PACKAGE}/convertisseur/PanneauCodesCanoniques.class ${PACKAGE}/convertisseur/ControleurNavigation.class ${PACKAGE}/convertisseur/ControleurConversion.class ${PACKAGE}/pif/DonneesAnalyse.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/convertisseur/FenetreConvertisseur.java

${PACKAGE}/convertisseur/MainConvertisseur.class: ${SRC}/convertisseur/MainConvertisseur.java ${PACKAGE}/convertisseur/FenetreConvertisseur.class ${PACKAGE}/pif/EcrivainPIF.class ${PACKAGE}/pif/DonneesAnalyse.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/convertisseur/MainConvertisseur.java


# Cibles supplémentaires


# Variables pour les arguments de ligne de commande

RUN_VIS_ARGS := $(filter-out run-visualisateur,$(MAKECMDGOALS))

RUN_COM_ARGS := $(filter-out run-convertisseur,$(MAKECMDGOALS))

run-visualisateur: ${VISJAR}

	${JVM} -jar ${VISJAR} $(RUN_VIS_ARGS)

run-convertisseur: ${COMJAR}

	${JVM} -jar ${COMJAR} $(RUN_COM_ARGS)

clean:

	rm -rf build

	rm -rf ${DOCDIR}

	rm -f ${VISJAR} ${COMJAR}

# Génération des fichiers .jar

jar: ${VISJAR} ${COMJAR}

${VISJAR}: ${PACKAGE}/visualisateur/MainVisualisateur.class ${PACKAGE}/visualisateur/FenetreVisualisateur.class ${PACKAGE}/visualisateur/PanneauImage.class ${PACKAGE}/pif/LecteurPIF.class ${PACKAGE}/pif/LecteurBits.class ${PACKAGE}/pif/EcrivainBits.class ${PACKAGE}/pif/FrequenceTable.class ${PACKAGE}/pif/CodeHuffman.class ${PACKAGE}/pif/NoeudHuffman.class ${PACKAGE}/pif/FeuilleHuffman.class ${PACKAGE}/pif/NoeudInterneHuffman.class ${PACKAGE}/pif/PaireLongueurValeur.class ${PACKAGE}/pif/ArbreHuffman.class ${PACKAGE}/pif/TableCodesInitiaux.class ${PACKAGE}/pif/TableCodesCanoniques.class ${PACKAGE}/pif/DonneesAnalyse.class ${PACKAGE}/pif/EcrivainPIF.class

	jar cvfm ${VISJAR} ManifestVisualisateur.MF -C build fr/iutfbleau/sae32

${COMJAR}: ${PACKAGE}/convertisseur/MainConvertisseur.class ${PACKAGE}/convertisseur/FenetreConvertisseur.class ${PACKAGE}/convertisseur/PanneauApercu.class ${PACKAGE}/convertisseur/SousPanneauDessin.class ${PACKAGE}/convertisseur/PanneauFrequences.class ${PACKAGE}/convertisseur/PanneauCodesInitiaux.class ${PACKAGE}/convertisseur/PanneauCodesCanoniques.class ${PACKAGE}/convertisseur/ControleurNavigation.class ${PACKAGE}/convertisseur/ControleurConversion.class ${PACKAGE}/pif/EcrivainPIF.class ${PACKAGE}/pif/DonneesAnalyse.class ${PACKAGE}/pif/FrequenceTable.class ${PACKAGE}/pif/CodeHuffman.class ${PACKAGE}/pif/NoeudHuffman.class ${PACKAGE}/pif/FeuilleHuffman.class ${PACKAGE}/pif/NoeudInterneHuffman.class ${PACKAGE}/pif/PaireLongueurValeur.class ${PACKAGE}/pif/ArbreHuffman.class ${PACKAGE}/pif/TableCodesInitiaux.class ${PACKAGE}/pif/TableCodesCanoniques.class ${PACKAGE}/pif/LecteurBits.class ${PACKAGE}/pif/EcrivainBits.class ${PACKAGE}/pif/LecteurPIF.class

	jar cvfm ${COMJAR} ManifestConvertisseur.MF -C build fr/iutfbleau/sae32

seedoc:

	firefox ${DOCDIR}/index.html &

# Documentation JavaDoc

javadoc:

	javadoc -d ${DOCDIR} -sourcepath src -subpackages fr.iutfbleau.sae32

.PHONY: all jar run-visualisateur run-convertisseur javadoc seedoc clean

%:

	@:
