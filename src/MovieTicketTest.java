public class MovieTicketTest {
    public static void main(String[] args){
       //normal
        MovieTicket t = new MovieTicket("Dune",5,2500);
       check("price is saved", t.getPrice()== 2500);
t.book();
check("booked ticket is not free",t.isFree() == false);

        Cinema c = new Cinema(2);
        c.add(new MovieTicket("A", 1, 1000));
        c.add(new MovieTicket("B", 2, 3000));
        check("average price is 2000", c.averagePrice() == 2000);

        // boundary
        check("seat 1 is ok", new MovieTicket("A", 1).getSeat() == 1);
        check("seat 100 is ok", new MovieTicket("A", 100).getSeat() == 100);
        c.add(new MovieTicket("C", 3));
        check("full cinema does not add", c.getCount() == 2);

        // invalid
        try {
            new MovieTicket("Dune", 0);
            check("seat 0 is wrong", false);
        } catch (IllegalArgumentException e) {
            check("seat 0 is wrong", true);
        }
        try {
            new MovieTicket("Dune", 5, -1);
            check("price -1 is wrong", false);
        } catch (IllegalArgumentException e) {
            check("price -1 is wrong", true);
        }
    }

    static void check(String name, boolean ok) {
        if (ok) {
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name);
        }
    }
}
