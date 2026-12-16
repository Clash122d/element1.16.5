// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.observability.SignalListenerFactory;

final class MonoTapRestoringThreadLocals<T, STATE> extends MonoOperator<T, T>
{
    final SignalListenerFactory<T, STATE> tapFactory;
    final STATE commonTapState;
    
    MonoTapRestoringThreadLocals(final Mono<? extends T> source, final SignalListenerFactory<T, STATE> tapFactory) {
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
        //     1: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/MonoTapRestoringThreadLocals.tapFactory:Lru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListenerFactory;
        //     4: aload_0         /* this */
        //     5: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/MonoTapRestoringThreadLocals.source:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/Mono;
        //     8: aload_1         /* actual */
        //     9: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
        //    14: invokeinterface ru/elementcraft/commons/__libraries__/reactor/util/context/Context.readOnly:()Lru/elementcraft/commons/__libraries__/reactor/util/context/ContextView;
        //    19: aload_0         /* this */
        //    20: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/MonoTapRestoringThreadLocals.commonTapState:Ljava/lang/Object;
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
        //    75: goto            104
        //    78: astore          e
        //    80: aload_2         /* signalListener */
        //    81: new             Ljava/lang/IllegalStateException;
        //    84: dup            
        //    85: ldc             "Unable to augment tap Context at construction via addToContext"
        //    87: aload           e
        //    89: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //    92: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener.handleListenerError:(Ljava/lang/Throwable;)V
        //    97: aload_1         /* actual */
        //    98: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
        //   103: astore_3        /* alteredContext */
        //   104: aload_3         /* alteredContext */
        //   105: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/ContextPropagation.setThreadLocals:(Ljava/lang/Object;)Lio/micrometer/context/ContextSnapshot$Scope;
        //   108: astore          ignored
        //   110: aconst_null    
        //   111: astore          5
        //   113: aload_0         /* this */
        //   114: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/MonoTapRestoringThreadLocals.source:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/Mono;
        //   117: new             Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapRestoringThreadLocals$TapSubscriber;
        //   120: dup            
        //   121: aload_1         /* actual */
        //   122: aload_2         /* signalListener */
        //   123: aload_3         /* alteredContext */
        //   124: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxTapRestoringThreadLocals$TapSubscriber.<init>:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;Lru/elementcraft/commons/__libraries__/reactor/core/observability/SignalListener;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)V
        //   127: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/Mono.subscribe:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;)V
        //   130: aload           ignored
        //   132: ifnull          225
        //   135: aload           5
        //   137: ifnull          162
        //   140: aload           ignored
        //   142: invokeinterface io/micrometer/context/ContextSnapshot$Scope.close:()V
        //   147: goto            225
        //   150: astore          6
        //   152: aload           5
        //   154: aload           6
        //   156: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   159: goto            225
        //   162: aload           ignored
        //   164: invokeinterface io/micrometer/context/ContextSnapshot$Scope.close:()V
        //   169: goto            225
        //   172: astore          6
        //   174: aload           6
        //   176: astore          5
        //   178: aload           6
        //   180: athrow         
        //   181: astore          7
        //   183: aload           ignored
        //   185: ifnull          222
        //   188: aload           5
        //   190: ifnull          215
        //   193: aload           ignored
        //   195: invokeinterface io/micrometer/context/ContextSnapshot$Scope.close:()V
        //   200: goto            222
        //   203: astore          8
        //   205: aload           5
        //   207: aload           8
        //   209: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   212: goto            222
        //   215: aload           ignored
        //   217: invokeinterface io/micrometer/context/ContextSnapshot$Scope.close:()V
        //   222: aload           7
        //   224: athrow         
        //   225: return         
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber<-TT;>;)V
        //    StackMapTable: 00 0E 60 07 00 39 FC 00 06 07 00 53 48 07 00 39 0D 4F 07 00 39 FC 00 19 07 00 43 FF 00 2D 00 06 07 00 02 07 00 3D 07 00 53 07 00 43 07 00 08 07 00 39 00 01 07 00 39 0B 49 07 00 39 48 07 00 39 FF 00 15 00 08 07 00 02 07 00 3D 07 00 53 07 00 43 07 00 08 07 00 39 00 07 00 39 00 01 07 00 39 0B 06 FF 00 02 00 04 07 00 02 07 00 3D 07 00 53 07 00 43 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  0      29     32     39     Ljava/lang/Throwable;
        //  39     45     48     62     Ljava/lang/Throwable;
        //  62     75     78     104    Ljava/lang/Throwable;
        //  140    147    150    162    Ljava/lang/Throwable;
        //  113    130    172    181    Ljava/lang/Throwable;
        //  113    130    181    225    Any
        //  193    200    203    215    Ljava/lang/Throwable;
        //  172    183    181    225    Any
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
        //     1: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr.PREFETCH:Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr;
        //     4: if_acmpne       12
        //     7: iconst_m1      
        //     8: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    11: areturn        
        //    12: aload_1         /* key */
        //    13: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr.RUN_STYLE:Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr;
        //    16: if_acmpne       23
        //    19: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr$RunStyle.SYNC:Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr$RunStyle;
        //    22: areturn        
        //    23: aload_1         /* key */
        //    24: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/publisher/InternalProducerAttr.INSTANCE:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/InternalProducerAttr;
        //    27: if_acmpne       35
        //    30: iconst_1       
        //    31: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    34: areturn        
        //    35: aload_0         /* this */
        //    36: aload_1         /* key */
        //    37: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/MonoOperator.scanUnsafe:(Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr;)Ljava/lang/Object;
        //    40: areturn        
        //    StackMapTable: 00 03 0C 0A 0B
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
}
