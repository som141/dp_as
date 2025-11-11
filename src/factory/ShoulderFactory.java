package factory;

import domain.Tier;
import policy.GoldPolicy;
import policy.NomalPolicy;
import policy.SilverPolicy;
import policy.TierPolicy;
import strategy.SeasonStrategy;
import strategy.ShoulderStrategy;

import java.math.BigDecimal;

public class ShoulderFactory implements SeasonPricingFactory{

    @Override
    public SeasonStrategy createPricingStrategy() {
        return new ShoulderStrategy();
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
