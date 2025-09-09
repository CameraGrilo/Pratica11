
package pratica.pkg11;

import java.util.ArrayList;


public class Pratica11 {

    public static void main(String[] args) {
        ArrayList<String> frutas = new ArrayList<>();
        frutas.add("Laranja");
        frutas.add("Maçã");
        frutas.add("Morango");
        frutas.add("Manga");
        frutas.add("Banana");
        for(String fruta : frutas){
         System.out.println(fruta);
        }
        System.out.println("----------------------");
        frutas.add("Jaca");
        frutas.add("Pera");
        frutas.add("Abacate");
        frutas.remove(2);
        for(String fruta : frutas){
         System.out.println(fruta);
        }
    }
    
}
