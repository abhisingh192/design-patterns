package abstractfactory;

public class PublicUniversityFactory extends UniversityFactory{
    @Override
    public AdmitCard getAdmitCard(String subject) {
        switch (subject) {
            case "Math":
                return new AMUAdmitCard();
            case "Science":
                return new BMUAdmitCard();
            default:
                return null;
        }
    }
}
