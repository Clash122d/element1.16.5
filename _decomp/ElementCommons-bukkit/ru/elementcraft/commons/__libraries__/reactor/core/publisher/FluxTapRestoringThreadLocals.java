// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import io.micrometer.context.ContextSnapshot;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.observability.SignalListener;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.observability.SignalListenerFactory;

final class FluxTapRestoringThreadLocals<T, STATE> extends FluxOperator<T, T>
{
    final SignalListenerFactory<T, STATE> tapFactory;
    final STATE commonTapState;
    
    FluxTapRestoringThreadLocals(final Flux<? extends T> source, final SignalListenerFactory<T, STATE> tapFactory) {
        super(source);
        this.tapFactory = tapFactory;
        this.commonTapState = tapFactory.initializePublisherState(source);
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapRestoringThreadLocals.tapFactory:Lru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListenerFactory;
        //     4: aload_0         /* this */
        //     5: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapRestoringThreadLocals.source:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/Flux;
        //     8: aload_1         /* actual */
        //     9: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
        //    14: invokeinterface ru/elementcraft/commons/__libraries__/reactor/util/context/Context.readOnly:()Lru/elementcraft/commons/__libraries__/reactor/util/context/ContextView;
        //    19: aload_0         /* this */
        //    20: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapRestoringThreadLocals.commonTapState:Ljava/lang/Object;
        //    23: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListenerFactory.createListener:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher;Lru/elementcraft/commons/__libraries__/reactor/util/context/ContextView;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener;
        //    28: astore_2        /* signalListener */
        //    29: goto            39
        //    32: astore_3        /* generatorError */
        //    33: aload_1         /* actual */
        //    34: aload_3         /* generatorError */
        //    35: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.error:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscriber;Ljava/lang/Throwable;)V
        //    38: return         
        //    39: aload_2         /* signalListener */
        //    40: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener.doFirst:()V
        //    45: goto            62
        //    48: astore_3        /* listenerError */
        //    49: aload_2         /* signalListener */
        //    50: aload_3         /* listenerError */
        //    51: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener.handleListenerError:(Ljava/lang/Throwable;)V
        //    56: aload_1         /* actual */
        //    57: aload_3         /* listenerError */
        //    58: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.error:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscriber;Ljava/lang/Throwable;)V
        //    61: return         
        //    62: aload_2         /* signalListener */
        //    63: aload_1         /* actual */
        //    64: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
        //    69: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener.addToContext:(Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
        //    74: astore_3        /* alteredContext */
        //    75: goto            108
        //    78: astore          e
        //    80: new             Ljava/lang/IllegalStateException;
        //    83: dup            
        //    84: ldc             "Unable to augment tap Context at subscription via addToContext"
        //    86: aload           e
        //    88: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //    91: astore          listenerError
        //    93: aload_2         /* signalListener */
        //    94: aload           listenerError
        //    96: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener.handleListenerError:(Ljava/lang/Throwable;)V
        //   101: aload_1         /* actual */
        //   102: aload           listenerError
        //   104: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.error:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscriber;Ljava/lang/Throwable;)V
        //   107: return         
        //   108: aload_3         /* alteredContext */
        //   109: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/ContextPropagation.setThreadLocals:(Ljava/lang/Object;)Lio/micrometer/context/ContextSnapshot$Scope;
        //   112: astore          ignored
        //   114: aconst_null    
        //   115: astore          5
        //   117: aload_0         /* this */
        //   118: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapRestoringThreadLocals.source:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/Flux;
        //   121: new             Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapRestoringThreadLocals$TapSubscriber;
        //   124: dup            
        //   125: aload_1         /* actual */
        //   126: aload_2         /* signalListener */
        //   127: aload_3         /* alteredContext */
        //   128: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapRestoringThreadLocals$TapSubscriber.<init>:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;Lru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)V
        //   131: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/Flux.subscribe:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;)V
        //   134: aload           ignored
        //   136: ifnull          229
        //   139: aload           5
        //   141: ifnull          166
        //   144: aload           ignored
        //   146: invokeinterface io/micrometer/context/ContextSnapshot$Scope.close:()V
        //   151: goto            229
        //   154: astore          6
        //   156: aload           5
        //   158: aload           6
        //   160: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   163: goto            229
        //   166: aload           ignored
        //   168: invokeinterface io/micrometer/context/ContextSnapshot$Scope.close:()V
        //   173: goto            229
        //   176: astore          6
        //   178: aload           6
        //   180: astore          5
        //   182: aload           6
        //   184: athrow         
        //   185: astore          7
        //   187: aload           ignored
        //   189: ifnull          226
        //   192: aload           5
        //   194: ifnull          219
        //   197: aload           ignored
        //   199: invokeinterface io/micrometer/context/ContextSnapshot$Scope.close:()V
        //   204: goto            226
        //   207: astore          8
        //   209: aload           5
        //   211: aload           8
        //   213: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   216: goto            226
        //   219: aload           ignored
        //   221: invokeinterface io/micrometer/context/ContextSnapshot$Scope.close:()V
        //   226: aload           7
        //   228: athrow         
        //   229: return         
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber<-TT;>;)V
        //    StackMapTable: 00 0E 60 07 00 37 FC 00 06 07 00 51 48 07 00 37 0D 4F 07 00 37 FC 00 1D 07 00 41 FF 00 2D 00 06 07 00 02 07 00 3B 07 00 51 07 00 41 07 00 0B 07 00 37 00 01 07 00 37 0B 49 07 00 37 48 07 00 37 FF 00 15 00 08 07 00 02 07 00 3B 07 00 51 07 00 41 07 00 0B 07 00 37 00 07 00 37 00 01 07 00 37 0B 06 FF 00 02 00 04 07 00 02 07 00 3B 07 00 51 07 00 41 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  0      29     32     39     Ljava/lang/Throwable;
        //  39     45     48     62     Ljava/lang/Throwable;
        //  62     75     78     108    Ljava/lang/Throwable;
        //  144    151    154    166    Ljava/lang/Throwable;
        //  117    134    176    185    Ljava/lang/Throwable;
        //  117    134    185    229    Any
        //  197    204    207    219    Ljava/lang/Throwable;
        //  176    187    185    229    Any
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
        //    11: aload_1         /* key */
        //    12: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/publisher/InternalProducerAttr.INSTANCE:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/InternalProducerAttr;
        //    15: if_acmpne       23
        //    18: iconst_1       
        //    19: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    22: areturn        
        //    23: aload_0         /* this */
        //    24: aload_1         /* key */
        //    25: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxOperator.scanUnsafe:(Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr;)Ljava/lang/Object;
        //    28: areturn        
        //    StackMapTable: 00 02 0B 0B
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
    
