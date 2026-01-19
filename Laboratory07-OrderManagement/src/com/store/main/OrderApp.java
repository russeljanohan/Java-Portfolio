package com.store.main;
import com.store.order.*;
import java.util.ArrayList;
import java.util.Iterator;

public class OrderApp {
    public static void main(String[] args) {
        System.out.println("=== WELCOME TO ORDER APP ===");
        ArrayList<Order> orders = new ArrayList<>();
        orders.add(new OnlineOrder(101, 2500));
        orders.add(new OnlineOrder(102, 1800));
        orders.add(new OnlineOrder(103, 3200));

        for (Order order : orders) {
            order.processOrder();
            if (order instanceof OnlineOrder) {
                    ((OnlineOrder) order).pay();
            }
        }

        Iterator<Order> iterator = orders.iterator();
        while (iterator.hasNext()) {
            Order order = iterator.next();
            System.out.println(order.getOrderSummary());

            if (order.getStatus() == OrderStatus.CANCELLED) {
                iterator.remove();
            }
        }
    }
}
