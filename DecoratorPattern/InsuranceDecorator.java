package DecoratorPattern;
import DataModels.Order;
import FactoryMethodPattern.*;
/**
 *  Concrete Decorators: บริการประกันสินค้า
 */
public class InsuranceDecorator extends ShipmentDecorator {
    private final Order order;

    public InsuranceDecorator(Shipment wrappedShipment, Order order) {
        super(wrappedShipment);
        this.order = order;
    }

    public String getInfo(){
        return super.getInfo() + " + Insurance";
    };
    public double getCost(){
        // ค่าประกัน 10% ของราคาสินค้า
        return super.getCost() + (order.getTotalPrice()*0.10);
    };


    
}