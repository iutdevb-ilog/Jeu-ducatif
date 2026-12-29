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
            String[] nomsSousDossiers = new String[2];
            Repertoire[] enfants = new Repertoire[2];
            enfants = genererSousDossiers(nomsRep, arbre);
            arbre.enfants[idx] = newRepertoire(("" + idx), enfants, arbre, false);
        }
        return arbre;
    }

    void algorithm(){
        afficherFichier("robotAscii.txt", "");
    }
}