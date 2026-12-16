// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.newbies;

import java.util.DoubleSummaryStatistics;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerCreatedToolEntity;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.Metric;

public class AverageTimeCraftToolMetric implements Metric
{
    private final List<PlayerCreatedToolEntity> playerCreatedToolEntities;
    
    public AverageTimeCraftToolMetric(final List<PlayerCreatedToolEntity> statisticsEntities) {
        this.playerCreatedToolEntities = statisticsEntities;
    }
    
    @Override
    public String getName() {
        return "\u0421\u0440\u0435\u0434\u043d\u0435\u0435 \u043a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0432\u0440\u0435\u043c\u0435\u043d\u0438 \u0434\u043b\u044f \u0441\u043e\u0437\u0434\u0430\u043d\u0438\u044f \u0438\u043d\u0441\u0442\u0440\u0443\u043c\u0435\u043d\u0442\u0430 \u043d\u043e\u0432\u0438\u0447\u043a\u043e\u043c (\u0441\u0435\u043a)";
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final DoubleSummaryStatistics stats = this.playerCreatedToolEntities.stream().filter(entity -> entity.getTimeAdded() >= start && entity.getTimeAdded() <= end).mapToDouble(entity -> entity.getTimeNeeded() / 1000.0).summaryStatistics();
        return (stats.getCount() == 0L) ? 0.0 : (Math.round(stats.getAverage() * 100.0) / 100.0);
    }
}
