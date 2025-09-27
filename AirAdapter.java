public class AirAdapter implements Booker {
    private final OldAir oldAir;

    public AirAdapter(OldAir oldAir) {
        this.oldAir = oldAir;
    }

    @Override
    public void book(String city) {
        oldAir.reserve(city);
    }
}