    static class TapSubscriber<T> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final Fuseable.ConditionalSubscriber<? super T> actualConditional;
        final Context context;
        final SignalListener<T> listener;
        boolean done;
        Subscription s;
        
        TapSubscriber(final CoreSubscriber<? super T> actual, final SignalListener<T> signalListener, final Context ctx) {
            this.actual = actual;
            this.listener = signalListener;
            this.context = ctx;
            if (actual instanceof Fuseable.ConditionalSubscriber) {
                this.actualConditional = (Fuseable.ConditionalSubscriber)actual;
            }
            else {
                this.actualConditional = null;
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public Context currentContext() {
            return this.context;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            if (key == InternalProducerAttr.INSTANCE) {
                return true;
            }
            return super.scanUnsafe(key);
        }
        
        protected void handleListenerErrorPreSubscription(final Throwable listenerError, final Subscription toCancel) {
            toCancel.cancel();
            this.listener.handleListenerError(listenerError);
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                Operators.error(this.actual, listenerError);
            }
        }
        
        protected void handleListenerErrorAndTerminate(final Throwable listenerError) {
            this.s.cancel();
            this.listener.handleListenerError(listenerError);
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                this.actual.onError(listenerError);
            }
        }
        
        protected void handleListenerErrorMultipleAndTerminate(final Throwable listenerError, final Throwable originalError) {
            this.s.cancel();
            this.listener.handleListenerError(listenerError);
            final RuntimeException multiple = Exceptions.multiple(listenerError, originalError);
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                this.actual.onError(multiple);
            }
        }
        
        protected void handleListenerErrorPostTermination(final Throwable listenerError) {
            this.listener.handleListenerError(listenerError);
            Operators.onErrorDropped(listenerError, this.actual.currentContext());
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                try {
                    this.listener.doOnSubscription();
                }
                catch (final Throwable observerError) {
                    this.handleListenerErrorPreSubscription(observerError, s);
                    return;
                }
                try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                    this.actual.onSubscribe(this);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                try {
                    this.listener.doOnMalformedOnNext(t);
                }
                catch (final Throwable observerError) {
                    this.handleListenerErrorPostTermination(observerError);
                }
                finally {
                    Operators.onNextDropped(t, this.currentContext());
                }
                return;
            }
            try {
                this.listener.doOnNext(t);
            }
            catch (final Throwable observerError) {
                this.handleListenerErrorAndTerminate(observerError);
                return;
            }
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                this.actual.onNext(t);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                if (this.actualConditional != null) {
                    if (!this.actualConditional.tryOnNext(t)) {
                        return false;
                    }
                }
                else {
                    this.actual.onNext(t);
                }
            }
            try {
                this.listener.doOnNext(t);
            }
            catch (final Throwable listenerError) {
                this.handleListenerErrorAndTerminate(listenerError);
            }
            return true;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                try {
                    this.listener.doOnMalformedOnError(t);
                }
                catch (final Throwable observerError) {
                    this.handleListenerErrorPostTermination(observerError);
                }
                finally {
                    Operators.onErrorDropped(t, this.currentContext());
                }
                return;
            }
            this.done = true;
            try {
                this.listener.doOnError(t);
            }
            catch (final Throwable observerError) {
                this.handleListenerErrorMultipleAndTerminate(observerError, t);
                return;
            }
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                this.actual.onError(t);
            }
            try {
                this.listener.doAfterError(t);
                this.listener.doFinally(SignalType.ON_ERROR);
            }
            catch (final Throwable observerError) {
                this.handleListenerErrorPostTermination(observerError);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                try {
                    this.listener.doOnMalformedOnComplete();
                }
                catch (final Throwable observerError) {
                    this.handleListenerErrorPostTermination(observerError);
                }
                return;
            }
            this.done = true;
            try {
                this.listener.doOnComplete();
            }
            catch (final Throwable observerError) {
                this.handleListenerErrorAndTerminate(observerError);
                return;
            }
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                this.actual.onComplete();
            }
            try {
                this.listener.doAfterComplete();
                this.listener.doFinally(SignalType.ON_COMPLETE);
            }
            catch (final Throwable observerError) {
                this.handleListenerErrorPostTermination(observerError);
            }
        }
        
        @Override
        public void request(final long n) {
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.context)) {
                if (Operators.validate(n)) {
                    try {
                        this.listener.doOnRequest(n);
                    }
                    catch (final Throwable observerError) {
                        this.handleListenerErrorAndTerminate(observerError);
                        return;
                    }
                    this.s.request(n);
                }
            }
        }
        
        @Override
        public void cancel() {
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.context)) {
                try {
                    this.listener.doOnCancel();
                }
                catch (final Throwable observerError) {
                    this.handleListenerErrorAndTerminate(observerError);
                    return;
                }
                try {
                    this.s.cancel();
                }
                finally {
                    try {
                        this.listener.doFinally(SignalType.CANCEL);
                    }
                    catch (final Throwable observerError2) {
                        this.handleListenerErrorAndTerminate(observerError2);
                    }
                }
            }
        }
    }
}
