// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class ImmediateThinScheduler extends Scheduler
{
    public static final Scheduler INSTANCE;
    static final Worker WORKER;
    static final Disposable DISPOSED;
    
    private ImmediateThinScheduler() {
    }
    
    @NonNull
    @Override
    public Disposable scheduleDirect(@NonNull final Runnable run) {
        run.run();
        return ImmediateThinScheduler.DISPOSED;
    }
    
    @NonNull
    @Override
    public Disposable scheduleDirect(@NonNull final Runnable run, final long delay, final TimeUnit unit) {
        throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
    }
    
    @NonNull
    @Override
    public Disposable schedulePeriodicallyDirect(@NonNull final Runnable run, final long initialDelay, final long period, final TimeUnit unit) {
        throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
    }
    
    @NonNull
    @Override
    public Worker createWorker() {
        return ImmediateThinScheduler.WORKER;
    }
    
    static {
        INSTANCE = new ImmediateThinScheduler();
        WORKER = new ImmediateThinWorker();
        (DISPOSED = Disposable.empty()).dispose();
    }
    
    static final class ImmediateThinWorker extends Worker
    {
        @Override
        public void dispose() {
        }
        
        @Override
        public boolean isDisposed() {
            return false;
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull final Runnable run) {
            run.run();
            return ImmediateThinScheduler.DISPOSED;
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull final Runnable run, final long delay, @NonNull final TimeUnit unit) {
            throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
        }
        
        @NonNull
        @Override
        public Disposable schedulePeriodically(@NonNull final Runnable run, final long initialDelay, final long period, final TimeUnit unit) {
            throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
        }
    }
}
