package DecoratorPattern;
import FactoryMethodPattern.*;;
/**
 * Abstract Decortor สำหรับห่อหุ้ม Shipment
 */
public abstract class  ShipmentDecorator implements Shipment {
    protected Shipment wrappedShipment;

    public ShipmentDecorator(Shipment wrappedShipment){ 
        this.wrappedShipment = wrappedShipment; 
    }

    public String getInfo(){
        return wrappedShipment.getInfo();
    };
    public double getCost(){
        return wrappedShipment.getCost();
    };

}