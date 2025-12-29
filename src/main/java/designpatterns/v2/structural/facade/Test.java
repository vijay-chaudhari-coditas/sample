package designpatterns.v2.structural.facade;

public class Test {
    public static void main(String[] args) {
        HomeTheaterFacade homeTheaterFacade = new HomeTheaterFacade(new Projector(), new DVDPlayer(), new VolumeController());
        homeTheaterFacade.watchMovie("Avengers");
        homeTheaterFacade.endMovie();
    }
}
