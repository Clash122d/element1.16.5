// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.daily;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDailyTaskCompleteEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class DailyTaskCompleteMetric extends CountMetric<PlayerDailyTaskCompleteEntity>
{
    private final int taskId;
    
    public DailyTaskCompleteMetric(final List<PlayerDailyTaskCompleteEntity> statisticsEntityList, final int taskId) {
        super(statisticsEntityList, statisticsEntity -> statisticsEntity.getTaskIndex() == taskId);
        this.taskId = taskId;
    }
    
    @Override
    public String getName() {
        final String name = (this.taskId == Integer.MIN_VALUE) ? "BONUS" : ("" + (this.taskId + 1));
        return "COMPLETE " + name;
    }
}
