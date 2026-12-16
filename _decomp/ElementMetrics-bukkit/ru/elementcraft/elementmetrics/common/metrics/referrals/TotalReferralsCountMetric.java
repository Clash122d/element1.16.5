// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.referrals;

import ru.elementcraft.elementmetrics.common.repository.entity.PlayerReferralActionEntity;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.Metric;

public class TotalReferralsCountMetric implements Metric
{
    private final List<PlayerReferralActionEntity> entities;
    
    public TotalReferralsCountMetric(final List<PlayerReferralActionEntity> entities) {
        this.entities = entities;
    }
    
    @Override
    public String getName() {
        return "\u041e\u0431\u0449\u0435\u0435 \u043a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0440\u0435\u0444\u0435\u0440\u0430\u043b\u043e\u0432";
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final long added = (long)new NewReferralsCountMetric(this.entities).calculateValue(start, end, day);
        final long removed = (long)new DeletedReferralsCountMetric(this.entities).calculateValue(start, end, day);
        return added - removed;
    }
}
