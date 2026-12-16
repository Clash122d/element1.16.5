// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.repository.entity;

import lombok.Generated;
import ru.elementcraft.elementtasks.config.TaskConfiguration;
import java.util.EnumMap;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CollectionTable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ElementCollection;
import ru.elementcraft.elementtasks.model.TaskType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "element_tasks")
@Table(name = "element_tasks")
public class TasksEntity
{
    @Id
    @Column(name = "uuid")
    private UUID uuid;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "tasks")
    private Map<TaskType, Integer> tasks;
    
    public TasksEntity(final UUID uuid) {
        this(uuid, new EnumMap<TaskType, Integer>(TaskType.class));
    }
    
    public TasksEntity(final UUID uuid, final Map<TaskType, Integer> tasks) {
        this.tasks = new EnumMap<TaskType, Integer>(TaskType.class);
        this.uuid = uuid;
        this.tasks = tasks;
    }
    
    public int getTaskProgress(final TaskType taskType) {
        return this.tasks.computeIfAbsent(taskType, taskType1 -> 0);
    }
    
    public void setTaskProgress(final TaskType taskType, final int value) {
        this.tasks.put(taskType, value);
    }
    
    public void addTaskProgress(final TaskType taskType, final int value) {
        this.tasks.put(taskType, this.getTaskProgress(taskType) + value);
    }
    
    public boolean isCompleted(final TaskType taskType, final TaskConfiguration taskConfiguration) {
        return this.getTaskProgress(taskType) >= taskConfiguration.getMaxProgress();
    }
    
    @Generated
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public Map<TaskType, Integer> getTasks() {
        return this.tasks;
    }
    
    @Generated
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Generated
    public void setTasks(final Map<TaskType, Integer> tasks) {
        this.tasks = tasks;
    }
    
    @Generated
    public TasksEntity() {
        this.tasks = new EnumMap<TaskType, Integer>(TaskType.class);
    }
}
