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
    public void removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (tickets[i].getId() == id) {
                tickets[i] = tickets[count - 1];
                tickets[count - 1] = null;
                count--;
                return;
            }
        }
        System.out.println("Ticket " + id + " not found");
    }

    public double averagePrice() {
        if (count == 0) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum = sum + tickets[i].getPrice();
        }
        return sum / count;
    }

    public int countFree() {
        int free = 0;
        for (int i = 0; i < count; i++) {
            if (tickets[i].isFree()) {
                free++;
            }
        }
        return free;
    }

    public int getCount() {
        return count;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("Cinema is empty");
        }
        for (int i = 0; i < count; i++) {
            System.out.println(tickets[i]);
        }
    }
}

