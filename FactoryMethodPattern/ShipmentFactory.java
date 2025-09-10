package FactoryMethodPattern;

/**
 * Factory สำหรับสร้างอ็อบเจกต์ Shipment
 */

public class ShipmentFactory {
    
    public Shipment createSimpShipment(String type){
        if ("STANDARD" .equalsIgnoreCase(type)) {
            return new StandardShipment();
        }else if ("EXPESS".equalsIgnoreCase(type)) {
            return new ExpressShipment();
        }
        throw new IllegalArgumentException("Unknow");
    }
}