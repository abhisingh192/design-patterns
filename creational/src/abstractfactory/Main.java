package abstractfactory;

public class Main {
    public static void main(String[] args) {

        UniversityFactory abstractFactory = UniversityFactory.getUniversityFactory(190);


        AdmitCard admitCard = abstractFactory.getAdmitCard("Math");
        admitCard.getAdmitCard();
    }
}
