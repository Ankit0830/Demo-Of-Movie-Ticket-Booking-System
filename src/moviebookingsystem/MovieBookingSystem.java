package moviebookingsystem;

class BookTheaterSeat 
{
    int total_Seats = 10;
   synchronized void bookSeat(int seats)
    {
        if(total_Seats >=seats)
        {
            System.out.println("SeatBooking Is Successfully :"+seats);
            total_Seats = total_Seats - seats;
            System.out.println("Currently Available Seats = "+total_Seats);
        }
        else
        {
            System.out.println("Seats is Not Available For Booking Because left Seats = "+total_Seats);
            
        }
    }
}

public class MovieBookingSystem extends Thread
{
    static BookTheaterSeat b;
    int seats;
    public void run()
    {
        b.bookSeat(seats);
    }
       
    public static void main(String[] args) 
    {
        b = new BookTheaterSeat();
        MovieBookingSystem Ankit = new MovieBookingSystem();
        Ankit.seats = 5;
        Ankit.start();
        
        MovieBookingSystem Ansh = new MovieBookingSystem();
        Ansh.seats = 6;
        Ansh.start();
    }
    
}
