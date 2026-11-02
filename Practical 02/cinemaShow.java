class CinemaShow {
    private static int totalBooked;
    private final String title;
    private final int capacity;
    private int seatsAvailable;

    public CinemaShow(String title, int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative.");
        }
        this.title = title;
        this.capacity = capacity;
        seatsAvailable = capacity;
    }

    public CinemaShow(String title) {
        this(title, 100);
    }

    public boolean book(int numberOfSeats) {
        if (numberOfSeats <= 0 || numberOfSeats > seatsAvailable) {
            return false;
        }
        seatsAvailable -= numberOfSeats;
        totalBooked += numberOfSeats;
        return true;
    }

    public void cancel(int numberOfSeats) {
        if (numberOfSeats > 0) {
            int bookedSeats = capacity - seatsAvailable;
            seatsAvailable += Math.min(numberOfSeats, bookedSeats);
        }
    }

    public int getSeatsAvailable() {
        return seatsAvailable;
    }

    public static int getTotalBooked() {
        return totalBooked;
    }

    public static void main(String[] args) {
        CinemaShow show = new CinemaShow("Evening Show", 5);
        System.out.println("Book 3: " + show.book(3) + ", seats: " + show.getSeatsAvailable());
        System.out.println("Book 4: " + show.book(4) + ", seats: " + show.getSeatsAvailable());
        show.cancel(1);
        System.out.println("Cancel 1, seats: " + show.getSeatsAvailable());
        System.out.println("Book 3: " + show.book(3) + ", seats: " + show.getSeatsAvailable());
        System.out.println("Total booked: " + getTotalBooked());
    }
}