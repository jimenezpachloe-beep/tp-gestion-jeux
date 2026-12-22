import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Jeu> catalogue = new ArrayList<>();
        catalogue.add(new Jeu("Catan"));
        catalogue.add(new Jeu("7 Wonders"));

        catalogue.get(0).emprunter();
        catalogue.get(0).emprunter();

        for (Jeu jeu : catalogue) {
            System.out.println(jeu);
        }
    }
}
