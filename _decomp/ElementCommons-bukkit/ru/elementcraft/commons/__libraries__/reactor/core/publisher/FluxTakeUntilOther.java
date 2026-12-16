// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxTakeUntilOther<T, U> extends InternalFluxOperator<T, T>
{
    final Publisher<U> other;
    
    FluxTakeUntilOther(final Flux<? extends T> source, final Publisher<U> other) {
        super(source);
        this.other = (Publisher<U>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)other, "other"));
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final TakeUntilMainSubscriber<T> mainSubscriber = new TakeUntilMainSubscriber<T>(actual);
        final TakeUntilOtherSubscriber<U> otherSubscriber = new TakeUntilOtherSubscriber<U>(mainSubscriber);
        this.other.subscribe(otherSubscriber);
        return mainSubscriber;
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
    
    static final class TakeUntilOtherSubscriber<U> implements InnerConsumer<U>
    {
        final TakeUntilMainSubscriber<?> main;
        boolean once;
        
        TakeUntilOtherSubscriber(final TakeUntilMainSubscriber<?> main) {
            this.main = main;
        }
        
        @Override
        public Context currentContext() {
            return this.main.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.main.other == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.PARENT) {
                return this.main.other;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.main;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.main.setOther(s);
            s.request(Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final U t) {
            if (this.once) {
                return;
            }
            this.once = true;
            this.main.cancelOther();
            this.main.cancelMainAndComplete();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.once) {
                return;
            }
            this.once = true;
            this.main.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.once) {
                return;
            }
            this.once = true;
            this.main.cancelMainAndComplete();
        }
    }
    
    static final class TakeUntilMainSubscriber<T> implements InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        volatile Subscription main;
        static final AtomicReferenceFieldUpdater<TakeUntilMainSubscriber, Subscription> MAIN;
        volatile Subscription other;
        static final AtomicReferenceFieldUpdater<TakeUntilMainSubscriber, Subscription> OTHER;
        
        TakeUntilMainSubscriber(final CoreSubscriber<? super T> actual) {
            this.actual = Operators.serialize(actual);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.main;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.main == Operators.cancelledSubscription();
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
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.other));
        }
        
        void setOther(final Subscription s) {
            if (!TakeUntilMainSubscriber.OTHER.compareAndSet(this, null, s)) {
                s.cancel();
                if (this.other != Operators.cancelledSubscription()) {
                    Operators.reportSubscriptionSet();
                }
            }
        }
        
        @Override
        public void request(final long n) {
            this.main.request(n);
        }
        
        void cancelMainAndComplete() {
            Subscription s = this.main;
            if (s != Operators.cancelledSubscription()) {
                s = TakeUntilMainSubscriber.MAIN.getAndSet(this, Operators.cancelledSubscription());
                if (s != null && s != Operators.cancelledSubscription()) {
                    s.cancel();
                }
                if (s == null) {
                    Operators.complete(this.actual);
                }
                else {
                    this.actual.onComplete();
                }
            }
        }
        
        void cancelOther() {
            Subscription s = this.other;
            if (s != Operators.cancelledSubscription()) {
                s = TakeUntilMainSubscriber.OTHER.getAndSet(this, Operators.cancelledSubscription());
                if (s != null && s != Operators.cancelledSubscription()) {
                    s.cancel();
                }
            }
        }
        
        @Override
        public void cancel() {
            Subscription s = this.main;
            if (s != Operators.cancelledSubscription()) {
                s = TakeUntilMainSubscriber.MAIN.getAndSet(this, Operators.cancelledSubscription());
                if (s != null && s != Operators.cancelledSubscription()) {
                    s.cancel();
                }
            }
            this.cancelOther();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (!TakeUntilMainSubscriber.MAIN.compareAndSet(this, null, s)) {
                s.cancel();
                if (this.main != Operators.cancelledSubscription()) {
                    Operators.reportSubscriptionSet();
                }
            }
            else {
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.main == null && TakeUntilMainSubscriber.MAIN.compareAndSet(this, null, Operators.cancelledSubscription())) {
                Operators.error(this.actual, t);
                return;
            }
            this.cancelOther();
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.main == null && TakeUntilMainSubscriber.MAIN.compareAndSet(this, null, Operators.cancelledSubscription())) {
                Operators.complete(this.actual);
                return;
            }
            this.cancelOther();
            this.actual.onComplete();
        }
        
        static {
            MAIN = AtomicReferenceFieldUpdater.newUpdater(TakeUntilMainSubscriber.class, Subscription.class, "main");
            OTHER = AtomicReferenceFieldUpdater.newUpdater(TakeUntilMainSubscriber.class, Subscription.class, "other");
        }
    }
}
