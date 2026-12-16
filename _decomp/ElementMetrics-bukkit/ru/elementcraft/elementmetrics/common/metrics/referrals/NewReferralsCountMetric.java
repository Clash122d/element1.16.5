// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.referrals;

import ru.elementcraft.elementmetrics.common.EventType;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerReferralActionEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class NewReferralsCountMetric extends CountMetric<PlayerReferralActionEntity>
{
    public NewReferralsCountMetric(final List<PlayerReferralActionEntity> statisticsEntityList) {
        super(statisticsEntityList, e -> e.getEventType() == EventType.ADDED);
    }
    
    @Override
    public String getName() {
        return "\u041d\u043e\u0432\u044b\u0435 \u0440\u0435\u0444\u0435\u0440\u0430\u043b\u044b";
    }
}
