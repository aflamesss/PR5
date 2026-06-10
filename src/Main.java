class AutoShop {
    private int parts = 0;

    public synchronized void addParts(int count) {
        parts += count;
        System.out.println(Thread.currentThread().getName() + " додав " + count + " деталей. Всього: " + parts);
    }

    public synchronized void useParts(int count) {
        if (parts >= count) {
            parts -= count;
            System.out.println(Thread.currentThread().getName() + " використав " + count + " деталей. Залишок: " + parts);
        } else {
            System.out.println(Thread.currentThread().getName() + " хоче взяти " + count + ", але на складі тільки " + parts + "!");
        }
    }

    public synchronized int getParts() {
        return parts;
    }
}

class Supplier extends Thread {
    private AutoShop shop;

    public Supplier(AutoShop shop) {
        this.shop = shop;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            shop.addParts(20);
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class Mechanic extends Thread {
    private AutoShop shop;

    public Mechanic(AutoShop shop) {
        this.shop = shop;
    }

    @Override
    public void run() {
        for (int i = 0; i < 7; i++) {
            shop.useParts(10);
            try {
                Thread.sleep(1200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class InventoryChecker extends Thread {
    private AutoShop shop;

    public InventoryChecker(AutoShop shop) {
        this.shop = shop;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Інвентаризація: залишок деталей = " + shop.getParts());
            try {
                Thread.sleep(600);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        AutoShop shop = new AutoShop();

        Supplier supplier = new Supplier(shop);
        Mechanic mechanic = new Mechanic(shop);
        InventoryChecker checker = new InventoryChecker(shop);

        supplier.setName("Постачальник");
        mechanic.setName("Механік");
        checker.setName("Інвентаризатор");

        supplier.start();
        mechanic.start();
        checker.start();
    }
}