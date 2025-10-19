import java.util.Comparator;

public final class Comparateurs {
    private Comparateurs() {}

    public static final Comparator<Media> MEDIA_PAR_ANNEE_DESC_PUIS_TITRE =
        Comparator
            .comparingInt(Media::getAnneePublication)
            .reversed()
            .thenComparing(Media::getTitre);

    public static final Comparator<Livre> LIVRE_PAR_AUTEUR_PUIS_TITRE =
        Comparator
            .comparing(Livre::getAuteur)
            .thenComparing(Livre::getTitre);
}


