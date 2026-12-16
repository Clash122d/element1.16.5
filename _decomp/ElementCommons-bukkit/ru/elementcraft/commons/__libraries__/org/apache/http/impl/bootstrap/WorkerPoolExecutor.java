// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.bootstrap;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

class WorkerPoolExecutor extends ThreadPoolExecutor
{
    private final Map<ru.elementcraft.commons.__libraries__.org.apache.http.impl.bootstrap.Worker, Boolean> workerSet;
    
    public WorkerPoolExecutor(final int corePoolSize, final int maximumPoolSize, final long keepAliveTime, final TimeUnit unit, final BlockingQueue<Runnable> workQueue, final ThreadFactory threadFactory) {
        super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, threadFactory);
        this.workerSet = new ConcurrentHashMap<ru.elementcraft.commons.__libraries__.org.apache.http.impl.bootstrap.Worker, Boolean>();
    }
    
    @Override
    protected void beforeExecute(final Thread t, final Runnable r) {
        if (r instanceof ru.elementcraft.commons.__libraries__.org.apache.http.impl.bootstrap.Worker) {
            this.workerSet.put((ru.elementcraft.commons.__libraries__.org.apache.http.impl.bootstrap.Worker)r, Boolean.TRUE);
        }
    }
    
    @Override
    protected void afterExecute(final Runnable r, final Throwable t) {
        if (r instanceof ru.elementcraft.commons.__libraries__.org.apache.http.impl.bootstrap.Worker) {
            this.workerSet.remove(r);
        }
    }
    
    public Set<ru.elementcraft.commons.__libraries__.org.apache.http.impl.bootstrap.Worker> getWorkers() {
        return new HashSet<ru.elementcraft.commons.__libraries__.org.apache.http.impl.bootstrap.Worker>(this.workerSet.keySet());
    }
}
