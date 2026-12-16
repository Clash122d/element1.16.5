// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxTimeout<T, U, V> extends InternalFluxOperator<T, T>
{
    final Publisher<U> firstTimeout;
    final Function<? super T, ? extends Publisher<V>> itemTimeout;
    final Publisher<? extends T> other;
    final String timeoutDescription;
    
    FluxTimeout(final Flux<? extends T> source, final Publisher<U> firstTimeout, final Function<? super T, ? extends Publisher<V>> itemTimeout, final String timeoutDescription) {
        super(source);
        this.firstTimeout = (Publisher<U>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)firstTimeout, "firstTimeout"));
        this.itemTimeout = Objects.requireNonNull(itemTimeout, "itemTimeout");
        this.other = null;
        this.timeoutDescription = addNameToTimeoutDescription(source, Objects.requireNonNull(timeoutDescription, "timeoutDescription is needed when no fallback"));
    }
    
    FluxTimeout(final Flux<? extends T> source, final Publisher<U> firstTimeout, final Function<? super T, ? extends Publisher<V>> itemTimeout, final Publisher<? extends T> other) {
        super(source);
        this.firstTimeout = (Publisher<U>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)firstTimeout, "firstTimeout"));
        this.itemTimeout = Objects.requireNonNull(itemTimeout, "itemTimeout");
        this.other = (Publisher<? extends T>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)other, "other"));
        this.timeoutDescription = null;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_1         /* actual */
        //     5: aload_0         /* this */
        //     6: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout.firstTimeout:Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher;
        //     9: aload_0         /* this */
        //    10: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout.itemTimeout:Ljava/util/function/Function;
        //    13: aload_0         /* this */
        //    14: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout.other:Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher;
        //    17: aload_0         /* this */
        //    18: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout.timeoutDescription:Ljava/lang/String;
        //    21: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.<init>:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher;Ljava/util/function/Function;Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher;Ljava/lang/String;)V
        //    24: areturn        
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber<-TT;>;)Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber<-TT;>;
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
        //     at com.strobel.assembler.metadata.MetadataHelper$9.visitClassType(MetadataHelper.java:2324)
        //     at com.strobel.assembler.metadata.MetadataHelper$9.visitParameterizedType(MetadataHelper.java:2343)
        //     at com.strobel.assembler.metadata.MetadataHelper$9.visitParameterizedType(MetadataHelper.java:2240)
        //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
        //     at com.strobel.assembler.metadata.DefaultTypeVisitor.visit(DefaultTypeVisitor.java:25)
        //     at com.strobel.assembler.metadata.DefaultTypeVisitor.visit(DefaultTypeVisitor.java:21)
        //     at com.strobel.assembler.metadata.MetadataHelper.getSuperType(MetadataHelper.java:1369)
        //     at com.strobel.assembler.metadata.MetadataHelper$8.visitClassType(MetadataHelper.java:2163)
        //     at com.strobel.assembler.metadata.MetadataHelper$8.visitParameterizedType(MetadataHelper.java:2221)
        //     at com.strobel.assembler.metadata.MetadataHelper$8.visitParameterizedType(MetadataHelper.java:2146)
        //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
        //     at com.strobel.assembler.metadata.DefaultTypeVisitor.visit(DefaultTypeVisitor.java:25)
        //     at com.strobel.assembler.metadata.MetadataHelper.asSuper(MetadataHelper.java:833)
        //     at com.strobel.assembler.metadata.MetadataHelper$6.visitClassType(MetadataHelper.java:1973)
        //     at com.strobel.assembler.metadata.MetadataHelper$6.visitParameterizedType(MetadataHelper.java:2024)
        //     at com.strobel.assembler.metadata.MetadataHelper$6.visitParameterizedType(MetadataHelper.java:1935)
        //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
        //     at com.strobel.assembler.metadata.DefaultTypeVisitor.visit(DefaultTypeVisitor.java:25)
        //     at com.strobel.assembler.metadata.MetadataHelper.isSubType(MetadataHelper.java:1408)
        //     at com.strobel.assembler.metadata.MetadataHelper.isSubType(MetadataHelper.java:648)
        //     at com.strobel.assembler.metadata.MetadataHelper$11.visitClassType(MetadataHelper.java:2911)
        //     at com.strobel.assembler.metadata.MetadataHelper$11.visitClassType(MetadataHelper.java:2887)
        //     at com.strobel.assembler.metadata.DefaultTypeVisitor.visitParameterizedType(DefaultTypeVisitor.java:65)
        //     at com.strobel.assembler.metadata.CoreMetadataFactory$UnresolvedGenericType.accept(CoreMetadataFactory.java:653)
        //     at com.strobel.assembler.metadata.DefaultTypeVisitor.visit(DefaultTypeVisitor.java:25)
        //     at com.strobel.assembler.metadata.MetadataHelper.asSubType(MetadataHelper.java:826)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferInitObject(TypeAnalysis.java:1944)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1317)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1670)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:373)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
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
    
    @Nullable
    static String addNameToTimeoutDescription(final Publisher<?> source, @Nullable final String timeoutDescription) {
        if (timeoutDescription == null) {
            return null;
        }
        final Scannable s = Scannable.from(source);
        if (s.isScanAvailable()) {
            return timeoutDescription + " in '" + s.name() + "'";
        }
        return timeoutDescription;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class TimeoutMainSubscriber<T, V> extends Operators.MultiSubscriptionSubscriber<T, T>
    {
        final Publisher<?> firstTimeout;
        final Function<? super T, ? extends Publisher<V>> itemTimeout;
        final Publisher<? extends T> other;
        final String timeoutDescription;
        Subscription s;
        volatile IndexedCancellable timeout;
        static final AtomicReferenceFieldUpdater<TimeoutMainSubscriber, IndexedCancellable> TIMEOUT;
        volatile long index;
        static final AtomicLongFieldUpdater<TimeoutMainSubscriber> INDEX;
        
        TimeoutMainSubscriber(final CoreSubscriber<? super T> actual, final Publisher<?> firstTimeout, final Function<? super T, ? extends Publisher<V>> itemTimeout, @Nullable final Publisher<? extends T> other, @Nullable final String timeoutDescription) {
            super(Operators.serialize((CoreSubscriber<? super O>)actual));
            this.itemTimeout = itemTimeout;
            this.other = other;
            this.timeoutDescription = timeoutDescription;
            this.firstTimeout = firstTimeout;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.s:Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;
            //     4: aload_1         /* s */
            //     5: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.validate:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;)Z
            //     8: ifeq            56
            //    11: aload_0         /* this */
            //    12: aload_1         /* s */
            //    13: putfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.s:Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;
            //    16: aload_0         /* this */
            //    17: aload_1         /* s */
            //    18: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.set:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;)V
            //    21: new             Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutTimeoutSubscriber;
            //    24: dup            
            //    25: aload_0         /* this */
            //    26: lconst_0       
            //    27: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutTimeoutSubscriber.<init>:(Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber;J)V
            //    30: astore_2        /* timeoutSubscriber */
            //    31: aload_0         /* this */
            //    32: aload_2         /* timeoutSubscriber */
            //    33: putfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.timeout:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$IndexedCancellable;
            //    36: aload_0         /* this */
            //    37: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    40: aload_0         /* this */
            //    41: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onSubscribe:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;)V
            //    46: aload_0         /* this */
            //    47: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.firstTimeout:Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher;
            //    50: aload_2         /* timeoutSubscriber */
            //    51: invokeinterface ru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher.subscribe:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscriber;)V
            //    56: return         
            //    StackMapTable: 00 01 38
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        @Override
        protected boolean shouldCancelCurrent() {
            return true;
        }
        
        @Override
        public void onNext(final T t) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.timeout:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$IndexedCancellable;
            //     4: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$IndexedCancellable.cancel:()V
            //     9: aload_0         /* this */
            //    10: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.index:J
            //    13: lstore_2        /* idx */
            //    14: lload_2         /* idx */
            //    15: ldc2_w          -9223372036854775808
            //    18: lcmp           
            //    19: ifne            45
            //    22: aload_0         /* this */
            //    23: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.s:Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;
            //    26: invokeinterface ru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription.cancel:()V
            //    31: aload_1         /* t */
            //    32: aload_0         /* this */
            //    33: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    36: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
            //    41: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.onNextDropped:(Ljava/lang/Object;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)V
            //    44: return         
            //    45: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.INDEX:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
            //    48: aload_0         /* this */
            //    49: lload_2         /* idx */
            //    50: lload_2         /* idx */
            //    51: lconst_1       
            //    52: ladd           
            //    53: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
            //    56: ifne            82
            //    59: aload_0         /* this */
            //    60: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.s:Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;
            //    63: invokeinterface ru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription.cancel:()V
            //    68: aload_1         /* t */
            //    69: aload_0         /* this */
            //    70: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    73: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
            //    78: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.onNextDropped:(Ljava/lang/Object;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)V
            //    81: return         
            //    82: aload_0         /* this */
            //    83: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    86: aload_1         /* t */
            //    87: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onNext:(Ljava/lang/Object;)V
            //    92: aload_0         /* this */
            //    93: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.producedOne:()V
            //    96: aload_0         /* this */
            //    97: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.itemTimeout:Ljava/util/function/Function;
            //   100: aload_1         /* t */
            //   101: invokeinterface java/util/function/Function.apply:(Ljava/lang/Object;)Ljava/lang/Object;
            //   106: ldc             "The itemTimeout returned a null Publisher"
            //   108: invokestatic    java/util/Objects.requireNonNull:(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
            //   111: checkcast       Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher;
            //   114: astore          p
            //   116: goto            147
            //   119: astore          e
            //   121: aload_0         /* this */
            //   122: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //   125: aload_0         /* this */
            //   126: aload           e
            //   128: aload_1         /* t */
            //   129: aload_0         /* this */
            //   130: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //   133: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
            //   138: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.onOperatorError:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;Ljava/lang/Throwable;Ljava/lang/Object;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)Ljava/lang/Throwable;
            //   141: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onError:(Ljava/lang/Throwable;)V
            //   146: return         
            //   147: new             Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutTimeoutSubscriber;
            //   150: dup            
            //   151: aload_0         /* this */
            //   152: lload_2         /* idx */
            //   153: lconst_1       
            //   154: ladd           
            //   155: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutTimeoutSubscriber.<init>:(Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber;J)V
            //   158: astore          ts
            //   160: aload_0         /* this */
            //   161: aload           ts
            //   163: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.setTimeout:(Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$IndexedCancellable;)Z
            //   166: ifne            170
            //   169: return         
            //   170: aload           p
            //   172: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.toFluxOrMono:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher;)Lru/elementcraft/commons/__libraries__/reactor/core/CorePublisher;
            //   175: aload           ts
            //   177: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CorePublisher.subscribe:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;)V
            //   182: return         
            //    Signature:
            //  (TT;)V
            //    StackMapTable: 00 05 FC 00 2D 04 24 64 07 00 74 FC 00 1B 07 00 67 FC 00 16 07 00 0E
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type                 
            //  -----  -----  -----  -----  ---------------------
            //  96     116    119    147    Ljava/lang/Throwable;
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
            //     at com.strobel.assembler.metadata.MetadataHelper.findCommonSuperTypeCore(MetadataHelper.java:278)
            //     at com.strobel.assembler.metadata.MetadataHelper.findCommonSuperType(MetadataHelper.java:203)
            //     at com.strobel.assembler.ir.Frame.merge(Frame.java:369)
            //     at com.strobel.assembler.ir.Frame.merge(Frame.java:273)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2262)
            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        @Override
        public void onError(final Throwable t) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.index:J
            //     4: lstore_2        /* idx */
            //     5: lload_2         /* idx */
            //     6: ldc2_w          -9223372036854775808
            //     9: lcmp           
            //    10: ifne            27
            //    13: aload_1         /* t */
            //    14: aload_0         /* this */
            //    15: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    18: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
            //    23: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.onErrorDropped:(Ljava/lang/Throwable;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)V
            //    26: return         
            //    27: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.INDEX:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
            //    30: aload_0         /* this */
            //    31: lload_2         /* idx */
            //    32: ldc2_w          -9223372036854775808
            //    35: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
            //    38: ifne            55
            //    41: aload_1         /* t */
            //    42: aload_0         /* this */
            //    43: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    46: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
            //    51: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.onErrorDropped:(Ljava/lang/Throwable;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)V
            //    54: return         
            //    55: aload_0         /* this */
            //    56: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.cancelTimeout:()V
            //    59: aload_0         /* this */
            //    60: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    63: aload_1         /* t */
            //    64: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onError:(Ljava/lang/Throwable;)V
            //    69: return         
            //    StackMapTable: 00 02 FC 00 1B 04 1B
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        @Override
        public void onComplete() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.index:J
            //     4: lstore_1        /* idx */
            //     5: lload_1         /* idx */
            //     6: ldc2_w          -9223372036854775808
            //     9: lcmp           
            //    10: ifne            14
            //    13: return         
            //    14: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.INDEX:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
            //    17: aload_0         /* this */
            //    18: lload_1         /* idx */
            //    19: ldc2_w          -9223372036854775808
            //    22: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
            //    25: ifne            29
            //    28: return         
            //    29: aload_0         /* this */
            //    30: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.cancelTimeout:()V
            //    33: aload_0         /* this */
            //    34: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    37: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onComplete:()V
            //    42: return         
            //    StackMapTable: 00 02 FC 00 0E 04 0E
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        void cancelTimeout() {
            IndexedCancellable s = this.timeout;
            if (s != CancelledIndexedCancellable.INSTANCE) {
                s = TimeoutMainSubscriber.TIMEOUT.getAndSet(this, CancelledIndexedCancellable.INSTANCE);
                if (s != null && s != CancelledIndexedCancellable.INSTANCE) {
                    s.cancel();
                }
            }
        }
        
        @Override
        public void cancel() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc2_w          -9223372036854775808
            //     4: putfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.index:J
            //     7: aload_0         /* this */
            //     8: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.cancelTimeout:()V
            //    11: aload_0         /* this */
            //    12: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators$MultiSubscriptionSubscriber.cancel:()V
            //    15: return         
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        boolean setTimeout(final IndexedCancellable newTimeout) {
            while (true) {
                final IndexedCancellable currentTimeout = this.timeout;
                if (currentTimeout == CancelledIndexedCancellable.INSTANCE) {
                    newTimeout.cancel();
                    return false;
                }
                if (currentTimeout != null && currentTimeout.index() >= newTimeout.index()) {
                    newTimeout.cancel();
                    return false;
                }
                if (TimeoutMainSubscriber.TIMEOUT.compareAndSet(this, currentTimeout, newTimeout)) {
                    if (currentTimeout != null) {
                        currentTimeout.cancel();
                    }
                    return true;
                }
            }
        }
        
        void doTimeout(final long i) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     4: lload_1         /* i */
            //     5: lcmp           
            //     6: ifne            27
            //     9: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.INDEX:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
            //    12: aload_0         /* this */
            //    13: lload_1         /* i */
            //    14: ldc2_w          -9223372036854775808
            //    17: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
            //    20: ifeq            27
            //    23: aload_0         /* this */
            //    24: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.handleTimeout:()V
            //    27: return         
            //    StackMapTable: 00 01 1B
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        void doError(final long i, final Throwable e) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     4: lload_1         /* i */
            //     5: lcmp           
            //     6: ifne            37
            //     9: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.INDEX:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
            //    12: aload_0         /* this */
            //    13: lload_1         /* i */
            //    14: ldc2_w          -9223372036854775808
            //    17: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
            //    20: ifeq            37
            //    23: aload_0         /* this */
            //    24: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators$MultiSubscriptionSubscriber.cancel:()V
            //    27: aload_0         /* this */
            //    28: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    31: aload_3        
            //    32: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onError:(Ljava/lang/Throwable;)V
            //    37: return         
            //    StackMapTable: 00 01 25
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        void handleTimeout() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     4: ifnonnull       57
            //     7: aload_0         /* this */
            //     8: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators$MultiSubscriptionSubscriber.cancel:()V
            //    11: aload_0         /* this */
            //    12: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    15: new             Ljava/util/concurrent/TimeoutException;
            //    18: dup            
            //    19: new             Ljava/lang/StringBuilder;
            //    22: dup            
            //    23: invokespecial   java/lang/StringBuilder.<init>:()V
            //    26: ldc             "Did not observe any item or terminal signal within "
            //    28: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //    31: aload_0         /* this */
            //    32: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.timeoutDescription:Ljava/lang/String;
            //    35: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //    38: ldc             " (and no fallback has been configured)"
            //    40: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //    43: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //    46: invokespecial   java/util/concurrent/TimeoutException.<init>:(Ljava/lang/String;)V
            //    49: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onError:(Ljava/lang/Throwable;)V
            //    54: goto            85
            //    57: aload_0         /* this */
            //    58: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.emptySubscription:()Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;
            //    61: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.set:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;)V
            //    64: aload_0         /* this */
            //    65: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.other:Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher;
            //    68: new             Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutOtherSubscriber;
            //    71: dup            
            //    72: aload_0         /* this */
            //    73: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutMainSubscriber.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    76: aload_0         /* this */
            //    77: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTimeout$TimeoutOtherSubscriber.<init>:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;Lru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators$MultiSubscriptionSubscriber;)V
            //    80: invokeinterface ru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher.subscribe:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscriber;)V
            //    85: return         
            //    StackMapTable: 00 02 39 1B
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
            //    13: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators$MultiSubscriptionSubscriber.scanUnsafe:(Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr;)Ljava/lang/Object;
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        static {
            TIMEOUT = AtomicReferenceFieldUpdater.newUpdater(TimeoutMainSubscriber.class, IndexedCancellable.class, "timeout");
            INDEX = AtomicLongFieldUpdater.newUpdater(TimeoutMainSubscriber.class, "index");
        }
    }
    
    static final class TimeoutOtherSubscriber<T> implements InnerConsumer<T>
    {
        final CoreSubscriber<? super T> actual;
        final Operators.MultiSubscriptionSubscriber<T, T> arbiter;
        
        TimeoutOtherSubscriber(final CoreSubscriber<? super T> actual, final Operators.MultiSubscriptionSubscriber<T, T> arbiter) {
            this.actual = actual;
            this.arbiter = arbiter;
        }
        
        @Override
        public Context currentContext() {
            return this.actual.currentContext();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.arbiter.set(s);
        }
        
        @Override
        public void onNext(final T t) {
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.actual.onComplete();
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }
    
    enum CancelledIndexedCancellable implements IndexedCancellable
    {
        INSTANCE;
        
        @Override
        public long index() {
            return Long.MAX_VALUE;
        }
        
        @Override
        public void cancel() {
        }
    }
    
    static final class TimeoutTimeoutSubscriber implements InnerConsumer<Object>, IndexedCancellable
    {
        final TimeoutMainSubscriber<?, ?> main;
        final long index;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<TimeoutTimeoutSubscriber, Subscription> S;
        
        TimeoutTimeoutSubscriber(final TimeoutMainSubscriber<?, ?> main, final long index) {
            this.main = main;
            this.index = index;
        }
        
        @Override
        public Context currentContext() {
            return this.main.currentContext();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (!TimeoutTimeoutSubscriber.S.compareAndSet(this, null, s)) {
                s.cancel();
                if (this.s != Operators.cancelledSubscription()) {
                    Operators.reportSubscriptionSet();
                }
            }
            else {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final Object t) {
            this.s.cancel();
            this.main.doTimeout(this.index);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.main.doError(this.index, t);
        }
        
        @Override
        public void onComplete() {
            this.main.doTimeout(this.index);
        }
        
        @Override
        public void cancel() {
            Subscription a = this.s;
            if (a != Operators.cancelledSubscription()) {
                a = TimeoutTimeoutSubscriber.S.getAndSet(this, Operators.cancelledSubscription());
                if (a != null && a != Operators.cancelledSubscription()) {
                    a.cancel();
                }
            }
        }
        
        @Override
        public long index() {
            return this.index;
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(TimeoutTimeoutSubscriber.class, Subscription.class, "s");
        }
    }
    
    interface IndexedCancellable
    {
        long index();
        
        void cancel();
    }
}
