package facade;

public class HomeTheatreFacade {

    private DVDPlayer dvdPlayer;
    private Projector projector;
    private Light light;

    public HomeTheatreFacade(DVDPlayer dvdPlayer, Projector projector, Light light) {
        this.dvdPlayer = dvdPlayer;
        this.projector = projector;
        this.light = light;
    }

    public void watchMovie(String movie) {
        System.out.println("Get ready to watch a movie...");
        light.dim();
        projector.on();
        dvdPlayer.on();
        dvdPlayer.play(movie);
    }
}
