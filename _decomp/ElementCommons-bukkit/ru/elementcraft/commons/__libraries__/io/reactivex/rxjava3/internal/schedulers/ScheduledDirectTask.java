// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

public final class ScheduledDirectTask extends AbstractDirectTask implements Callable<Void>
{
    private static final long serialVersionUID = 1811839108042568751L;
    
    public ScheduledDirectTask(final Runnable runnable, final boolean interruptOnCancel) {
        super(runnable, interruptOnCancel);
    }
    
    @Override
    public Void call() {
        this.runner = Thread.currentThread();
        try {
            try {
                this.runnable.run();
            }
            finally {
                ((AtomicReference<FutureTask<Void>>)this).lazySet(ScheduledDirectTask.FINISHED);
                this.runner = null;
            }
        }
        catch (final Throwable ex) {
            RxJavaPlugins.onError(ex);
            throw ex;
        }
        return null;
    }
}
