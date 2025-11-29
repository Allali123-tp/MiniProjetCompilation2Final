
package miniprojetcompilation2;



public class Lexeme {
    public String value;  // le texte du lexème
    public String Unitelexicale;   // le type : IDENTIFICATEUR, MOT_CLE, NOMBRE, OPERATEUR...
    public int ligne;     // numero de ligne

    public Lexeme(String value, String Unitelexicale, int ligne) {
        this.value = value;
        this.Unitelexicale = Unitelexicale;
        this.ligne = ligne;
    }
}