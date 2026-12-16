// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

public interface SchedulerMultiWorkerSupport
{
    void createWorkers(final int number, @NonNull final WorkerCallback callback);
    
    public interface WorkerCallback
    {
        void onWorker(final int index, @NonNull final Scheduler.Worker worker);
    }
}
