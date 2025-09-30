
package Creational.Factory;
import Shared.Logger.Logger;


public class ShapeFactory {
    private static Logger logger = Logger.getInstance();

    
    public static Shape getShape(String shapeType) throws Exception {
        if (shapeType == null || shapeType.isEmpty()) {
            logger.warn("Attempted to create shape with empty type");
            throw new Exception("Shape type cannot be empty!"); 
        }

        switch (shapeType.toLowerCase()) {
            case "circle":
                logger.info("Creating a Circle");
                return new Circle();
            case "square":
                logger.info("Creating a Square");
                return new Square();
            case "rectangle":
                logger.info("Creating a Rectangle");
                return new Rectangle();
            default:
                logger.error("Unknown shape requested: " + shapeType);
                throw new Exception("Unknown shape: " + shapeType); 
        }
    }
}