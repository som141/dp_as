package strategy;

import domain.Booking;

import java.math.BigDecimal;

public interface SeasonStrategy {
    BigDecimal quote(Booking booKing);
    default String name(){ return getClass().getSimpleName();}

}
