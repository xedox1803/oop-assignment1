public class MovieTicket {
    private static
    int nextId = 1;

    private int
            id;
    private String
            title;
    private int
            seat;
    private double
            price;
    private
    boolean booked;

    public MovieTicket(String title, int seat, double price) {
        if (title == null || title.length() == 0) {
            throw new
                    IllegalArgumentException("Title is empty");
        }
        this.id = nextId++;
        this.title = title;
        setSeat(seat);
        setPrice(price);
        this.booked = false;
    }

    public MovieTicket(String title, int seat) {
        this(title, seat, 2000);
    }

    public int getId() {
        return
                id;
    }

    public String
    getTitle() {
        return
                title;
    }

    public int
    getSeat() {
        return
                seat;
    }

    public double
    getPrice() {
        return
                price;
    }

    public void
    setSeat(int seat) {
        if ((seat < 1 || seat > 100)) {
            throw new IllegalArgumentException("Wrong seat");
        }
        this.seat = seat;
    }

    public void
    setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Wrong price");
        }
        this.price =
                price;
    }
    public void
    book() {
        if (booked) {
            System.out.println("Already booked");
        } else {
            booked = true;
        }
    }
    public void
    cancel() {
        booked =
                false;
    }
    public
    boolean isFree() {
        return
                !booked;
    }
    @Override
    public String toString() {
        return "Ticket #" + id + " " + title + " seat " + seat + " price " + price + " booked " + booked;
    }

}

