import extensions.CSVFile;

class Quizz extends Program{
    
    final String[] Qfiles = new String[]{
            "ListeQuestions.csv"
    };

    // ------------------------------------------------------------- //
    // ------------------- Fonctions utilisables ------------------- //
    // ------------------------------------------------------------- //

    Question newQuestion(String question, String[] choix, String solution){
        Question q = new Question();
        q.question = question;
        q.choix = choix;
        q.solution = solution;
        return q;
    }

    Question pickRandomQuestion(CSVFile fichier){
        // Choisi une ligne au hasard correspondant à une vrai question (ligne 1 supprimer car modèle de question)
        int ligne = (int) (rowCount(fichier) * random()) % (rowCount(fichier) - 1) + 1;
        // Attribution des variables et création de la question
        String question = getCell(fichier, ligne, 0);
        String[] choix = new String[]{
            getCell(fichier, ligne, 1),
            getCell(fichier, ligne, 2),
            getCell(fichier, ligne, 3),
        };
        String reponse = getCell(fichier, ligne, 1);
        return newQuestion(question, choix, reponse);
    }

    int pickIndexRandom(int[] tab){
        // Renvoie un index aléatoire entre 0 et length(tab)-1
        return (int) (length(tab) * random());
    }

    void afficherQuestion(Question q){
        println(q.question);
    }

    void afficherChoix(String[] tab){
        String resultat = "| ";
        for (int idx=0; idx<3; idx++){
            resultat = resultat + idx + " : " +  tab[idx] + " | ";
        }
        println(resultat);
        print("Entrez le numéro de la réponse : ");
    }

    String[] randomiserOrdreChoix(Question q){
        final int nbChoix = 3; // Nombre de choix d'une question
        int[] idxRestants = new int[]{0,1,2}; // Index des choix disponible dans q.choix (si -1 -> choix déjà présent dans newChoix)
        String[] newChoix = new String[3]; // q.choix dans un ordre aléatoire

        // Ajout des trois choix dans newChoix dans un ordre aléatoire
        for (int idx=0; idx<nbChoix; idx++){
            int idxchoix = pickIndexRandom(idxRestants); // Index d'un choix aléatoire

            // tant que idxRestants[idxChoix] n'est pas disponible on passe à l'index suivant
            while (idxRestants[idxchoix] == -1){
                idxchoix = (idxchoix + 1 ) % 3;
            }

            // On rend idxRestant[idxChoix] indisponible en lui attribuant -1
            idxRestants[idxchoix] = -1; 
            newChoix[idx] = q.choix[idxchoix];
        }
        return newChoix;
    }

    boolean verification(Question q, String[] choix, int idxReponse){
        return equals(q.solution,choix[idxReponse]);
    }
    
    // ------------------------------------------------------ //
    // ------------------- Fonctions test ------------------- //
    // ------------------------------------------------------ //

    void testVerification(){
        Question q = newQuestion("une question au pif", new String[3], "reponse");
        assertEquals(q.solution, "reponse");
    }

    // ------------------------------------------------------------ //
    // ------------------- Algorithme principal ------------------- //
    // ------------------------------------------------------------ //

    void algorithm() {
        CSVFile fichier = loadCSV(Qfiles[0]); // Chargement du fichier de questions
        int vies = 3;
        while (vies > 0){
            println();
            println("--------------------------------------");
            println();
            Question currQuestion = pickRandomQuestion(fichier);
            String[] newChoix = randomiserOrdreChoix(currQuestion);
            int reponse;
            do{
                afficherQuestion(currQuestion);
                afficherChoix(newChoix);
                reponse = readInt();
            }while(reponse >= 3 || reponse < 0);
            if (verification(currQuestion, newChoix, reponse)){
                println("Bonne réponse!");
            }else{
                vies = vies - 1;
                println("Perdu! Il vous reste : " + vies + " pv");
            }
            println();
            println("--------------------------------------");
            println();
        }
        
    }

}