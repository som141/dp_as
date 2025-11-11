package factory;

import domain.Tier;
import policy.TierPolicy;
import strategy.SeasonStrategy;
/*
피자 스토어에서 모든걸 짬뽕한다.(묶음처리)
*/
public interface SeasonPricingFactory {
    SeasonStrategy createPricingStrategy();
    TierPolicy createTierPolicy(Tier tier);
}
