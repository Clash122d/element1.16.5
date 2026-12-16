// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class FluxSampleTimeout<T, U> extends InternalFluxOperator<T, T>
{
    final Function<? super T, ? extends Publisher<U>> throttler;
    final Supplier<Queue<Object>> queueSupplier;
    
    FluxSampleTimeout(final Flux<? extends T> source, final Function<? super T, ? extends Publisher<U>> throttler, final Supplier<Queue<Object>> queueSupplier) {
        super(source);
        this.throttler = Objects.requireNonNull(throttler, "throttler");
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final Queue<SampleTimeoutOther<T, U>> q = (Queue<SampleTimeoutOther<T, U>>)this.queueSupplier.get();
        final SampleTimeoutMain<T, U> main = new SampleTimeoutMain<T, U>(actual, this.throttler, q);
        actual.onSubscribe(main);
        return main;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr.RUN_STYLE:Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr;
        //     4: if_acmpne       11
        //     7: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr$RunStyle.SYNC:Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr$RunStyle;
        //    10: areturn        
        //    11: aload_0         /* this */
        //    12: aload_1         /* key */
        //    13: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/InternalFluxOperator.scanUnsafe:(Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr;)Ljava/lang/Object;
        //    16: areturn        
        //    StackMapTable: 00 01 0B
        // 
        // The error that occurred was:
        // 
        // com.strobel.assembler.metadata.MetadataHelper$AdaptFailure
        //     at com.strobel.assembler.metadata.MetadataHelper$Adapter.visitGenericParameter(MetadataHelper.java:2478)
        //     at com.strobel.assembler.metadata.MetadataHelper$Adapter.visitGenericParameter(MetadataHelper.java:2399)
        //     at com.strobel.assembler.metadata.GenericParameter.accept(GenericParameter.java:85)
        //     at com.strobel.assembler.metadata.DefaultTypeVisitor.visit(DefaultTypeVisitor.java:25)
        //     at com.strobel.assembler.metadata.MetadataHelper$Adapter.adaptRecursive(MetadataHelper.java:2433)
        //     at com.strobel.assembler.metadata.MetadataHelper$Adapter.adaptRecursive(MetadataHelper.java:2410)
        //     at com.strobel.assembler.metadata.MetadataHelper$Adapter.visitParameterizedType(MetadataHelper.java:2423)
        //     at com.strobel.assembler.metadata.MetadataHelper$Adapter.visitParameterizedType(MetadataHelper.java:2399)
        //     at com.strobel.assembler.metadata.CoreMetadataFactory$UnresolvedGenericType.accept(CoreMetadataFactory.java:653)
        //     at com.strobel.assembler.metadata.DefaultTypeVisitor.visit(DefaultTypeVisitor.java:25)
        //     at com.strobel.assembler.metadata.MetadataHelper.adapt(MetadataHelper.java:1418)
        //     at com.strobel.assembler.metadata.MetadataHelper.substituteGenericArguments(MetadataHelper.java:1115)
        //     at com.strobel.assembler.metadata.MetadataHelper.getBaseType(MetadataHelper.java:804)
        //     at com.strobel.assembler.metadata.MetadataHelper.getGenericSubTypeMappings(MetadataHelper.java:918)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2523)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1670)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:373)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:109)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static final class SampleTimeoutMain<T, U> implements InnerOperator<T, T>
    {
        final Function<? super T, ? extends Publisher<U>> throttler;
        final Queue<SampleTimeoutOther<T, U>> queue;
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<SampleTimeoutMain, Subscription> S;
        volatile Subscription other;
        static final AtomicReferenceFieldUpdater<SampleTimeoutMain, Subscription> OTHER;
        volatile long requested;
        static final AtomicLongFieldUpdater<SampleTimeoutMain> REQUESTED;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<SampleTimeoutMain> WIP;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<SampleTimeoutMain, Throwable> ERROR;
        volatile boolean done;
        volatile boolean cancelled;
        volatile long index;
        static final AtomicLongFieldUpdater<SampleTimeoutMain> INDEX;
        
        SampleTimeoutMain(final CoreSubscriber<? super T> actual, final Function<? super T, ? extends Publisher<U>> throttler, final Queue<SampleTimeoutOther<T, U>> queue) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.throttler = throttler;
            this.queue = queue;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.other));
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.queue.size();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public final CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(SampleTimeoutMain.REQUESTED, this, n);
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                Operators.terminate(SampleTimeoutMain.S, this);
                Operators.terminate(SampleTimeoutMain.OTHER, this);
                Operators.onDiscardQueueWithClear(this.queue, this.ctx, SampleTimeoutOther::toStream);
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(SampleTimeoutMain.S, this, s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            final long idx = SampleTimeoutMain.INDEX.incrementAndGet(this);
            if (!Operators.set(SampleTimeoutMain.OTHER, this, Operators.emptySubscription())) {
                return;
            }
            Publisher<U> p;
            try {
                p = Objects.requireNonNull((Publisher<U>)this.throttler.apply(t), "throttler returned a null publisher");
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.ctx));
                return;
            }
            final SampleTimeoutOther<T, U> os = new SampleTimeoutOther<T, U>(this, t, idx);
            if (Operators.replace(SampleTimeoutMain.OTHER, this, os)) {
                p = Operators.toFluxOrMono(p);
                p.subscribe(os);
            }
        }
        
        void error(final Throwable t) {
            if (Exceptions.addThrowable(SampleTimeoutMain.ERROR, this, t)) {
                this.done = true;
                this.drain();
            }
            else {
                Operators.onErrorDropped(t, this.ctx);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            Operators.terminate(SampleTimeoutMain.OTHER, this);
            this.error(t);
        }
        
        @Override
        public void onComplete() {
            final Subscription o = this.other;
            if (o instanceof SampleTimeoutOther) {
                final SampleTimeoutOther<?, ?> os = (SampleTimeoutOther<?, ?>)o;
                os.cancel();
                os.onComplete();
            }
            this.done = true;
            this.drain();
        }
        
        void otherNext(final SampleTimeoutOther<T, U> other) {
            this.queue.offer(other);
            this.drain();
        }
        
        void otherError(final long idx, final Throwable e) {
            if (idx == this.index) {
                Operators.terminate(SampleTimeoutMain.S, this);
                this.error(e);
            }
            else {
                Operators.onErrorDropped(e, this.ctx);
            }
        }
        
        void drain() {
            if (SampleTimeoutMain.WIP.getAndIncrement(this) != 0) {
                return;
            }
            final Subscriber<? super T> a = this.actual;
            final Queue<SampleTimeoutOther<T, U>> q = this.queue;
            int missed = 1;
            while (true) {
                final boolean d = this.done;
                final SampleTimeoutOther<T, U> o = q.poll();
                final boolean empty = o == null;
                if (this.checkTerminated(d, empty, a, q)) {
                    return;
                }
                if (empty) {
                    missed = SampleTimeoutMain.WIP.addAndGet(this, -missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    if (o.index != this.index) {
                        continue;
                    }
                    final long r = this.requested;
                    if (r == 0L) {
                        this.cancel();
                        Operators.onDiscardQueueWithClear(q, this.ctx, SampleTimeoutOther::toStream);
                        Throwable e = Exceptions.failWithOverflow("Could not emit value due to lack of requests");
                        Exceptions.addThrowable(SampleTimeoutMain.ERROR, this, e);
                        e = Exceptions.terminate(SampleTimeoutMain.ERROR, this);
                        a.onError(e);
                        return;
                    }
                    a.onNext(o.value);
                    if (r == Long.MAX_VALUE) {
                        continue;
                    }
                    SampleTimeoutMain.REQUESTED.decrementAndGet(this);
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, final Queue<SampleTimeoutOther<T, U>> q) {
            if (this.cancelled) {
                Operators.onDiscardQueueWithClear(q, this.ctx, SampleTimeoutOther::toStream);
                return true;
            }
            if (d) {
                final Throwable e = Exceptions.terminate(SampleTimeoutMain.ERROR, this);
                if (e != null && e != Exceptions.TERMINATED) {
                    this.cancel();
                    Operators.onDiscardQueueWithClear(q, this.ctx, SampleTimeoutOther::toStream);
                    a.onError(e);
                    return true;
                }
                if (empty) {
                    a.onComplete();
                    return true;
                }
            }
            return false;
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(SampleTimeoutMain.class, Subscription.class, "s");
            OTHER = AtomicReferenceFieldUpdater.newUpdater(SampleTimeoutMain.class, Subscription.class, "other");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(SampleTimeoutMain.class, "requested");
            WIP = AtomicIntegerFieldUpdater.newUpdater(SampleTimeoutMain.class, "wip");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(SampleTimeoutMain.class, Throwable.class, "error");
            INDEX = AtomicLongFieldUpdater.newUpdater(SampleTimeoutMain.class, "index");
        }
    }
    
    static final class SampleTimeoutOther<T, U> extends Operators.DeferredSubscription implements InnerConsumer<U>
    {
        final SampleTimeoutMain<T, U> main;
        final T value;
        final long index;
        volatile int once;
        static final AtomicIntegerFieldUpdater<SampleTimeoutOther> ONCE;
        
        SampleTimeoutOther(final SampleTimeoutMain<T, U> main, final T value, final long index) {
            this.main = main;
            this.value = value;
            this.index = index;
        }
        
        @Override
        public Context currentContext() {
            return this.main.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.once == 1;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.main;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (this.set(s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final U t) {
            if (SampleTimeoutOther.ONCE.compareAndSet(this, 0, 1)) {
                this.cancel();
                this.main.otherNext(this);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (SampleTimeoutOther.ONCE.compareAndSet(this, 0, 1)) {
                this.main.otherError(this.index, t);
            }
            else {
                Operators.onErrorDropped(t, this.main.currentContext());
            }
        }
        
        @Override
        public void onComplete() {
            if (SampleTimeoutOther.ONCE.compareAndSet(this, 0, 1)) {
                this.main.otherNext(this);
            }
        }
        
        final Stream<T> toStream() {
            return Stream.of(this.value);
        }
        
        static {
            ONCE = AtomicIntegerFieldUpdater.newUpdater(SampleTimeoutOther.class, "once");
        }
    }
}
