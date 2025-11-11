import domain.Booking;
import domain.RoomType;
import domain.Season;
import domain.Tier;
import factory.*;

public class Main {

    public static void main(String[] args) {
        // 분기 쓰지 말라고 하셨는데 지정하신 메서드에서 티어 받는거 보고 어쩔수 없다고 생각해서 일단 그 부분에는 분기 썼고 추상 팩토리로 구현했습니다.
        // 메인에서는 펙토리만 받아서 값을 반환해 줍니다.
        System.out.println("골+솔더?");
        Booking booking1 = new Booking(1L,1, RoomType.DELUXE, Tier.GOLD, Season.SHOULDER);
        System.out.println(booking1);
        PricingEngine engine1 =new PricingEngine(new ShoulderFactory());
        System.out.println(engine1.quote(booking1));

        System.out.println("골드+롱타임");
        Booking booking2 = new Booking(2L,31,RoomType.DELUXE,Tier.GOLD,Season.LONGSTAY);
        System.out.println(booking2);
        PricingEngine engine2 =new PricingEngine(new LongStayFactory());
        System.out.println(engine2.quote(booking2));

        System.out.println("골드+롱타임보다 이틀적은데 가격은 더 높은..");
        Booking booking3 = new Booking(3L,29,RoomType.DELUXE,Tier.GOLD,Season.LONGSTAY);
        System.out.println(booking3);
        System.out.println(engine2.quote(booking3));

        System.out.println("실버+피크");
        Booking booking4 = new Booking(2L,1,RoomType.DELUXE,Tier.GOLD,Season.PEAK);
        System.out.println(booking4);
        PricingEngine engine3 =new PricingEngine(new PeakSeasonFactory());
        System.out.println(engine3.quote(booking4));

        System.out.println("디폴트 + 논피크");
        Booking booking5 = new Booking(2L,1,RoomType.DELUXE,Tier.NORMAL,Season.OFFPEAK);
        System.out.println(booking5);
        PricingEngine engine4 =new PricingEngine(new PeakSeasonFactory());
        System.out.println(engine4.quote(booking5));


    }
}