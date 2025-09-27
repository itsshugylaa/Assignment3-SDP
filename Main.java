public class Main {
    public static void main(String[] args) {
        Booker newSys = new NewBooker();
        newSys.book("Paris");

        Booker oldSys = new AirAdapter(new OldAir());
        oldSys.book("Tokyo");
    }
}