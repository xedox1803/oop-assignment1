public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema(3);
        cinema.printAll();

        MovieTicket t1 = new MovieTicket("Dune", 5, 2500);
        MovieTicket t2 = new MovieTicket("Avatar", 10);
        MovieTicket t3 = new MovieTicket("Joker", 15, 3000);


        cinema.add(t1);
        cinema.add(t2);
        cinema.add(t3);
        cinema.add(new MovieTicket("Barbie", 20, 1500));

        cinema.printAll();
    }
}