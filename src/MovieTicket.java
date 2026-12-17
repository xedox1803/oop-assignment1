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

public
MovieTicket(String title,int seat,double price){
    if (title == null || title.length()==0) {
        throw new
                IllegalArgumentException("Title is empty");
    }
    this.id = nextId++;
    this.title = title;
    this.seat = seat;
    this.price = price;
    this.booked = false;
    }
    public MovieTicket(String title,int seat){
    this(title,seat,2000);
    }

}