package strategy;

import domain.Booking;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class OffPeakStrategy implements SeasonStrategy {

    @Override
    public BigDecimal quote(Booking booking) {
        return booking.getRoomType().getPrice()
                .multiply(new BigDecimal(0.90))
                .multiply(BigDecimal.valueOf(booking.getPeriod()))
                .setScale(0, RoundingMode.HALF_UP);
    }


}
