package ObserverPattern;
import DataModels.*;
/**
 * Interface: (Observer) สำหรับผู้สังเกตการณ์
 */
public interface OrderObserver {

    public void update(Order order);


}