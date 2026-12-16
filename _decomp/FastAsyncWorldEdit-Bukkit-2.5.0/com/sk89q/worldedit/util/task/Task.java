// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.task;

import java.util.Date;
import javax.annotation.Nullable;
import java.util.UUID;
import com.sk89q.worldedit.util.task.progress.ProgressObservable;
import com.google.common.util.concurrent.ListenableFuture;

public interface Task<V> extends ListenableFuture<V>, ProgressObservable
{
    UUID getUniqueId();
    
    String getName();
    
    @Nullable
    Object getOwner();
    
    State getState();
    
    Date getCreationDate();
    
    public enum State
    {
        SCHEDULED, 
        CANCELLED, 
        RUNNING, 
        FAILED, 
        SUCCEEDED;
    }
}
