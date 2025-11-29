
package miniprojetcompilation2;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;
import java.util.ArrayList;
import java.io.InputStream;
import java.io.InputStreamReader;

public class AnalyseLexical {
    
      public static boolean MotClé(String c){
                         //declaration dun tableux de mot clés du langage phython
                          String[] motsCles = {
    "if", "else", "elif", "while","foreach", "for", "break", "continue", 
    "pass", "True", "False", "None", "and", "or", "not", "in", "is","to","def"
                        };

                    for (String m : motsCles) {
                   if (c.equals(m)) return true;
                        }
                    return false;
                   }
      
    public static boolean Identificateur(String c) {
        c = c + "#"; 
        int i, ec;
        boolean bool;
        int ef = 1; // état final
        int[][] M = {
            {1, -1, -1, -1}, 
            {1, 1, 2, -1}, 
            {1, 1, 2, -1}
        };

        i = 0; ec = 0;
       int col;
while(c.charAt(i) != '#'){
    col = Numcol(c.charAt(i));
    if(col == -1) break; // caractère interdit → arrêt
    if(M[ec][col] == -1) break; // transition invalide → arrêt
    ec = M[ec][col];
    i++;
}


        if(c.charAt(i) == '#' && ec == ef && i == c.length() - 1){
            bool = true;   // chaîne correcte
        } else {
            bool = false;  // chaîne incorrecte
        }

        return bool;
    }

    
    public static boolean Nombre(String c){
                     c = c + "#"; 
                     int i,ec;

        int ef=1;int ef2=3;
        int[][] M = {
            {1, -1,-1}, 
            {1, 2,-1}, 
            {3, -1,-1},  
            {3,-1,-1}};  
          
         i=0;
         ec=0;
         
         while(c.charAt(i) != '#' &&  M[ec][ Numcol2(c.charAt(i))] != -1){
             ec=M[ec][ Numcol2(c.charAt(i))];
             i++;
         }
           if(c.charAt(i) == '#' && (ec==ef || ec==ef2)){
              return true;
           }else{
              return false;
           }
          
    }
                     //reconaitre les Opérateurs
                    public static boolean Operateur(String s) {
                 String[] opp = { "+", "-", "*", "/", "//", "%", "**", "=", "==", "!=", "<", ">", "<=", ">=", "+=", "-=", "*=", "/=", "//=", "**="};
                 for (String op : opp) {
                 if (s.equals(op)) return true;
                  }
                    return false;
                  
                    }
                    
                    
                    
                    public static boolean FonctionIntegrée(String lex){
       String[] fonctions = {"print", "len", "input", "range"};
    for(String f : fonctions){
        if(lex.equals(f)) return true;
    }
    return false;
     }
       
                   
                   public static int NumcolString(char c, char quote) {
                    if (c == quote) return 2;      // guillemet fermant
                    else if (c == '\\') return 1;  // échappement
                    else return 0;                 // caractère normal
                 }      
                   
                 public static boolean ChaineCaractere(String c) {
        
             boolean bool;
        c = c + "#"; // marqueur de fin
        int i = 0;
        int ec = 0;  // état courant
        int ef = 2;  // état final = guillemet de fin
        char quote;
        
        if (c.charAt(0) == '"' || c.charAt(0) == '\'') quote = c.charAt(0);
        else return false;

        // Matrice des transitions : états x colonnes
        // états : 0 = début, 1 = échappement, 2 = guillemet fermé
        int[][] M = {
            {0, 1, 2},  // état 0 : caractère normal -> reste 0, '\' -> 1, guillemet -> 2
            {0, 0, -1}, // état 1 : après '\' -> n'importe quel char -> 0, guillemet interdit (-1)
            {2, 2, 2}   // état final, reste bloqué
        };

        i = 1;
        while (c.charAt(i) != '#' && ec != -1) {
            ec = M[ec][NumcolString(c.charAt(i), quote)];
            i++;
        }

        if (c.charAt(i) == '#' && ec == ef && i == c.length() - 1) 
        bool = true;
    else bool = false;

    return bool;
    }   
                 
           
                   public static int Numcol2(char c){
           int x;
           if(c>='0' && c<='9')
               x=0;
           else if (c=='.')
               x=1;
           else 
               x=2;
           return x;
       }
          
       
        
                
                
             

public static boolean MotCléRyma(String c){
    int i = 0; c = c + "#";
    if(c.charAt(i)=='R'||c.charAt(i)=='r'){
        i++; if(c.charAt(i)=='Y'||c.charAt(i)=='y'){
            i++; if(c.charAt(i)=='M'||c.charAt(i)=='m'){
                i++; if(c.charAt(i)=='A'||c.charAt(i)=='a'){
                    return true; 
           } } } } 
    return false; 
}
     

