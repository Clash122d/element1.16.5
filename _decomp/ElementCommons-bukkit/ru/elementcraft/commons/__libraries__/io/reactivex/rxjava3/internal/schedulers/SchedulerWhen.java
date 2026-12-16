// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.UnicastProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.FlowableProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public class SchedulerWhen extends Scheduler implements Disposable
{
    private final Scheduler actualScheduler;
    private final FlowableProcessor<Flowable<Completable>> workerProcessor;
    private Disposable disposable;
    static final Disposable SUBSCRIBED;
    static final Disposable DISPOSED;
    
    public SchedulerWhen(final Function<Flowable<Flowable<Completable>>, Completable> combine, final Scheduler actualScheduler) {
        this.actualScheduler = actualScheduler;
        this.workerProcessor = UnicastProcessor.create().toSerialized();
        try {
            this.disposable = combine.apply(this.workerProcessor).subscribe();
        }
        catch (final Throwable e) {
            throw ExceptionHelper.wrapOrThrow(e);
        }
    }
    
    @Override
    public void dispose() {
        this.disposable.dispose();
    }
    
    @Override
    public boolean isDisposed() {
        return this.disposable.isDisposed();
    }
    
    @NonNull
    @Override
    public Worker createWorker() {
        final Worker actualWorker = this.actualScheduler.createWorker();
        final FlowableProcessor<ScheduledAction> actionProcessor = UnicastProcessor.create().toSerialized();
        final Flowable<Completable> actions = actionProcessor.map((Function<? super Object, ? extends Completable>)new CreateWorkerFunction(actualWorker));
        final Worker worker = new QueueWorker(actionProcessor, actualWorker);
        this.workerProcessor.onNext(actions);
        return worker;
    }
    
    static {
        SUBSCRIBED = new SubscribedDisposable();
        DISPOSED = Disposable.disposed();
    }
    
    abstract static class ScheduledAction extends AtomicReference<Disposable> implements Disposable
    {
        ScheduledAction() {
            super(SchedulerWhen.SUBSCRIBED);
        }
        
        void call(final Worker actualWorker, final CompletableObserver actionCompletable) {
            final Disposable oldState = this.get();
            if (oldState == SchedulerWhen.DISPOSED) {
                return;
            }
            if (oldState != SchedulerWhen.SUBSCRIBED) {
                return;
            }
            final Disposable newState = this.callActual(actualWorker, actionCompletable);
            if (!this.compareAndSet(SchedulerWhen.SUBSCRIBED, newState)) {
                newState.dispose();
            }
        }
        
        protected abstract Disposable callActual(final Worker actualWorker, final CompletableObserver actionCompletable);
        
        @Override
        public boolean isDisposed() {
            return this.get().isDisposed();
        }
        
        @Override
        public void dispose() {
            this.getAndSet(SchedulerWhen.DISPOSED).dispose();
        }
    }
    
    static class ImmediateAction extends ScheduledAction
    {
        private final Runnable action;
        
        ImmediateAction(final Runnable action) {
            this.action = action;
        }
        
        @Override
        protected Disposable callActual(final Worker actualWorker, final CompletableObserver actionCompletable) {
            return actualWorker.schedule(new OnCompletedAction(this.action, actionCompletable));
        }
    }
    
    static class DelayedAction extends ScheduledAction
    {
        private final Runnable action;
        private final long delayTime;
        private final TimeUnit unit;
        
        DelayedAction(final Runnable action, final long delayTime, final TimeUnit unit) {
            this.action = action;
            this.delayTime = delayTime;
            this.unit = unit;
        }
        
        @Override
        protected Disposable callActual(final Worker actualWorker, final CompletableObserver actionCompletable) {
            return actualWorker.schedule(new OnCompletedAction(this.action, actionCompletable), this.delayTime, this.unit);
        }
    }
    
    static class OnCompletedAction implements Runnable
    {
        final CompletableObserver actionCompletable;
        final Runnable action;
        
        OnCompletedAction(final Runnable action, final CompletableObserver actionCompletable) {
            this.action = action;
            this.actionCompletable = actionCompletable;
        }
        
        @Override
        public void run() {
            try {
                this.action.run();
            }
            finally {
                this.actionCompletable.onComplete();
            }
        }
    }
    
    static final class CreateWorkerFunction implements Function<ScheduledAction, Completable>
    {
        final Worker actualWorker;
        
        CreateWorkerFunction(final Worker actualWorker) {
            this.actualWorker = actualWorker;
        }
        
        @Override
        public Completable apply(final ScheduledAction action) {
            return new WorkerCompletable(action);
        }
        
        final class WorkerCompletable extends Completable
        {
            final ScheduledAction action;
            
            WorkerCompletable(final ScheduledAction action) {
                this.action = action;
            }
            
            @Override
            protected void subscribeActual(final CompletableObserver actionCompletable) {
                actionCompletable.onSubscribe(this.action);
                this.action.call(CreateWorkerFunction.this.actualWorker, actionCompletable);
            }
        }
    }
    
    static final class QueueWorker extends Worker
    {
        private final AtomicBoolean unsubscribed;
        private final FlowableProcessor<ScheduledAction> actionProcessor;
        private final Worker actualWorker;
        
        QueueWorker(final FlowableProcessor<ScheduledAction> actionProcessor, final Worker actualWorker) {
            this.actionProcessor = actionProcessor;
            this.actualWorker = actualWorker;
            this.unsubscribed = new AtomicBoolean();
        }
        
        @Override
        public void dispose() {
            if (this.unsubscribed.compareAndSet(false, true)) {
                this.actionProcessor.onComplete();
                this.actualWorker.dispose();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.unsubscribed.get();
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull final Runnable action, final long delayTime, @NonNull final TimeUnit unit) {
            final DelayedAction delayedAction = new DelayedAction(action, delayTime, unit);
            this.actionProcessor.onNext(delayedAction);
            return delayedAction;
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull final Runnable action) {
            final ImmediateAction immediateAction = new ImmediateAction(action);
            this.actionProcessor.onNext(immediateAction);
            return immediateAction;
        }
    }
    
    static final class SubscribedDisposable implements Disposable
    {
        @Override
        public void dispose() {
        }
        
        @Override
        public boolean isDisposed() {
            return false;
        }
    }
}
