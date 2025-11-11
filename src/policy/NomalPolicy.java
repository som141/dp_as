package policy;

import domain.Booking;

import java.math.BigDecimal;

public class NomalPolicy implements TierPolicy {
    @Override
    public BigDecimal apply(BigDecimal price, Booking booking) {
        return price.multiply(new BigDecimal("1")); // 0% 할인
    }
}