package com.codeinsight.demo;

public class OrderService {

    public double calculateTotal(double price, int quantity) {

        return price * quantity;
    }

    public double applyDiscount(double amount) {

        return amount - (amount * 0.10);
    }

    public void printOrder(String orderId) {

        System.out.println("Order ID: " + orderId);
    }

    public static void main(String[] args) {

        OrderService service = new OrderService();

        double total = service.calculateTotal(500, 3);

        double finalAmount = service.applyDiscount(total);

        service.printOrder("ORD-101");

        System.out.println("Total Amount: " + total);

        System.out.println("Final Amount: " + finalAmount);
    }
}