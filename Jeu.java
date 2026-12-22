public class Jeu {
    private String titre;
    private boolean disponible;

    public Jeu(String titre) {
        this.titre = titre;
        this.disponible = true;
    }

    public String getTitre() {
        return titre;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void emprunter() {
        if (!disponible) {
            System.out.println("Deja emprunte : " + titre);
            return;
        }
        disponible = false;
    }

    public void rendre() { // remet le jeu en disponible apres un retour
        disponible = true;
    }

    @Override
    public String toString() {
        return titre + " [" + (disponible ? "Disponible" : "Emprunte") + "]";
    }
}
