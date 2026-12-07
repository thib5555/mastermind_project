/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.Random;

public class Verification {
    public static void main(String[] args) {
        // Test 1 : attendu R M 1 5 -1
        String c = Combinaison.COULEURS;
        System.out.println(c.charAt(0) + " " + c.charAt(5) + " " + c.indexOf('B')
                + " " + c.indexOf('M') + " " + c.indexOf('X'));

        // Test 2 : attendu true true false false false false
        System.out.println(Combinaison.estValide("r b r v"));
        System.out.println(Combinaison.estValide("RRRR"));
        System.out.println(Combinaison.estValide("RBR"));
        System.out.println(Combinaison.estValide("RBRVX"));
        System.out.println(Combinaison.estValide("R ?RV"));
        System.out.println(Combinaison.estValide(""));

        // Test 3 : attendu R B R V
        Combinaison k = new Combinaison(Combinaison.normaliser("r b r v"));
        System.out.println(k.couleurA(0) + " " + k.couleurA(1) + " "
                + k.couleurA(2) + " " + k.couleurA(3));

        // Test 4 : attendu true / true
        Combinaison x = Combinaison.tirer(new Random(12));
        Combinaison y = Combinaison.tirer(new Random(12));
        System.out.println(x.getCode().equals(y.getCode()) + " / " + Combinaison.estValide(x.getCode()));
    }
}
