public class NewBooker implements Booker {
    @Override
    public void book(String city) {
        System.out.println("New system: Ticket booked to " + city);
    }
}