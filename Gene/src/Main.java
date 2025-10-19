import java.util.*;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        
        List<Media> catalogue = new ArrayList<>();
        Set<Membre> membres = new HashSet<>();
        Map<Membre, List<Media>> emprunts = new HashMap<>();

        
        Livre l1 = new Livre("Les Misérables", 1862, "Victor Hugo", 1488);
        Livre l2 = new Livre("Le Hobbit", 1937, "JRR Tolkien", 448);
        Livre l3 = new Livre("One Piece", 2010, "Oda", 2);
        CD cd1 = new CD("Thriller", 1982, "Michael Jackson", 42);
        CD cd2 = new CD("All Red", 2024, "Playboi Carti", 3);

        catalogue.addAll(Arrays.asList(l1, l2, l3, cd1, cd2));

        
        Membre m1 = new Membre("Alice", 1);
        Membre m2 = new Membre("Bob", 2);
        Membre m3 = new Membre("Adrien", 3);
        membres.add(m1);
        membres.add(m2);
        membres.add(m3);

        
        emprunter(emprunts, m1, l2);
        emprunter(emprunts, m1, cd1);
        emprunter(emprunts, m2, l1);
        emprunter(emprunts, m3, cd2);

        
        System.out.println("Catalogue:");
        UtilsGeneriques.afficherListe(catalogue);
        System.out.println();

        System.out.println("Membres:");
        UtilsGeneriques.afficherListe(new ArrayList<>(membres));
        System.out.println();

        System.out.println("Emprunts par membre:");
        for (Map.Entry<Membre, List<Media>> e : emprunts.entrySet()) {
            System.out.println(e.getKey() + " -> ");
            UtilsGeneriques.afficherListe(e.getValue());
        }
        System.out.println();

        
        Predicate<Media> apres2010 = m -> m.getAnneePublication() > 2010;
        List<Media> mediasApres2010 = UtilsGeneriques.filtrer(catalogue, apres2010);
        System.out.println("Médias publiés après 2010:");
        UtilsGeneriques.afficherListe(mediasApres2010);
        System.out.println();

        Predicate<Membre> nomCommenceParA = membre -> membre.getNom().startsWith("A");
        List<Membre> membresCommencantParA = UtilsGeneriques.filtrer(new ArrayList<>(membres), nomCommenceParA);
        System.out.println("Membres dont le nom commence par 'A':");
        UtilsGeneriques.afficherListe(membresCommencantParA);
        System.out.println();

        
        List<Media> copieCatalogue = new ArrayList<>(catalogue);
        copieCatalogue.sort(Comparateurs.MEDIA_PAR_ANNEE_DESC_PUIS_TITRE);
        System.out.println("Catalogue trié (année décroissante, puis titre):");
        UtilsGeneriques.afficherListe(copieCatalogue);
        System.out.println();

        List<Livre> livresSeulement = new ArrayList<>();
        for (Media media : catalogue) {
            if (media instanceof Livre) {
                livresSeulement.add((Livre) media);
            }
        }
        livresSeulement.sort(Comparateurs.LIVRE_PAR_AUTEUR_PUIS_TITRE);
        System.out.println("Livres triés (auteur, puis titre):");
        UtilsGeneriques.afficherListe(livresSeulement);
    }

    private static void emprunter(Map<Membre, List<Media>> emprunts, Membre membre, Media media) {
        emprunts.computeIfAbsent(membre, k -> new ArrayList<>()).add(media);
        membre.emprunterMedia(media);
    }
}


