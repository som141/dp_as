package policy;

import domain.Booking;

import java.math.BigDecimal;

public class GoldPolicy implements TierPolicy {
    @Override
    public BigDecimal apply(BigDecimal price, Booking booking) {
        return price.multiply(new BigDecimal("0.90")); // 10% 할인
    }
}