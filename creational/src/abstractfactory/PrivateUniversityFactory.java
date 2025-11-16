package abstractfactory;

public class PrivateUniversityFactory extends UniversityFactory{
    @Override
    public AdmitCard getAdmitCard(String subject) {
        switch (subject) {
            case "Math":
                return new CMUAdmitCard();
            case "Science":
                return new DMUAdmitCard();
            default:
                return null;
        }    }
}
