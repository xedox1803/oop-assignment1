public class Cinema {
    private MovieTicket[]
            tickets;
    private int
            count;

    public Cinema(int size) {
        tickets = new MovieTicket[size];
        count = 0;
    }

    public void
    add(MovieTicket t ) {
        if (count == tickets.length) {
            System.out.println("Cinema is full");
        } else {
            tickets[count] = t;
            count++;
        }
    }

    public MovieTicket findById(int id) {
        for (int i = 0; i < count; i++) {
            if (tickets[i].getId() == id) {

                return
                        tickets[i];
            }
        }
        return null;
    }
}

