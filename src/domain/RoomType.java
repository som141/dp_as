package domain;

import java.math.BigDecimal;

public enum RoomType {
    STANDARD(new BigDecimal(30000)),
    DELUXE(new BigDecimal(40000)),
    SUITE(new BigDecimal(50000));

    private final BigDecimal price;

    RoomType(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
