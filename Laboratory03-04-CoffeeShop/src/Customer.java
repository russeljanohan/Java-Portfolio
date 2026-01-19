package org.example;

public class Customer {
    public String name;
    private int points;
    private static int totalCustomers = 0;

    public Customer() {
        this.name = "Unknown";
        this.points = 0;
        ++totalCustomers;
    }

    public Customer(String name) {
        this.name = name;
        this.points = 0;
        ++totalCustomers;
    }

    public Customer(String name, int points) {
        this.name = name;
        this.points = points;
        ++totalCustomers;
    }

    public void addPoints(int earnedPoints) {
        this.points += earnedPoints;
        System.out.println(this.name + " earned " + earnedPoints + " points. Total points: " + this.points);
    }

    public void redeemReward() {
        if (this.points >= 100) {
            this.points -= 100;
            System.out.println("Congratulations " + this.name + "! You redeemed a free drink! Remaining points: " + this.points);
        } else {
            System.out.println(this.name + " does not have enough points to redeem a drink.");
        }
    }

    public static void displayCustomerInfo(Customer c) {
        System.out.println("Name: " + c.name + "\nPoints: " + c.points);
        System.out.println("----------------------------");
    }

    public static void displayTotalCustomers() {
        System.out.println("Total Registered Customers: " + totalCustomers);
    }

    public static int getAllowedRewardsRedemption(Customer c) {
        return c.points / 100;
    }

}
