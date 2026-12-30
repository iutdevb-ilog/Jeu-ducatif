import extensions.File;

class MiniGameSystem extends Program{

    // ---------------- Fonctions d'affichage de Sprites ---------------- //

    int maxLargeurFichier(String nomFichier){
        File newFichier = newFile(nomFichier);
        int maxLargeur = 0;
        while(ready(newFichier)){
            String ligne = readLine(newFichier);
            int largeurLigne = length(ligne);
            if (largeurLigne > maxLargeur){
                maxLargeur = largeurLigne;
            }
        }
        return maxLargeur;
    }
    
    int maxHauteurFichier(String nomFichier){
        File newFichier = newFile(nomFichier);
        int maxHauteur = 0;
        while(ready(newFichier)){
            readLine(newFichier);
            maxHauteur = maxHauteur + 1;
        }
        return maxHauteur;
    }

    void afficherFichier(String mainSpritePath, String BGSpritePath){
        File mainSprite = newFile(mainSpritePath);
        if (BGSpritePath == ""){
            while (ready(mainSprite)){
                println(readLine(mainSprite));
            }
        }else{
        File BGSprite = newFile(BGSpritePath);
        int spriteLarg = maxLargeurFichier(mainSpritePath);
        int spriteHaut = maxHauteurFichier(mainSpritePath);
        int BGLarg = maxLargeurFichier(BGSpritePath);
        int BGHaut = maxHauteurFichier(BGSpritePath);
        for (int idx=0; idx< (int) (BGHaut/2 - spriteHaut/2); idx++){
            String line = readLine(BGSprite);
            println(line);
        }
        for (int idx2=0; idx2<spriteHaut; idx2++){
            String lineSprite = readLine(mainSprite);
            String lineBG = readLine(BGSprite);
            String newLine = "";
            int idxLarg = 0;
            while (idxLarg < (int) (BGLarg/2 - spriteLarg/2)){
                newLine = newLine + charAt(lineBG, idxLarg);
                idxLarg = idxLarg + 1;
            }
            newLine = newLine + lineSprite;
            idxLarg = idxLarg + spriteLarg - (spriteLarg - length(lineSprite));
            while (idxLarg < (int) length(lineBG)){
                newLine = newLine + charAt(lineBG, idxLarg);
                idxLarg = idxLarg + 1;
            }
            println(newLine);
        }
        while (ready(BGSprite)){
            println(readLine(BGSprite));
        }
        }

        
        
    }

    // ---------------------- Fonctions de mini jeu --------------------- //

    Repertoire newRepertoire(String nom, Repertoire[] enfants, Repertoire parent){
        Repertoire rep = new Repertoire();
        rep.nom = nom;
        rep.enfants = enfants;
        rep.parent = parent;
        return rep;
    }

    void printRepertoire(Repertoire rep){
        println(parcourRep(rep));
        println(enfantsString(rep));
    }

    String parcourRep(Repertoire rep){
        // Renvoie une chaine de caractère du chemin du répertoire à partir de la racine de l'arbre

        String parcourString = rep.nom; // Initialisation du résultat
        Repertoire parent = rep.parent; // initialisation du répertoire parent de rep

        // parcours des parents de chaque répertoire parent de rep
        while (parent != null){
            parcourString = parent.nom + "/" + parcourString; // Ajout du nom du parent au résultat
            parent = parent.parent; // On passe au parent suivant
        }

        return parcourString + "$ ";
    }

    String enfantsString(Repertoire rep){
        // Renvoie une chaine de caractère des enfants d'un répertoire

        String enfantsString = "|"; // Initialisation du résultat

        // Parcours des enfants de rep
        for (int idx=0; idx<length(rep.enfants); idx++){
            enfantsString = enfantsString + " " + rep.enfants[idx].nom + " |"; // Ajout du nom de l'enfant au resultat
        }

        return enfantsString;
    }


    Repertoire[] genererSousDossiers(String[] tabNoms, Repertoire parent, int nombre){
        // Renvoie un tableau de taille nombre contenant des répertoires sans enfants et
        // les nomme à partir d'un nom de "tabNoms"

        Repertoire[] sousDossiers = new Repertoire[nombre]; // Initialisation des sous-dossiers

        // Attribution de nom à chaque sousDossiers
        for (int idx=0; idx<nombre; idx++){
            int idxNom = (int) (random() * length(tabNoms)); // Initialisation + attribution d'un index aléatoire compris dans "tabNoms"

            // Tant que tabNoms[idxnom] est vide, on passe à l'index suivant
            while (equals(tabNoms[idxNom], "")){
                idxNom = (idxNom + 1) % length(tabNoms);
            }

            sousDossiers[idx] = newRepertoire(tabNoms[idxNom], new Repertoire[0], parent); // Attribution d'un répertoire avec un nom unique
            tabNoms[idxNom] = ""; // Suppression du nom présent à l'index "idxNom"
        }

        return sousDossiers;
    }

    boolean isCoeur(Repertoire rep){
        // Vérifie si le nom de rep est "Coeur"
        return equals(rep.nom, "Coeur");
    }

