package FactoryMethodPattern;

/**
 * Concreat Product : การจัดส่งแบบมาตรฐาน
 */
public class StandardShipment implements Shipment{

    @Override
    public String getInfo() {
        return "Standard Derivery" ;
    }

    @Override
    public double getCost() {
        return 50.0 ;
    }
    
}