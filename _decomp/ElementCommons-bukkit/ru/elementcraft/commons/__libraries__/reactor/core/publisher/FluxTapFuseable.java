// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.observability.SignalListener;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.observability.SignalListenerFactory;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxTapFuseable<T, STATE> extends InternalFluxOperator<T, T> implements Fuseable
{
    final SignalListenerFactory<T, STATE> tapFactory;
    final STATE commonTapState;
    
    FluxTapFuseable(final Flux<? extends T> source, final SignalListenerFactory<T, STATE> tapFactory) {
        super(source);
        this.tapFactory = tapFactory;
        this.commonTapState = tapFactory.initializePublisherState(source);
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) throws Throwable {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapFuseable.tapFactory:Lru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListenerFactory;
        //     4: aload_0         /* this */
        //     5: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapFuseable.source:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/Flux;
        //     8: aload_1         /* actual */
        //     9: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
        //    14: invokeinterface ru/elementcraft/commons/__libraries__/reactor/util/context/Context.readOnly:()Lru/elementcraft/commons/__libraries__/reactor/util/context/ContextView;
        //    19: aload_0         /* this */
        //    20: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapFuseable.commonTapState:Ljava/lang/Object;
        //    23: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListenerFactory.createListener:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher;Lru/elementcraft/commons/__libraries__/reactor/util/context/ContextView;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener;
        //    28: astore_2        /* signalListener */
        //    29: goto            40
        //    32: astore_3        /* generatorError */
        //    33: aload_1         /* actual */
        //    34: aload_3         /* generatorError */
        //    35: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.error:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscriber;Ljava/lang/Throwable;)V
        //    38: aconst_null    
        //    39: areturn        
        //    40: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/ContextPropagationSupport.isContextPropagationAvailable:()Z
        //    43: ifeq            64
        //    46: aload_2         /* signalListener */
        //    47: aload_1         /* actual */
        //    48: dup            
        //    49: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    52: pop            
        //    53: invokedynamic   BootstrapMethod #0, get:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;)Ljava/util/function/Supplier;
        //    58: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/ContextPropagation.contextRestoreForTap:(Lru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener;Ljava/util/function/Supplier;)Lru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener;
        //    61: goto            65
        //    64: aload_2         /* signalListener */
        //    65: astore_2        /* signalListener */
        //    66: aload_2         /* signalListener */
        //    67: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener.doFirst:()V
        //    72: goto            90
        //    75: astore_3        /* listenerError */
        //    76: aload_2         /* signalListener */
        //    77: aload_3         /* listenerError */
        //    78: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener.handleListenerError:(Ljava/lang/Throwable;)V
        //    83: aload_1         /* actual */
        //    84: aload_3         /* listenerError */
        //    85: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.error:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscriber;Ljava/lang/Throwable;)V
        //    88: aconst_null    
        //    89: areturn        
        //    90: aload_2         /* signalListener */
        //    91: aload_1         /* actual */
        //    92: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
        //    97: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener.addToContext:(Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
        //   102: astore_3        /* ctx */
        //   103: goto            137
        //   106: astore          e
        //   108: new             Ljava/lang/IllegalStateException;
        //   111: dup            
        //   112: ldc             "Unable to augment tap Context at subscription via addToContext"
        //   114: aload           e
        //   116: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   119: astore          listenerError
        //   121: aload_2         /* signalListener */
        //   122: aload           listenerError
        //   124: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener.handleListenerError:(Ljava/lang/Throwable;)V
        //   129: aload_1         /* actual */
        //   130: aload           listenerError
        //   132: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.error:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscriber;Ljava/lang/Throwable;)V
        //   135: aconst_null    
        //   136: areturn        
        //   137: aload_1         /* actual */
        //   138: instanceof      Lru/elementcraft/commons/__libraries__/reactor/core/Fuseable$ConditionalSubscriber;
        //   141: ifeq            158
        //   144: new             Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapFuseable$TapConditionalFuseableSubscriber;
        //   147: dup            
        //   148: aload_1         /* actual */
        //   149: checkcast       Lru/elementcraft/commons/__libraries__/reactor/core/Fuseable$ConditionalSubscriber;
        //   152: aload_2         /* signalListener */
        //   153: aload_3         /* ctx */
        //   154: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapFuseable$TapConditionalFuseableSubscriber.<init>:(Lru/elementcraft/commons/__libraries__/reactor/core/Fuseable$ConditionalSubscriber;Lru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)V
        //   157: areturn        
        //   158: new             Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapFuseable$TapFuseableSubscriber;
        //   161: dup            
        //   162: aload_1         /* actual */
        //   163: aload_2         /* signalListener */
        //   164: aload_3         /* ctx */
        //   165: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapFuseable$TapFuseableSubscriber.<init>:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;Lru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)V
        //   168: areturn        
        //    Exceptions:
        //  throws java.lang.Throwable
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber<-TT;>;)Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber<-TT;>;
        //    StackMapTable: 00 09 60 07 00 3F FC 00 07 07 00 59 17 40 07 00 59 49 07 00 3F 0E 4F 07 00 3F FC 00 1E 07 00 49 14
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  0      29     32     40     Ljava/lang/Throwable;
        //  66     72     75     90     Ljava/lang/Throwable;
        //  90     103    106    137    Ljava/lang/Throwable;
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
    
    static class TapFuseableSubscriber<T> extends FluxTap.TapSubscriber<T> implements QueueSubscription<T>
    {
        int mode;
        QueueSubscription<T> qs;
        
        TapFuseableSubscriber(final CoreSubscriber<? super T> actual, final SignalListener<T> signalListener, final Context ctx) {
            super(actual, signalListener, ctx);
        }
        
        protected RuntimeException handleObserverErrorInPoll(final Throwable listenerError) {
            this.qs.cancel();
            this.listener.handleListenerError(listenerError);
            return Exceptions.propagate(listenerError);
        }
        
        protected RuntimeException handleObserverErrorMultipleInPoll(final Throwable listenerError, final RuntimeException pollError) {
            this.qs.cancel();
            this.listener.handleListenerError(listenerError);
            return Exceptions.multiple(listenerError, pollError);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                if (!(s instanceof QueueSubscription)) {
                    this.handleListenerErrorPreSubscription(new IllegalStateException("Fuseable subscriber but no QueueSubscription"), s);
                    return;
                }
                this.s = s;
                this.qs = (QueueSubscription)s;
                try {
                    this.listener.doOnSubscription();
                }
                catch (final Throwable listenerError) {
                    this.handleListenerErrorPreSubscription(listenerError, s);
                    return;
                }
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if (this.qs == null) {
                return this.mode = 0;
            }
            this.mode = this.qs.requestFusion(requestedMode);
            try {
                this.listener.doOnFusion(this.mode);
                return this.mode;
            }
            catch (final Throwable listenerError) {
                if (this.mode == 2 || this.mode == 0) {
                    this.handleListenerErrorAndTerminate(listenerError);
                    return 0;
                }
                this.listener.handleListenerError(listenerError);
                return this.mode;
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.mode == 2) {
                this.actual.onNext(null);
                return;
            }
            super.onNext(t);
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.qs == null) {
                return null;
            }
            T v;
            try {
                v = this.qs.poll();
            }
            catch (final RuntimeException pollError) {
                try {
                    this.listener.doOnError(pollError);
                }
                catch (final Throwable listenerError) {
                    throw this.handleObserverErrorMultipleInPoll(listenerError, pollError);
                }
                try {
                    this.listener.doFinally(SignalType.ON_ERROR);
                }
                catch (final Throwable listenerError) {
                    throw this.handleObserverErrorMultipleInPoll(listenerError, pollError);
                }
                throw pollError;
            }
            Label_0131: {
                if (v == null) {
                    if (!this.done) {
                        if (this.mode != 1) {
                            break Label_0131;
                        }
                    }
                    try {
                        this.listener.doOnComplete();
                    }
                    catch (final Throwable listenerError2) {
                        throw this.handleObserverErrorInPoll(listenerError2);
                    }
                    try {
                        this.listener.doFinally(SignalType.ON_COMPLETE);
                    }
                    catch (final Throwable listenerError2) {
                        throw this.handleObserverErrorInPoll(listenerError2);
                    }
                    return null;
                }
            }
            if (v != null) {
                try {
                    this.listener.doOnNext(v);
                }
                catch (final Throwable listenerError2) {
                    if (this.mode == 1) {
                        throw this.handleObserverErrorInPoll(listenerError2);
                    }
                    this.handleListenerErrorAndTerminate(listenerError2);
                    return null;
                }
            }
            return v;
        }
        
        @Override
        public int size() {
            return (this.qs == null) ? 0 : this.qs.size();
        }
        
        @Override
        public boolean isEmpty() {
            return this.qs == null || this.qs.isEmpty();
        }
        
        @Override
        public void clear() {
            if (this.qs != null) {
                this.qs.clear();
            }
        }
    }
    
    static final class TapConditionalFuseableSubscriber<T> extends TapFuseableSubscriber<T> implements ConditionalSubscriber<T>
    {
        final ConditionalSubscriber<? super T> actualConditional;
        
        public TapConditionalFuseableSubscriber(final ConditionalSubscriber<? super T> actual, final SignalListener<T> signalListener, final Context ctx) {
            super(actual, signalListener, ctx);
            this.actualConditional = actual;
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.actualConditional.tryOnNext(t)) {
                try {
                    this.listener.doOnNext(t);
                }
                catch (final Throwable listenerError) {
                    this.handleListenerErrorAndTerminate(listenerError);
                }
                return true;
            }
            return false;
        }
    }
}
