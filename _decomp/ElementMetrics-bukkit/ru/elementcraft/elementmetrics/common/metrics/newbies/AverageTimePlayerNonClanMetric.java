// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.newbies;

import java.util.DoubleSummaryStatistics;
import ru.elementcraft.elementmetrics.common.EventType;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerClanStatisticsEntity;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.Metric;

public class AverageTimePlayerNonClanMetric implements Metric
{
    private final List<PlayerClanStatisticsEntity> playerClanStatistics;
    
    public AverageTimePlayerNonClanMetric(final List<PlayerClanStatisticsEntity> playerClanStatistics) {
        this.playerClanStatistics = playerClanStatistics;
    }
    
    @Override
    public String getName() {
        return "\u0421\u0440\u0435\u0434\u043d\u0438\u0439 playtime \u0443 \u0438\u0433\u0440\u043e\u043a\u043e\u0432 \u0431\u0435\u0437 \u043a\u043b\u0430\u043d\u0430 (\u043c\u0438\u043d)";
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final DoubleSummaryStatistics stats = this.playerClanStatistics.stream().filter(entity -> entity.getEventType() == EventType.REMOVED).filter(entity -> {
            final long entityTime = entity.getTimeAdded();
            return entityTime >= start && entityTime <= end;
        }).mapToDouble(entity -> entity.getPlayerPlaytime() / 60000.0).summaryStatistics();
        if (stats.getCount() == 0L) {
            return 0.0;
        }
        final double average = stats.getAverage();
        return Math.floor(average * 100.0) / 100.0;
    }
}
