package designpatterns.v2.structural.facade;

public class HomeTheaterFacade {
    Projector projector;
    DVDPlayer dvdPlayer;
    VolumeController volumeController;

    public HomeTheaterFacade(Projector projector, DVDPlayer dvdPlayer, VolumeController volumeController) {
        this.projector = projector;
        this.dvdPlayer = dvdPlayer;
        this.volumeController = volumeController;
    }

    public void watchMovie(String name) {
        projector.lowerWhiteBoard();
        projector.turnOn();
        dvdPlayer.insertDVD();
        volumeController.serVolume(70);
        System.out.println("Movie started");
    }

    public void endMovie() {
        projector.raiseWhiteBoard();
        projector.turnOff();
        dvdPlayer.ejectDVD();
        System.out.println("Movie ended");
    }
}
