package strategy;

import domain.Booking;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PeakSeasonStrategy implements SeasonStrategy{

    @Override
    public BigDecimal quote(Booking booking) {
        return booking.getRoomType().getPrice()
                .multiply(new BigDecimal(1.30))
                .multiply(BigDecimal.valueOf(booking.getPeriod()))
                .setScale(0, RoundingMode.HALF_UP);
    }


}
