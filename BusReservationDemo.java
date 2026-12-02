class BusReservation {
    boolean seatAvailable = true;

    void bookSeat() {
        if (seatAvailable) {
            System.out.println(Thread.currentThread().getName()
                    + " is checking the seat");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatAvailable = false;
            System.out.println(Thread.currentThread().getName()
                    + " booked the seat");
        } else {
            System.out.println("Seat already booked");
        }
    }


    synchronized void bookSeatSafe() {
        if (seatAvailable) {
            seatAvailable = false;
            System.out.println(Thread.currentThread().getName()
                    + " booked the seat safely");
        } else {
            System.out.println("Seat already booked");
        }
    }
}

public class BusReservationDemo {
    public static void main(String[] args)
            throws InterruptedException {

        BusReservation bus = new BusReservation();

        System.out.println("Without Synchronization:");

        Thread t1 = new Thread(() -> bus.bookSeat(), "Customer 1");
        Thread t2 = new Thread(() -> bus.bookSeat(), "Customer 2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        bus.seatAvailable = true;

        System.out.println("\nWith Synchronization:");

        Thread t3 = new Thread(() -> bus.bookSeatSafe(), "Customer 1");
        Thread t4 = new Thread(() -> bus.bookSeatSafe(), "Customer 2");

        t3.start();
        t4.start();
    }
}

