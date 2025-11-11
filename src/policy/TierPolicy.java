package policy;

import domain.Booking;

import java.math.BigDecimal;

public interface TierPolicy {
    BigDecimal apply(BigDecimal base, Booking b);
    default String name(){ return getClass().getSimpleName();}
}
