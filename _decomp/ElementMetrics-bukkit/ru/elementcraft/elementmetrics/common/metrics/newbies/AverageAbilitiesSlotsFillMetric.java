// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.newbies;

import java.util.DoubleSummaryStatistics;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerLeavedSpawnAbilitiesEntity;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.Metric;

public class AverageAbilitiesSlotsFillMetric implements Metric
{
    private final List<PlayerLeavedSpawnAbilitiesEntity> playerLeavedSpawnAbilitiesEntityList;
    
    public AverageAbilitiesSlotsFillMetric(final List<PlayerLeavedSpawnAbilitiesEntity> statisticsEntities) {
        this.playerLeavedSpawnAbilitiesEntityList = statisticsEntities;
    }
    
    @Override
    public String getName() {
        return "\u0421\u0440\u0435\u0434\u043d\u0435\u0435 \u043a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0441\u043b\u043e\u0442\u043e\u0432 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0435\u0439 \u043a\u043e\u0442\u043e\u0440\u044b\u0435 \u0437\u0430\u043f\u043e\u043b\u043d\u044f\u044e\u0442 \u043d\u043e\u0432\u0438\u0447\u043a\u0438";
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final DoubleSummaryStatistics stats = this.playerLeavedSpawnAbilitiesEntityList.stream().filter(entity -> {
            final long entityTime = entity.getTimeAdded();
            return entityTime >= start && entityTime <= end;
        }).mapToDouble(PlayerLeavedSpawnAbilitiesEntity::getAbilitiesSetCount).summaryStatistics();
        if (stats.getCount() == 0L) {
            return 0.0;
        }
        final double average = stats.getAverage();
        return Math.floor(average * 100.0) / 100.0;
    }
}
