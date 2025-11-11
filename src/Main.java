import domain.Booking;
import domain.RoomType;
import domain.Season;
import domain.Tier;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hello world!");
        Booking booking = new Booking(1L,3, RoomType.SUITE, Tier.GOLD, Season.OFFPEAK);
        System.out.println(booking);
    }
}