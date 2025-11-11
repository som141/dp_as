package policy;

import domain.Booking;

import java.math.BigDecimal;

public class SilverPolicy implements TierPolicy {
    @Override
    public BigDecimal apply(BigDecimal price, Booking booking) {
        return price.multiply(new BigDecimal("0.95")); // 5% 할인
    }
}