// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.newbies;

import java.util.DoubleSummaryStatistics;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerConnectedLobbyEntity;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.Metric;

public class AverageTimeConnectToLobbyMetric implements Metric
{
    private final List<PlayerConnectedLobbyEntity> playerConnectedLobbyEntityList;
    
    public AverageTimeConnectToLobbyMetric(final List<PlayerConnectedLobbyEntity> statisticsEntityList) {
        this.playerConnectedLobbyEntityList = statisticsEntityList;
    }
    
    @Override
    public String getName() {
        return "\u0421\u0440\u0435\u0434\u043d\u0435\u0435 \u0432\u0440\u0435\u043c\u044f \u043e\u0442 \u043f\u043e\u0434\u043a\u043b\u044e\u0447\u0435\u043d\u0438\u044f \u0434\u043e \u0432\u0445\u043e\u0434\u0430 \u0432 \u043b\u043e\u0431\u0431\u0438 (\u0441\u0435\u043a)";
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final DoubleSummaryStatistics stats = this.playerConnectedLobbyEntityList.stream().filter(entity -> {
            final long entityTime = entity.getTimeAdded();
            return entityTime >= start && entityTime <= end;
        }).mapToDouble(entity -> entity.getTimeNeeded() / 1000.0).summaryStatistics();
        if (stats.getCount() == 0L) {
            return 0.0;
        }
        final double average = stats.getAverage();
        return Math.floor(average * 100.0) / 100.0;
    }
}
