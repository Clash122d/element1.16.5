// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.task;

import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public class SimpleSupervisor implements Supervisor
{
    private final List<Task<?>> monitored;
    private final Object lock;
    
    public SimpleSupervisor() {
        this.monitored = new ArrayList<Task<?>>();
        this.lock = new Object();
    }
    
    @Override
    public List<Task<?>> getTasks() {
        synchronized (this.lock) {
            return new ArrayList<Task<?>>(this.monitored);
        }
    }
    
    @Override
    public void monitor(final Task<?> task) {
        Preconditions.checkNotNull((Object)task);
        synchronized (this.lock) {
            this.monitored.add(task);
        }
        task.addListener(() -> {
            synchronized (this.lock) {
                this.monitored.remove(task);
            }
        }, MoreExecutors.directExecutor());
    }
}
