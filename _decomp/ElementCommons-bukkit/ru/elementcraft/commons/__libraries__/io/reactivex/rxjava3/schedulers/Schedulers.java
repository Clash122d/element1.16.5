// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.NewThreadScheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.IoScheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.ComputationScheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.SingleScheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.TrampolineScheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class Schedulers
{
    @NonNull
    static final Scheduler SINGLE;
    @NonNull
    static final Scheduler COMPUTATION;
    @NonNull
    static final Scheduler IO;
    @NonNull
    static final Scheduler TRAMPOLINE;
    @NonNull
    static final Scheduler NEW_THREAD;
    
    private Schedulers() {
        throw new IllegalStateException("No instances!");
    }
    
    @NonNull
    public static Scheduler computation() {
        return RxJavaPlugins.onComputationScheduler(Schedulers.COMPUTATION);
    }
    
    @NonNull
    public static Scheduler io() {
        return RxJavaPlugins.onIoScheduler(Schedulers.IO);
    }
    
    @NonNull
    public static Scheduler trampoline() {
        return Schedulers.TRAMPOLINE;
    }
    
    @NonNull
    public static Scheduler newThread() {
        return RxJavaPlugins.onNewThreadScheduler(Schedulers.NEW_THREAD);
    }
    
    @NonNull
    public static Scheduler single() {
        return RxJavaPlugins.onSingleScheduler(Schedulers.SINGLE);
    }
    
    @NonNull
    public static Scheduler from(@NonNull final Executor executor) {
        return from(executor, false, false);
    }
    
    @NonNull
    public static Scheduler from(@NonNull final Executor executor, final boolean interruptibleWorker) {
        return from(executor, interruptibleWorker, false);
    }
    
    @NonNull
    public static Scheduler from(@NonNull final Executor executor, final boolean interruptibleWorker, final boolean fair) {
        return RxJavaPlugins.createExecutorScheduler(executor, interruptibleWorker, fair);
    }
    
    public static void shutdown() {
        computation().shutdown();
        io().shutdown();
        newThread().shutdown();
        single().shutdown();
        trampoline().shutdown();
    }
    
    public static void start() {
        computation().start();
        io().start();
        newThread().start();
        single().start();
        trampoline().start();
    }
    
    static {
        SINGLE = RxJavaPlugins.initSingleScheduler(new SingleTask());
        COMPUTATION = RxJavaPlugins.initComputationScheduler(new ComputationTask());
        IO = RxJavaPlugins.initIoScheduler(new IOTask());
        TRAMPOLINE = TrampolineScheduler.instance();
        NEW_THREAD = RxJavaPlugins.initNewThreadScheduler(new NewThreadTask());
    }
    
    static final class SingleHolder
    {
        static final Scheduler DEFAULT;
        
        static {
            DEFAULT = new SingleScheduler();
        }
    }
    
    static final class ComputationHolder
    {
        static final Scheduler DEFAULT;
        
        static {
            DEFAULT = new ComputationScheduler();
        }
    }
    
    static final class IoHolder
    {
        static final Scheduler DEFAULT;
        
        static {
            DEFAULT = new IoScheduler();
        }
    }
    
    static final class NewThreadHolder
    {
        static final Scheduler DEFAULT;
        
        static {
            DEFAULT = new NewThreadScheduler();
        }
    }
    
    static final class IOTask implements Supplier<Scheduler>
    {
        @Override
        public Scheduler get() {
            return IoHolder.DEFAULT;
        }
    }
    
    static final class NewThreadTask implements Supplier<Scheduler>
    {
        @Override
        public Scheduler get() {
            return NewThreadHolder.DEFAULT;
        }
    }
    
    static final class SingleTask implements Supplier<Scheduler>
    {
        @Override
        public Scheduler get() {
            return SingleHolder.DEFAULT;
        }
    }
    
    static final class ComputationTask implements Supplier<Scheduler>
    {
        @Override
        public Scheduler get() {
            return ComputationHolder.DEFAULT;
        }
    }
}
