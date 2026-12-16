// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.menu;

import lombok.Generated;
import ru.elementcraft.elementtasks.repository.entity.TasksEntity;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;

public class TasksInventorySession extends InventorySessionImpl
{
    private final TasksEntity tasksEntity;
    
    @Generated
    public TasksEntity getTasksEntity() {
        return this.tasksEntity;
    }
    
    @Generated
    public String toString() {
        return "TasksInventorySession(tasksEntity=" + String.valueOf(this.getTasksEntity());
    }
    
    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TasksInventorySession)) {
            return false;
        }
        final TasksInventorySession other = (TasksInventorySession)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$tasksEntity = this.getTasksEntity();
        final Object other$tasksEntity = other.getTasksEntity();
        if (this$tasksEntity == null) {
            if (other$tasksEntity == null) {
                return true;
            }
        }
        else if (this$tasksEntity.equals(other$tasksEntity)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof TasksInventorySession;
    }
    
    @Generated
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $tasksEntity = this.getTasksEntity();
        result = result * 59 + (($tasksEntity == null) ? 43 : $tasksEntity.hashCode());
        return result;
    }
    
    @Generated
    public TasksInventorySession(final TasksEntity tasksEntity) {
        this.tasksEntity = tasksEntity;
    }
}
