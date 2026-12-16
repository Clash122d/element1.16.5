// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.metrics.tasks;

import ru.elementcraft.elementtasks.model.TaskType;
import java.util.List;
import ru.elementcraft.elementtasks.config.TaskConfiguration;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import ru.elementcraft.elementmetrics.repository.entity.PlayerTaskEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class TasksMetric extends CountMetric<PlayerTaskEntity>
{
    private static final PlainTextComponentSerializer PLAIN_TEXT_COMPONENT_SERIALIZER;
    private final TaskConfiguration taskConfiguration;
    
    public TasksMetric(final List<PlayerTaskEntity> statisticsEntityList, final TaskType taskType, final TaskConfiguration taskConfiguration) {
        super(statisticsEntityList, statisticsEntity -> statisticsEntity.getTaskType() == taskType);
        this.taskConfiguration = taskConfiguration;
    }
    
    @Override
    public String getName() {
        return TasksMetric.PLAIN_TEXT_COMPONENT_SERIALIZER.serialize(this.taskConfiguration.getDisplayName().asComponent());
    }
    
    static {
        PLAIN_TEXT_COMPONENT_SERIALIZER = PlainTextComponentSerializer.plainText();
    }
}
