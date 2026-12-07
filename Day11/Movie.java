class Movie {
    String movieName;
    double ticketPrice;
    int availableSeats;
    int bookedSeats;

    Movie(String movieName, double ticketPrice, int availableSeats) {
        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
        this.availableSeats = availableSeats;
        this.bookedSeats = 0;
    }

    void bookTickets(int tickets) {
        if (tickets <= 0) {
            System.out.println("Enter valid ticket count");
            return;
        }
        if (tickets <= availableSeats) {
            bookedSeats = bookedSeats + tickets;
            availableSeats = availableSeats - tickets;
            System.out.println(tickets + " tickets booked successfully");
            System.out.println("Total Amount: " + (tickets * ticketPrice));
        }
        else {
            System.out.println("Not enough available seats");
        }
    }

    void cancelTickets(int tickets) {
        if (tickets <= 0) {
            System.out.println("Enter valid ticket count");
            return;
        }
        if (tickets <= bookedSeats) {
            bookedSeats = bookedSeats - tickets;
            availableSeats = availableSeats + tickets;
            System.out.println(tickets + " tickets cancelled successfully");
        }
        else {
            System.out.println("Invalid cancellation");
        }
    }

    void displaySeats() {
        System.out.println("Movie Name: " + movieName);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("Available Seats: " + availableSeats);
        System.out.println("Booked Seats: " + bookedSeats);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {
        Movie m1 = new Movie("Pushpa 2", 200, 100);

        m1.displaySeats();

        m1.bookTickets(5);
        m1.displaySeats();

        m1.cancelTickets(2);
        m1.displaySeats();

        m1.bookTickets(150);
        m1.displaySeats();
    }
}