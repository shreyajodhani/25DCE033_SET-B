package kitchen.app;

import kitchen.model.*;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        DaySales sales = new DaySales();

        String dineItems[] = {"Pizza", "Soup", "Sushi", "Pasta"};

        String onlineItems[] = {"Soup", "Pasta", "Burger", "Pizza"};

        Counter counters[] = new Counter[2];

        counters[0] = new DineInCounter(dineItems, sales);
        counters[1] = new OnlineCounter(onlineItems, sales);

        Thread t1 = new Thread(counters[0], counters[0].getName());
        Thread t2 = new Thread(counters[1], counters[1].getName());

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("---- Day summary ----");

        for (int i = 0; i < counters.length; i++) {

            System.out.println(
                counters[i].getName() + ": "
                + counters[i].getBills() + " bill(s), "
                + counters[i].getRejected() + " rejected, Rs. "
                + counters[i].getAmount()
            );
        }

        int totalRejected = counters[0].getRejected()
                          + counters[1].getRejected();

        System.out.println("Total bills: " + sales.getBillCount());

        System.out.println("Rejected: " + totalRejected);

        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}