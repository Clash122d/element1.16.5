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
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class FluxSampleFirst<T, U> extends InternalFluxOperator<T, T>
{
    final Function<? super T, ? extends Publisher<U>> throttler;
    
    FluxSampleFirst(final Flux<? extends T> source, final Function<? super T, ? extends Publisher<U>> throttler) {
        super(source);
        this.throttler = Objects.requireNonNull(throttler, "throttler");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final SampleFirstMain<T, U> main = new SampleFirstMain<T, U>(actual, this.throttler);
        actual.onSubscribe(main);
        return main;
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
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
    
    static final class SampleFirstMain<T, U> implements InnerOperator<T, T>
    {
        final Function<? super T, ? extends Publisher<U>> throttler;
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        volatile boolean gate;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<SampleFirstMain, Subscription> S;
        volatile Subscription other;
        static final AtomicReferenceFieldUpdater<SampleFirstMain, Subscription> OTHER;
        volatile long requested;
        static final AtomicLongFieldUpdater<SampleFirstMain> REQUESTED;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<SampleFirstMain> WIP;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<SampleFirstMain, Throwable> ERROR;
        
        SampleFirstMain(final CoreSubscriber<? super T> actual, final Function<? super T, ? extends Publisher<U>> throttler) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.throttler = throttler;
        }
        
        @Override
        public final CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.other));
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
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
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(SampleFirstMain.REQUESTED, this, n);
            }
        }
        
        @Override
        public void cancel() {
            Operators.terminate(SampleFirstMain.S, this);
            Operators.terminate(SampleFirstMain.OTHER, this);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(SampleFirstMain.S, this, s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.gate) {
                this.gate = true;
                if (this.wip != 0 || !SampleFirstMain.WIP.compareAndSet(this, 0, 1)) {
                    return;
                }
                this.actual.onNext(t);
                if (SampleFirstMain.WIP.decrementAndGet(this) != 0) {
                    this.handleTermination();
                    return;
                }
                Publisher<U> p;
                try {
                    p = Objects.requireNonNull((Publisher<U>)this.throttler.apply(t), "The throttler returned a null publisher");
                }
                catch (final Throwable e) {
                    Operators.terminate(SampleFirstMain.S, this);
                    this.error(Operators.onOperatorError(null, e, t, this.ctx));
                    return;
                }
                final SampleFirstOther<U> other = new SampleFirstOther<U>(this);
                if (Operators.replace(SampleFirstMain.OTHER, this, other)) {
                    p = Operators.toFluxOrMono(p);
                    p.subscribe(other);
                }
            }
            else {
                Operators.onDiscard(t, this.ctx);
            }
        }
        
        void handleTermination() {
            final Throwable e = Exceptions.terminate(SampleFirstMain.ERROR, this);
            if (e != null && e != Exceptions.TERMINATED) {
                this.actual.onError(e);
            }
            else {
                this.actual.onComplete();
            }
        }
        
        void error(final Throwable e) {
            if (Exceptions.addThrowable(SampleFirstMain.ERROR, this, e)) {
                if (SampleFirstMain.WIP.getAndIncrement(this) == 0) {
                    this.handleTermination();
                }
            }
            else {
                Operators.onErrorDropped(e, this.ctx);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            Operators.terminate(SampleFirstMain.OTHER, this);
            this.error(t);
        }
        
        @Override
        public void onComplete() {
            Operators.terminate(SampleFirstMain.OTHER, this);
            if (SampleFirstMain.WIP.getAndIncrement(this) == 0) {
                this.handleTermination();
            }
        }
        
        void otherNext() {
            this.gate = false;
        }
        
        void otherError(final Throwable e) {
            Operators.terminate(SampleFirstMain.S, this);
            this.error(e);
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(SampleFirstMain.class, Subscription.class, "s");
            OTHER = AtomicReferenceFieldUpdater.newUpdater(SampleFirstMain.class, Subscription.class, "other");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(SampleFirstMain.class, "requested");
            WIP = AtomicIntegerFieldUpdater.newUpdater(SampleFirstMain.class, "wip");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(SampleFirstMain.class, Throwable.class, "error");
        }
    }
    
    static final class SampleFirstOther<U> extends Operators.DeferredSubscription implements InnerConsumer<U>
    {
        final SampleFirstMain<?, U> main;
        
        SampleFirstOther(final SampleFirstMain<?, U> main) {
            this.main = main;
        }
        
        @Override
        public Context currentContext() {
            return this.main.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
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
            this.cancel();
            this.main.otherNext();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.main.otherError(t);
        }
        
        @Override
        public void onComplete() {
            this.main.otherNext();
        }
    }
}
