// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;

public final class ScheduledDirectPeriodicTask extends AbstractDirectTask implements Runnable
{
    private static final long serialVersionUID = 1811839108042568751L;
    
    public ScheduledDirectPeriodicTask(final Runnable runnable, final boolean interruptOnCancel) {
        super(runnable, interruptOnCancel);
    }
    
    @Override
    public void run() {
        this.runner = Thread.currentThread();
        try {
            this.runnable.run();
            this.runner = null;
        }
        catch (final Throwable ex) {
            this.dispose();
            this.runner = null;
            RxJavaPlugins.onError(ex);
            throw ex;
        }
    }
}
