// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.model;

import java.time.Duration;
import lombok.Generated;

public enum TaskType permits TaskType$1
{
    PLAY_TIME {
        @Override
        public String formatProgress(final int progress) {
            return "" + Duration.ofSeconds(progress).toHours();
        }
    }, 
    DISTANCE, 
    DUELS_WIN, 
    BUYER_SELL, 
    MAGIC_USE;
    
    public String formatProgress(final int progress) {
        return "" + progress;
    }
    
    @Generated
    @Override
    public String toString() {
        return "TaskType." + this.name();
    }
}
