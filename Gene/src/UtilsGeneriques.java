import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public final class UtilsGeneriques {
    private UtilsGeneriques() {}

    public static <T> void afficherListe(List<T> liste) {
        for (T element : liste) {
            System.out.println(String.valueOf(element));
        }
    }

    public static <T> List<T> filtrer(List<T> liste, Predicate<T> critere) {
        List<T> resultat = new ArrayList<>();
        for (T element : liste) {
            if (critere.test(element)) {
                resultat.add(element);
            }
        }
        return resultat;
    }
}


