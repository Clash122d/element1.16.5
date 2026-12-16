// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.referrals;

import java.util.Iterator;
import java.util.Map;
import java.util.function.BiFunction;
import ru.elementcraft.elementmetrics.common.EventType;
import java.util.HashMap;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerReferralActionEntity;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.Metric;

public class PlayersWithNReferralsCountMetric implements Metric
{
    private final List<PlayerReferralActionEntity> entities;
    private final int targetCount;
    
    public PlayersWithNReferralsCountMetric(final List<PlayerReferralActionEntity> entities, final int targetCount) {
        this.entities = entities;
        this.targetCount = targetCount;
    }
    
    @Override
    public String getName() {
        return "\u0418\u0433\u0440\u043e\u043a\u043e\u0432 \u0441 " + this.targetCount + " \u0440\u0435\u0444\u0435\u0440\u0430\u043b\u0430\u043c\u0438";
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final Map<String, Integer> playerCounts = new HashMap<String, Integer>();
        for (final PlayerReferralActionEntity e : this.entities) {
            if (e.getTimeAdded() >= start) {
                if (e.getTimeAdded() > end) {
                    continue;
                }
                final int mod = (e.getEventType() == EventType.ADDED) ? 1 : -1;
                playerCounts.merge(e.getPlayerName(), mod, Integer::sum);
            }
        }
        return playerCounts.values().stream().filter(count -> count == this.targetCount).count();
    }
}
