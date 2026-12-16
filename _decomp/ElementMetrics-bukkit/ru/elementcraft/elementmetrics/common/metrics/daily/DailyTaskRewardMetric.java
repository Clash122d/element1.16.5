// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.daily;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDailyTaskRewardEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class DailyTaskRewardMetric extends CountMetric<PlayerDailyTaskRewardEntity>
{
    private final int taskId;
    
    public DailyTaskRewardMetric(final List<PlayerDailyTaskRewardEntity> statisticsEntityList, final int taskId) {
        super(statisticsEntityList, statisticsEntity -> statisticsEntity.getTaskIndex() == taskId);
        this.taskId = taskId;
    }
    
    @Override
    public String getName() {
        final String name = (this.taskId == Integer.MIN_VALUE) ? "BONUS" : ("" + (this.taskId + 1));
        return "REWARD " + name;
    }
}
