import extensions.File;
class MainAffichageJeu extends Program {
    //Debut des fonction affichage
    final int RED = 0;
    final int GREEN  = 1;
    final int BLUE  = 2;
    final String CODES  = "NBrvbojg";
    final String COLORS = "000000000255255255255000000000255000000000255238110000245235155112128144";
        
    int charToInt(char digit) {
        return (int) digit - 48;
    }


    String toString(int primaryColor) {
        String res = "";
        if (primaryColor<100 && primaryColor>9) {
            res = "0";
        } else if (primaryColor<10) {
            res = "00";
        }
        res = res + primaryColor;
        return res;
    }

        
    String color(int red, int green, int blue) {
        return toString(red)+toString(green)+toString(blue);
    }

        
    int primaryColorToInt(String primaryColor) {
        return stringToInt(primaryColor);
    }

        
    int primaryColorIndex(int primaryColor) {
        return primaryColor*3;
    }

        
    int get(String color, int primaryColor) {
        return primaryColorToInt(substring(color, primaryColorIndex(primaryColor), primaryColorIndex(primaryColor)+3));
    }

        
    String set(String color, int primaryColor, int valeur) {
        String res = "";
        for (int i = 0; i<length(color); i++) {
            if (i>=primaryColorIndex(primaryColor) && i<=primaryColorIndex(primaryColor)+2) {
                res = res + valeur;
            } else {
                res = res + substring(color, i, i+1);
            }
        }
        return res;
    }

    int size(String image) {
        return sqrt(length(image)/9);
    }

    String get(String image, int line, int column) {
        return substring(image, ((line*9)*size(image))+9*column, (((line*9)*size(image))+9*column)+9);
    }


    String generate(int size, int r, int g, int b, int stepR, int stepG, int stepB) {
        String image = "";
        for (int i=0; i<size; i++) {
            if (i!=0) {
                r = (r+stepR)%255;
                g = (g+stepG)%255;
                b = (b+stepB)%255;
            }
            for (int y=0; y<size; y++) {
                image = image + toString(r) + toString(g) + toString(b);
            }
        }
        return image;
    }


    void show(String image) {
        for (int i = 0; i < size(image); i++) {
            for (int y = 0; y < size(image); y++) {
                String color = get(image, i, y);
                String ansi = rgb(get(color, RED), get(color, GREEN), get(color, BLUE), false);
                print(ansi + ' ');
            }
            println(RESET);
        }
    }

    int getColorIndex(String codes, char lettre) {
        for (int i=0; i<length(codes); i++) {
            if (charAt(codes, i)==lettre) {
                return i;
            }
        }
        return -1;
    }


    String getColorForCode(String codes, String colors, char letter) {
        if (getColorIndex(codes, letter)!=-1) {
            int indice = getColorIndex(codes, letter);
            return substring(colors, indice*9, (indice*9)+9);
        }
        return "";
    }


    String convert(String codes, String colors, String imageAsCharColors) {
        String res = "";
        for (int i=0; i<length(imageAsCharColors); i++) {
            if (getColorIndex(codes, charAt(imageAsCharColors, i))!=-1) {
                res = res + getColorForCode(codes, colors, charAt(imageAsCharColors, i));
            } else {
                res = "";
                res = res + i;
                return res;
            }
        }
        return res;
    }
    
    //Fin des fonctions d'affichage

    //Fonction de manipulation de fichier pour les salles
    final String Salles = "salles.txt";
    String lecture_fichier(String nom) {
        String res = "";
        String concat = "";
        File f = newFile(Salles);
        while(ready(f)) {
            concat = readLine(f);
            res = res + concat;
        }
        return res;
    }

    String random_salles(String fichier) {
        String fichier_lu = lecture_fichier(fichier);
        int compteur = 0;
        for (int i=0; i<length(fichier_lu); i++){
            if (charAt(fichier_lu, i)=='0'){
                compteur++;
            }
        }
        int rdm = random(0, compteur);
        return substring(fichier_lu, (rdm*100)+(rdm), ((rdm*100)+(rdm))+100);
    }
    
    Room newRoom(boolean isExit, int nbEnemy, int posx, int posy){
        Room r = new Room();
        r.isExit = isExit;
        r.nbEnemy = nbEnemy;
        r.pos[0] = posx;
        r.pos[1] = posy;
        r.affichage = random_salles(Salles);
        return r;
    }

    //Rajouter des fonctions de test

    String toStringRoom(Room r){
        return "exit:"+r.isExit+"\nenemies:"+r.nbEnemy+"\ncoordonnées:"+r.pos[0]+"x "+r.pos[1]+"y\n";
    }

    //Rajouter des fonctions de test

    String toStringFloor(Floor f) {
        String res = "";
        for (int i = 0; i<length(f.rooms); i++) {
            for (int pasi = 0; pasi<length(f.rooms[i]); pasi++) {
                if (f.rooms[i][pasi] != null){
                    res = res + toStringRoom(f.rooms[i][pasi]);
                } else {
                    return res;
                }
            }
        }
        return res;
    }

    //Rajouter des fonctions de test

    String printMap(Floor f) {
        String res = "";
        for (int i = 0; i<length(f.rooms); i++) {
            for (int pasi=0; pasi<length(f.rooms[i]); pasi++) {
                if (f.rooms[i][pasi] != null){
                    res = res + " X";
                } else {
                    res = res +" O";
                }
            }
            res = res +"\n";
        }
        return res;
    }

    //Rajouter des fonctions de test

    Floor newrandomFloor(){
        Floor f = new Floor();
        return f;
    }

    //Rajouter des fonctions de test

    /*void algorithm(){
        Floor niv1 = newrandomFloor();
        int rdm;
        for (int i =0; i<length(niv1.rooms); i++) {
            for (int pasi=0; pasi<length(niv1.rooms[i]); pasi++) {
                rdm = random(0,1);
                if (rdm==1) {
                    niv1.rooms[i][pasi] = newRoom(true, 5, 0, 0);
                }
            }
        }
        println(toStringFloor(niv1));
        println(printMap(niv1));
    }*/

   void algorithm() {
        /*final String CITROUILLE = "255255255255255255255255255255255255255255255070180040000140030255255255255255255255255255255255255255255255255255255255255255070180040070180040255255255255255255255255255255255255255255255255255255238110000245235155238110000238110000245235155238110000255255255255255255255255255238110000238110000245235155238110000238110000245235155238110000238110000255255255238110000245235155000000000000000000238110000238110000000000000000000000245235155238110000238110000245235155000000000000000000238110000238110000000000000000000000245235155238110000238110000238110000000000000238110000000000000000000000238110000000000000238110000238110000238110000000000000000000000000000000238110000238110000000000000000000000000000000238110000255255255238110000245235155000000000000000000000000000000000000245235155238110000255255255255255255255255255238110000245235155238110000238110000245235155238110000255255255255255255";
        show(CITROUILLE);
        println();*/
        
        // La même citrouille avec le nouveau codage, toujours dur pour les humains, sauf les informaticien.nes ;)
        Room test = newRoom(true, 0, 0, 0);
        show(convert(CODES, COLORS, test.affichage));
        //println(convert(CODES, COLORS, test.affichage));
        println();
        println(test.affichage);
   }
}