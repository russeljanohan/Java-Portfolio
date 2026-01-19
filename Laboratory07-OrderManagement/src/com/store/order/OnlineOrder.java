package com.store.order;
import com.store.payment.Payable;

public class OnlineOrder extends Order implements Payable {

    public OnlineOrder(int orderId, double amount) {
        super(orderId, amount);
    }

    @Override
    public void processOrder() {
        System.out.println("\nOrder("+ getOrderId()+ ") is being processed" );
    }

    @Override
    public void pay() {
        setOrderStatus(OrderStatus.PAID);
        System.out.println("\nOrder("+ getOrderId()+ ") has been paid. With the amount of " + getAmount());
    }
}
