package abstractfactory;

public abstract class UniversityFactory {

    private static int cutoff = 180;
    public static UniversityFactory getUniversityFactory(int score) {
        if (score >= cutoff) {
            return new PublicUniversityFactory();
        } else {
            return new PrivateUniversityFactory();
        }
    }

    public abstract AdmitCard getAdmitCard(String subject) ;
}
