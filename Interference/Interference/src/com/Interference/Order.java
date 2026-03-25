package com.Interference;

public class Order {
        int orderId;
        String orderDate;

        Order(int orderId, String orderDate) {
            this.orderId = orderId;
            this.orderDate = orderDate;
        }

        String getOrderStatus() {
            return "Order placed";
        }

        void displayInfo() {
            System.out.println("Order ID: " + orderId);
            System.out.println("Order Date: " + orderDate);
            System.out.println("Status: " + getOrderStatus());
        }
    }

    class ShippedOrder extends Order {
        String trackingNumber;

        ShippedOrder(int orderId, String orderDate, String trackingNumber) {
            super(orderId, orderDate);
            this.trackingNumber = trackingNumber;
        }

        String getOrderStatus() {
            return "Order shipped";
        }

        void displayInfo() {
            super.displayInfo();
            System.out.println("Tracking Number: " + trackingNumber);
        }
    }

    class DeliveredOrder extends ShippedOrder {
        String deliveryDate;

        DeliveredOrder(int orderId, String orderDate, String trackingNumber, String deliveryDate) {
            super(orderId, orderDate, trackingNumber);
            this.deliveryDate = deliveryDate;
        }

        String getOrderStatus() {
            return "Order delivered";
        }

        void displayInfo() {
            super.displayInfo();
            System.out.println("Delivery Date: " + deliveryDate);
        }
    }

     class RetailOrderSystem {
        public static void main(String[] args) {
            Order o = new Order(101, "2026-03-20");
            ShippedOrder s = new ShippedOrder(102, "2026-03-21", "TRK12345");
            DeliveredOrder d = new DeliveredOrder(103, "2026-03-22", "TRK67890", "2026-03-25");

            o.displayInfo();
            System.out.println();
            s.displayInfo();
            System.out.println();
            d.displayInfo();
        }
    }

