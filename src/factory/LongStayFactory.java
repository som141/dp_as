package factory;

import domain.Tier;
import policy.GoldPolicy;
import policy.NomalPolicy;
import policy.SilverPolicy;
import policy.TierPolicy;
import strategy.LongStayStrategy;
import strategy.SeasonStrategy;

import java.math.BigDecimal;

public class LongStayFactory implements SeasonPricingFactory{

    @Override
    public SeasonStrategy createPricingStrategy() {
        return new LongStayStrategy();
    }

    @Override
    public TierPolicy createTierPolicy(Tier tier) {
        return switch (tier) {
            case GOLD -> new GoldPolicy();
            case SILVER -> new SilverPolicy();
            default -> new NomalPolicy();
        };
    }
}