    Repertoire genererArbre(){
        Repertoire arbre = newRepertoire("root", new Repertoire[3], null); // Initialisation de l'arbre avec trois sous-répertoires
        String[] nomsRep = new String[]{"Coeur", "GPU", "CPU", "RAM", "Disque dur", "clé USB"}; // Initialisation des noms des sous-sous-dossiers

        // Attributions des enfants à chaque répertoire de l'arbre (y compris)
        for (int idx=0; idx<3; idx++){
            Repertoire[] enfants = new Repertoire[2]; // Initialisation des Répertoires enfants
            arbre.enfants[idx] = newRepertoire(("" + idx), null, arbre); // Attribution d'un répertoire sans enfants dans un emplacement enfant de l'arbre
            enfants = genererSousDossiers(nomsRep, arbre.enfants[idx], 2); // Création de 2 répertoires à partir des noms restants dans nomRep
            arbre.enfants[idx].enfants = enfants; // Attribution des enfants dans le répertoire enfant à arbre d'index idx
        }

        return arbre;
    }

    String[] analyseCommande(String comm){
        // Sépare et renvoie la commande + la cible

        String cible = ""; // Initialisation de la cible
        String newComm = ""; // Initialisation de la commande brute
        int idx = 0; // Initialisation de l'index de la commande

        // Parcours du premier mot de la commande (avant le 1er " ")
        while (idx<length(comm) && charAt(comm, idx) != ' '){
            newComm = newComm + charAt(comm, idx);
            idx = idx + 1;
        }

        idx = idx + 1; // Avance de 1 caractère pour passer au mot suivant

        // Parcours du reste de la commande (cible)
        while(idx<length(comm)){
            cible = cible + charAt(comm, idx);
            idx = idx + 1;
        }

        return new String[]{newComm, cible};
    }

    Repertoire cdCommande(String cibleDoss, Repertoire rep){
        // Renvoie le répertoire cible
        Repertoire newRep = rep;

        // Si cible est le parent
        if (equals(cibleDoss, "..") && rep.parent != null){
            newRep = rep.parent;
        }
        // Si cible est enfant
        else{
            int idx = 0;
            boolean isFind = false;
            // Parcours des enfants de rep pour trouver cibleDoss
            while (idx<length(rep.enfants) && isFind == false){
                if (equals(rep.enfants[idx].nom, cibleDoss)){
                    newRep = rep.enfants[idx];
                    isFind = true;
                }
                idx = idx + 1;
            }
        }

        return newRep;
    }

    Repertoire getRepertoireEnfant(Repertoire rep, String nomEnfant){
        // Renvoie le répertoire nommé nomRep si nomRep est un enfant de rep
        // Sinon renvoie rep

        Repertoire tarRep = rep;
        int idx = 0;
        boolean isFind = false;

        // Parcours et vérification des enfants de rep
        while (idx<length(rep.enfants) && isFind != true){
            if (equals(rep.enfants[idx].nom, nomEnfant)){
                tarRep = rep.enfants[idx];
                isFind = true;
            }
            idx = idx + 1;
        }

        return tarRep;
    }

    void lsCommande(String cible, Repertoire rep){
        println();
        // Affichage des enfants du rep actuel
        if (equals(cible, "")){
            println(enfantsString(rep));
        }
        // Affichage des enfants du rep cible
        else{
            Repertoire target = getRepertoireEnfant(rep, cible); // Récupère le répertoire cible
            println(enfantsString(target));
        }
        println();
    }

    Repertoire executeCommande(String comm, Repertoire rep){
        // Séparation puis attribution de la commande brute et de la cible
        String[] resultat = analyseCommande(comm); 
        String commande = resultat[0];
        String cible = resultat[1];

        Repertoire newRep = rep;

        // Exécution de la commande + modification du répertoire
        if (equals(commande, "cd")){
            newRep = cdCommande(cible, rep);
        }else if (equals(commande, "ls")){
            lsCommande(cible, rep);
        }else{
            println("commande inconnue, Entrez 'help' pour un rappel des commandes!");
        }

        return newRep;
    }

    void algorithm(){
        final Repertoire arbre = genererArbre(); // Initialisation de l'arborescence des fichiers du robot
        Repertoire repertoireActuel = arbre; // Initialisation de la position du joueur.euse

        // Affichage de l'objectif 
        println("\nObjectif : Trouvez et entrez dans le répertoire contenant le coeur du robot grâce à 'cd', 'ls' et 'help'\n");

        // Phase de déplacement vers le "Coeur"
        while (isCoeur(repertoireActuel) != true){
            print(parcourRep(repertoireActuel)); // Affichage de la position actuelle
            String commande = readString(); // Entrée d'une commande
            repertoireActuel = executeCommande(commande, repertoireActuel); // Execution de la commande entrée et màj duu rep actuel
        }

        // Phase de suppression du "Coeur"
        String rmComm = "";
        do{
            print("Entrez la commande pour supprimer le coeur du robot : ");
            rmComm = readString();
        }while(equals(rmComm, "rm") != true); // Vérifie si commande entrée est "rm"

        // Fin du mini jeu
        println("Coeur supprimé avec succès !!!\nRobot éliminé, Vous pouvez passer à l'étage suivant!!");
    }
}
