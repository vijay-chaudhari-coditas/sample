package designpatterns.v2.structural.facade;

public class Projector {
    private boolean isWhiteBoardDown;

    public void turnOn() {
        System.out.println("Projector is turned ON");
    }

    public void turnOff() {
        System.out.println("Projector is turned OFF");
    }

    public void lowerWhiteBoard() {
        if(!isWhiteBoardDown) {
            isWhiteBoardDown = true;
            System.out.println("Whiteboard is lowered");
        }
    }

    public void raiseWhiteBoard() {
        if(isWhiteBoardDown) {
            isWhiteBoardDown = false;
            System.out.println("Whiteboard is raised");
        }
    }
}
