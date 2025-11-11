package factory;

import domain.Booking;

import java.math.BigDecimal;

public class PricingEngine {
    SeasonPricingFactory factory;
   public PricingEngine(SeasonPricingFactory factory){
       this.factory=factory;
   }
    public BigDecimal quote(Booking booking) {
       BigDecimal pay = factory.createPricingStrategy().quote(booking);
       return factory.createTierPolicy(booking.getTier()).apply(pay,booking);
    }
}
