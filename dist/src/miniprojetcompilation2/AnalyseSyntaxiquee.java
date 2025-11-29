
package miniprojetcompilation2;



import java.util.List;

public class AnalyseSyntaxiquee {

    public static List<Lexeme> lexemes;
    public static int i = 0;     // le lexeme courant 
    public static int ligneErreur = -1; 
    public static boolean e = false; // vrai si une erreur a été détectée

    public static void Z() {
        i = 0;
        ligneErreur = -1; 
        e = false;
        
        Programme();
        if (!e && courant().value.equals("#") && i == lexemes.size()) {
            System.out.println("Le programme syntaxiquement Correcte");
        } else {
            System.out.println("Le programme Syntaxiquement Incorrecte");
        }
    }

    public static Lexeme courant() {
        if (i < lexemes.size()) return lexemes.get(i);
        return new Lexeme("#", "FIN", -1);
    }

    //cette methode que pour afficher lerrure dans quelle nevau
    public static void erreur() {
    int ligneCourante = courant().ligne;
    if (ligneCourante != ligneErreur) {
        System.out.print("Erreur syntaxique ligne " + ligneCourante + " : ");
        
        // Afficher tous les lexèmes de cette ligne pour que la prof voie la ligne exacte
        for (Lexeme l : lexemes) {
            if (l.ligne == ligneCourante) System.out.print(l.value + " ");
        }
        System.out.println();
        
        ligneErreur = ligneCourante;
    }
    e = true; 
    i++;
}


    
    
    
    
    
    
    
    public static void Programme() { ListeInstr(); }

    public static void ListeInstr() {
        while (i < lexemes.size() && !courant().value.equals("#")) {
            int pos = i;
            Instr();
            if (i == pos) i++;
        }
    }

    public static void Instr() {
        Lexeme l = courant();
        if (l.value.equals("for") || l.value.equals("foreach")) {
            ForInstr();
            return;
        }
        if (l.Unitelexicale.equals("IDENTIFICATEUR")) {
            i++;
            InstrPrime();
            return;
        }
        if (l.Unitelexicale.equals("FONCTION_INTEGREE")) {
            i++;
            if (courant().value.equals("(")) {
                i++;
                ListeExpr();
                if (courant().value.equals(")")) i++;
                else erreur();
            } else erreur();
            InstrOp();
            return;
        }
        erreur();
    }

    public static void InstrPrime() {
        if (courant().value.equals("=")) {
            i++; Expression();
        } else {
            InstrOp(); // opérateurs après IDENTIFICATEUR
        }
    }

    public static void InstrOp() {
        while (courant().Unitelexicale.equals("OPERATEUR")) {
            i++;
            Expression();
        }
    }

    public static void ForInstr() {
        if (courant().value.equals("for") || courant().value.equals("foreach")) i++;
        else { erreur(); return; }

        if (courant().Unitelexicale.equals("IDENTIFICATEUR")) i++;
        else { erreur(); return; }

        if (courant().value.equals("in")) i++;
        else { erreur(); return; }

        Expression();

        if (courant().value.equals(":")) i++;
        else { erreur(); return; }

        ListeInstr();
    }

    public static void Expression() {
        Lexeme l = courant();
        if (l.Unitelexicale.equals("IDENTIFICATEUR") ||
            l.Unitelexicale.equals("NOMBRE") ||
            l.Unitelexicale.equals("CHAINE")) {
            i++; InstrOp();
        } else if (l.Unitelexicale.equals("FONCTION_INTEGREE")) {
            i++;
            if (courant().value.equals("(")) {
                i++;
                ListeExpr();
                if (courant().value.equals(")")) i++;
                else erreur();
            } else erreur();
            InstrOp();
        } else erreur();
    }

    public static void ListeExpr() {
        if (courant().value.equals(")") || courant().value.equals("#")) return;
        Expression();
        ListeExprPrime();
    }

    public static void ListeExprPrime() {
        while (courant().value.equals(",")) {
            i++;
            Expression();
        }
    }
}

