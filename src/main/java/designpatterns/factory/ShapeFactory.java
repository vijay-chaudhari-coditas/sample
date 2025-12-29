package designpatterns.factory;

public class ShapeFactory {
    Shape getShape(String shapeName) {
        switch (shapeName) {
            case "circle":
                return new Circle();
            case "rectangle":
                return new Rectangle();
            case "square":
                return new Square();
            default:
                return null;
        }
    }
}
