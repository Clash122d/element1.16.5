// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import java.util.concurrent.FutureTask;
import java.util.concurrent.Callable;

public class FutureTasks
{
    public static <V> FutureTask<V> run(final Callable<V> callable) {
        final FutureTask<V> futureTask = new FutureTask<V>(callable);
        futureTask.run();
        return futureTask;
    }
    
    private FutureTasks() {
    }
}