                               public static boolean MotCléAllali(String c){
    int i = 0; c = c + "#";
    if(c.charAt(i)=='A'||c.charAt(i)=='a'){
        i++; if(c.charAt(i)=='L'||c.charAt(i)=='l'){
            i++; if(c.charAt(i)=='L'||c.charAt(i)=='l'){
                i++; if(c.charAt(i)=='A'||c.charAt(i)=='a'){
                   i++;
                   if(c.charAt(i)=='L'||c.charAt(i)=='l'){
                       i++;
                        if(c.charAt(i)=='I'||c.charAt(i)=='i'){
                        return true; 
                   }
                   }
           } } } } 
    return false; 
}
     


               
               public static boolean Separateur(String s) {
             String[] sep = {"(", ")", "{", "}", "[", "]", ",", ":", ";"};
              for (String sp : sep) {
        if (s.equals(sp)) return true;
              }
           return false;
       }

   
   //on utilise cette fonction pour rreconnetre les colones de l'automate identificateur
         public static int Numcol(char c){
    if (Character.isLetter(c)) return 0; 
    else if (Character.isDigit(c)) return 1; 
    else if (c == '_') return 2;          
    else if (c == '#') return 3;           
    else return -1;                       
}

// fonction pour identifier et afficher le type d’un lexème
             public static void traiterLexeme(String lex, int ligne,List<Lexeme> lexemes) {

    if (lex.equals("")) return;

    if (MotClé(lex)) {
      
        lexemes.add(new Lexeme(lex, "MOT_CLE", ligne));
        return;
    }

    if (MotCléRyma(lex)) {
        
           lexemes.add(new Lexeme(lex, "MOT_CLE_PERSONNALISE", ligne));
        return;
    }

    if (MotCléAllali(lex)) {
        
          lexemes.add(new Lexeme(lex, "MOT_CLE_PERSONNALISE", ligne));
        return;
    }
   
       if (FonctionIntegrée(lex)) {
     
    lexemes.add(new Lexeme(lex, "FONCTION_INTEGREE", ligne));
  

    return;
    }


    if (Identificateur(lex)) {
      
        lexemes.add(new Lexeme(lex, "IDENTIFICATEUR", ligne));
        return;
    }
    if (Operateur(lex)) {
    
    lexemes.add(new Lexeme(lex, "OPERATEUR", ligne));
    return;
     }

    
    if (Nombre(lex)) {
       
        lexemes.add(new Lexeme(lex, "NOMBRE", ligne));
        return;
    }

    if (ChaineCaractere(lex)) {
        
          lexemes.add(new Lexeme(lex, "CHAINE", ligne));
        return;
    }
    if (Separateur(lex)) {
    
    lexemes.add(new Lexeme(lex, "SEPARATEUR", ligne));
    return;
}


    // ERREUR LEXICALE
    lexemes.add(new Lexeme(lex, "ERREUR", ligne));
             }

             
             

 public static void main(String[] args) {
    List<Lexeme> lexemes = new ArrayList<>();
    int ligne = 1; // numéro de ligne
    
   

    try (  
            BufferedReader br = new BufferedReader(new FileReader("src/codee.txt"))){
        
        int ch;
        String lexeme = "";

        while ((ch = br.read()) != -1) {
            char c = (char) ch;

            if (c == '"' || c == '\'') {
                if (!lexeme.equals("")) {
                    traiterLexeme(lexeme, ligne, lexemes);
                    lexeme = "";
                }

                lexeme = "" + c;
                char quote = c;
                char prev = '\0';

                while ((ch = br.read()) != -1) {
                    c = (char) ch;
                    lexeme += c;

                    if (c == '\n') ligne++; 

                    if (c == quote && prev != '\\') break;
                    prev = c;
                }

                traiterLexeme(lexeme, ligne, lexemes);
                lexeme = "";
                continue;
            }

            // gerer les COMMENTAIRES 
            if (c == '#') {
                if (!lexeme.equals("")) {
                    traiterLexeme(lexeme, ligne, lexemes);
                    lexeme = "";
                }

                while ((ch = br.read()) != -1) {
                    c = (char) ch;
                    if (c == '\n') {
                        ligne++; // incrément au bon endroit
                        break;
                    }
                }
                continue;
            }

         
            if (c == ' ' || c == '\t') {
                if (!lexeme.equals("")) {
                    traiterLexeme(lexeme, ligne, lexemes);
                    lexeme = "";
                }
                continue;
            }

            
            if (c == '\n') {
                if (!lexeme.equals("")) {
                    traiterLexeme(lexeme, ligne, lexemes);
                    lexeme = "";
                }
                ligne++; // incrément seulement ici
                continue;
            }

          
            if (Separateur("" + c)) {
                if (!lexeme.equals("")) {
                    traiterLexeme(lexeme, ligne, lexemes);
                    lexeme = "";
                }
                traiterLexeme("" + c, ligne, lexemes);
                continue;
            }

            // ---------- OPÉRATEURS ----------
            if ("+-*/%=<>!".indexOf(c) != -1) {
                if (!lexeme.equals("")) {
                    traiterLexeme(lexeme, ligne, lexemes);
                    lexeme = "";
                }

                br.mark(2); // lire pour vérifier opérateur double
                int nextCh = br.read();
                char c2 = (nextCh != -1) ? (char) nextCh : '\0';

                String op = "" + c;
                String op2 = "" + c + c2;

                if (Operateur(op2)) {
                    op = op2; 
                } else {
                    if (nextCh != -1) br.reset();
                }

                traiterLexeme(op, ligne, lexemes);
                continue;
            }

           
            lexeme += c;
        }

      
        if (!lexeme.equals("")) {
            traiterLexeme(lexeme, ligne, lexemes);
            lexeme = "";
        }

    } catch (Exception e) {
        System.err.println("ERREUR : Impossible de lire le fichier !");
        e.printStackTrace();
    }

   
 
 System.out.println("---------------------Afficher tous les lexemes-----------------");
 
 System.out.println("Lignes  |  Lunite Lexecale  | Value         ");
 
 for (Lexeme L : lexemes) {
    System.out.println(  L.Unitelexicale + " : " + L.value);
}
System.out.println("---------------- Fin du fichier ----------------\n");


 System.out.println("---------------------L'analyse Syntaxique-----------------");

AnalyseSyntaxiquee.lexemes = lexemes; // passer la liste de lexèmes
AnalyseSyntaxiquee.i = 0; 
AnalyseSyntaxiquee.Z(); // appel à la méthode Z() pour l'analyse syntaxique

   }

}

