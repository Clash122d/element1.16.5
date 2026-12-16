// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.scheduler;

import com.comphenix.protocol.reflect.accessors.MethodAccessor;

public class FoliaTask implements Task
{
    private final MethodAccessor cancel;
    private final Object taskHandle;
    
    public FoliaTask(final MethodAccessor cancel, final Object taskHandle) {
        this.cancel = cancel;
        this.taskHandle = taskHandle;
    }
    
    @Override
    public void cancel() {
        this.cancel.invoke(this.taskHandle, new Object[0]);
    }
}
