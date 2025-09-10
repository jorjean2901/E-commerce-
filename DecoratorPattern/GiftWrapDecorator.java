package DecoratorPattern;

import FactoryMethodPattern.*;
/**
 *  Concrete Decorators: บริการห่อของขวัญ
 */
public class GiftWrapDecorator extends ShipmentDecorator  {

    public GiftWrapDecorator(Shipment wrappedShipment) {
        super(wrappedShipment);
        
    }

    public String getInfo(){
        return super.getInfo() + " + Gift Wrapped";
    };
    public double getCost(){
        return super.getCost() + 50.0;
    }
}
