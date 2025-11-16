package facade;

public class Main {
    public static void main(String[] args) {

        DVDPlayer dvdPlayer = new DVDPlayer();
        Projector projector = new Projector();
        Light light = new Light();

        HomeTheatreFacade homeTheater = new HomeTheatreFacade(dvdPlayer, projector, light);
        homeTheater.watchMovie("Inception");
    }
}
