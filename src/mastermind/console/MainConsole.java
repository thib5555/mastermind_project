/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mastermind.console;

import java.util.ArrayList;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Evaluateur;

public class MainConsole {

    static void afficherLigne(int numero, Essai essai) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%5d   ", numero));
        for (int i = 0; i < 4; i++) {
            sb.append(essai == null ? "." : essai.getProposition().couleurA(i)).append(' ');
        }
        sb.append(String.format("  %2s  %2s",
                essai == null ? "-" : String.valueOf(essai.getResultat().getBienPlaces()),
                essai == null ? "-" : String.valueOf(essai.getResultat().getMalPlaces())));
        System.out.println(sb);
    }

    public static void main(String[] args) {
        Combinaison secret = new Combinaison("RBRV");
        ArrayList<Essai> essais = new ArrayList<>();
        for (String code : new String[]{"JJOO", "RRRR", "BRRR"}) {
            Combinaison p = new Combinaison(code);
            essais.add(new Essai(p, Evaluateur.evaluer(secret, p)));
        }

        Essai e = essais.get(1);
        System.out.println(e.getProposition().getCode() + " / "
                + e.getResultat().getBienPlaces() + " / " + e.getResultat().getMalPlaces());

        System.out.println();
        System.out.println("Essai   Proposition   BP  MP");
        for (int i = 0; i < 10; i++) {
            afficherLigne(i + 1, i < essais.size() ? essais.get(i) : null);
        }
    }
}
