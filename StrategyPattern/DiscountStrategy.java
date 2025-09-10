package StrategyPattern;
import DataModels.Order;
/**
 * Interface สำหรับกลยุทธ์ส่วนลด
 */
public interface DiscountStrategy {
    public double applyDiscount(Order order);
}