package strategy;

import domain.Booking;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class LongStayStrategy implements SeasonStrategy{

    @Override
    public BigDecimal quote(Booking booking) {
        BigDecimal base = booking.getRoomType().getPrice()
                .multiply(BigDecimal.valueOf(booking.getPeriod()));
        if (booking.getPeriod() >= 30) {
            base = base.multiply((new BigDecimal(0.85)));
        }
        return base.setScale(0, RoundingMode.HALF_UP);
    }
}
