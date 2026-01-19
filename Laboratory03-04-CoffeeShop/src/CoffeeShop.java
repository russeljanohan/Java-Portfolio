package org.example;

public class CoffeeShop {
    public static void main(String[] args) {
        Customer customer1 = new Customer("Joseph", 200);
        Customer customer2 = new Customer("Peter");
        Customer customer3 = new Customer();

        System.out.println("\nBeanBrew Coffee Shop Reward System!");

        System.out.println("\nAdding Points:");
        customer2.addPoints(150);
        customer2.addPoints(20);

        System.out.println("\nReward Redemption:");
        customer1.redeemReward();
        customer2.redeemReward();
        customer3.redeemReward();

        System.out.println("\n=== Customer Information ===");
        Customer.displayCustomerInfo(customer1);
        Customer.displayCustomerInfo(customer2);
        Customer.displayCustomerInfo(customer3);
        Customer.displayTotalCustomers();

        System.out.println("\nNew Customer:");
        Customer customer4 = new Customer("Diane", 50);
        Customer.displayCustomerInfo(customer4);
        Customer.displayTotalCustomers();

        System.out.println("\nRewards Summary:");
        System.out.println(customer1.name + " can redeem " + Customer.getAllowedRewardsRedemption(customer1) + " reward(s).");
        System.out.println(customer2.name + " can redeem " + Customer.getAllowedRewardsRedemption(customer2) + " reward(s).");
        System.out.println(customer3.name + " can redeem " + Customer.getAllowedRewardsRedemption(customer3) + " reward(s).");
        System.out.println(customer4.name + " can redeem " + Customer.getAllowedRewardsRedemption(customer4) + " reward(s).");
    }
}
