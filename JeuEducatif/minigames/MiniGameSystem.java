import extensions.File;

class MiniGameSystem extends Program{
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

    Repertoire newRepertoire(String nom, Repertoire[] enfants, Repertoire parent, boolean isExit){
        Repertoire rep = new Repertoire();
        rep.nom = nom;
        rep.enfants = enfants;
        rep.parent = parent;
        rep.isExit = isExit;
        return rep;
    }

    String parcourRep(Repertoire rep){
        String parcourString = rep.nom;
        Repertoire parent = rep.parent;
        while (parent != null){
            parcourString = parent.nom + "/" + parcourString;
            parent = parent.parent;
        }
        return parcourString + "$ ";
    }

    String enfantsString(Repertoire rep){
        String enfantsString = "|";
        for (int idx=0; idx<length(rep.enfants); idx++){
            enfantsString = enfantsString + " " + rep.enfants[idx].nom + " |";
        }
        return enfantsString;
    }

    void printRepertoire(Repertoire rep){
        String parcourString = parcourRep(rep);
        String enfantsString = enfantsString(rep);
        println(parcourString);
        println(enfantsString);
    }

    Repertoire[] genererSousDossiers(String[] tabNoms, Repertoire parent){
        Repertoire[] sousDossiers = new Repertoire[2];
        for (int idx=0; idx<2; idx++){
            int idxNom = (int) (random() * length(tabNoms));
            boolean isExit = false;
            while (equals(tabNoms[idxNom], "")){
                idxNom = (idxNom + 1) % length(tabNoms);
            }
            sousDossiers[idx] = newRepertoire(tabNoms[idxNom], new Repertoire[0], parent, equals(tabNoms[idxNom], "Coeur"));
            tabNoms[idxNom] = "";
        }
        return sousDossiers;
    }

    Repertoire genererArbre(){
        Repertoire arbre = newRepertoire("root", new Repertoire[3], null, false);
        String[] nomsRep = new String[]{"Coeur", "GPU", "CPU", "RAM", "Disque dur", "clé USB"}; 
        for (int idx=0; idx<3; idx++){
            Repertoire[] enfants = new Repertoire[2];
            arbre.enfants[idx] = newRepertoire(("" + idx), null, arbre, false);
            enfants = genererSousDossiers(nomsRep, arbre.enfants[idx]);
            arbre.enfants[idx].enfants = enfants;
        }
        return arbre;
    }

    String[] analyseCommande(String comm, Repertoire rep){
        String cible = "";
        String newComm = "";
        int idx = 0;
        while (idx<length(comm) && charAt(comm, idx) != ' '){
            newComm = newComm + charAt(comm, idx);
            idx = idx + 1;
        }
        idx = idx + 1;
        while(idx<length(comm)){
            cible = cible + charAt(comm, idx);
            idx = idx + 1;
        }
        return new String[]{newComm, cible};
    }

    Repertoire cdCommande(String cibleDoss, Repertoire rep){
        Repertoire newRep = rep;
        if (equals(cibleDoss, "..")){
            newRep = rep.parent;
        }else{
            int idx = 0;
            boolean isFind = false;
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

    Repertoire getRepertoire(Repertoire rep, String nomRep){
        Repertoire tarRep = rep;
        for (int idx=0; idx<length(rep.enfants); idx++){
            if (equals(rep.enfants[idx].nom, nomRep)){
                tarRep = rep.enfants[idx];
            }
        }
        return tarRep;
    }

    void lsCommande(Repertoire rep, String cible){
        if (equals(cible, "")){
            println(enfantsString(rep));
        }else{
            Repertoire target = getRepertoire(rep, cible);
            println(enfantsString(target));
        }
    }

    Repertoire executeCommande(String comm, Repertoire rep){
        String[] resultat = analyseCommande(comm, rep);
        String commande = resultat[0];
        String cible = resultat[1];
        Repertoire newRep = rep;
        if (equals(commande, "cd")){
            newRep = cdCommande(cible, rep);
        }else if (equals(commande, "ls")){
            lsCommande(rep, cible);
        }
        return newRep;
    }

    void algorithm(){
        Repertoire arbre = genererArbre();
        Repertoire repertoireActuel = arbre;
        while (repertoireActuel.isExit != true){
            print(parcourRep(repertoireActuel));
            String commande = readString();
            repertoireActuel = executeCommande(commande, repertoireActuel);
        }
    }
}
