// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class QueueTransferService
{
    private final Map<String, QueueTransferTask> tasks;
    
    public QueueTransferService() {
        this.tasks = new ConcurrentHashMap<String, QueueTransferTask>();
    }
    
    public void schedule(final String name, final QueueTransferTask task) {
        this.tasks.compute(name, (k, t) -> {
            if (t == null) {
                task.start();
                return task;
            }
            else {
                t.incUsage();
                return t;
            }
        });
    }
    
    public void remove(final String name) {
        final AtomicReference<QueueTransferTask> ref = new AtomicReference<QueueTransferTask>();
        this.tasks.compute(name, (k, task) -> {
            if (task == null) {
                return null;
            }
            else if (task.decUsage() == 0) {
                ref.set(task);
                return null;
            }
            else {
                return (QueueTransferTask)(QueueTransferTask)task;
            }
        });
        if (ref.get() != null) {
            ref.get().stop();
        }
    }
}
