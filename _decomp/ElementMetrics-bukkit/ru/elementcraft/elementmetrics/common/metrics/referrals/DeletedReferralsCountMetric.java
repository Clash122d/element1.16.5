// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.referrals;

import ru.elementcraft.elementmetrics.common.EventType;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerReferralActionEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class DeletedReferralsCountMetric extends CountMetric<PlayerReferralActionEntity>
{
    public DeletedReferralsCountMetric(final List<PlayerReferralActionEntity> statisticsEntityList) {
        super(statisticsEntityList, e -> e.getEventType() == EventType.REMOVED);
    }
    
    @Override
    public String getName() {
        return "\u0423\u0434\u0430\u043b\u0451\u043d\u043d\u044b\u0435 \u0440\u0435\u0444\u0435\u0440\u0430\u043b\u044b";
    }
}
