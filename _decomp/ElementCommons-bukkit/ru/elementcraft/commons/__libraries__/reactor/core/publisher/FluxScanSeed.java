// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.function.BiFunction;

final class FluxScanSeed<T, R> extends InternalFluxOperator<T, R>
{
    final BiFunction<R, ? super T, R> accumulator;
    final Supplier<R> initialSupplier;
    
    FluxScanSeed(final Flux<? extends T> source, final Supplier<R> initialSupplier, final BiFunction<R, ? super T, R> accumulator) {
        super(source);
        this.accumulator = Objects.requireNonNull(accumulator, "accumulator");
        this.initialSupplier = Objects.requireNonNull(initialSupplier, "initialSupplier");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_1         /* actual */
        //     5: aload_0         /* this */
        //     6: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed.source:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/Flux;
        //     9: aload_0         /* this */
        //    10: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed.accumulator:Ljava/util/function/BiFunction;
        //    13: aload_0         /* this */
        //    14: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed.initialSupplier:Ljava/util/function/Supplier;
        //    17: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.<init>:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;Lru/elementcraft/commons/__libraries__/reactor/core/publisher/Flux;Ljava/util/function/BiFunction;Ljava/util/function/Supplier;)V
        //    20: astore_2        /* coordinator */
        //    21: aload_1         /* actual */
        //    22: aload_2         /* coordinator */
        //    23: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onSubscribe:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;)V
        //    28: aload_2         /* coordinator */
        //    29: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.isCancelled:()Z
        //    32: ifne            39
        //    35: aload_2         /* coordinator */
        //    36: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.onComplete:()V
        //    39: aconst_null    
        //    40: areturn        
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber<-TR;>;)Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber<-TT;>;
        //    StackMapTable: 00 01 FC 00 27 07 00 0B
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
        //     at com.strobel.assembler.metadata.CoreMetadataFactory$UnresolvedGenericType.accept(CoreMetadataFactory.java:653)
        //     at com.strobel.assembler.metadata.DefaultTypeVisitor.visit(DefaultTypeVisitor.java:25)
        //     at com.strobel.assembler.metadata.DefaultTypeVisitor.visit(DefaultTypeVisitor.java:21)
        //     at com.strobel.assembler.metadata.MetadataHelper.getSuperType(MetadataHelper.java:1369)
        //     at com.strobel.assembler.metadata.MetadataHelper$8.visitClassType(MetadataHelper.java:2163)
        //     at com.strobel.assembler.metadata.MetadataHelper$8.visitParameterizedType(MetadataHelper.java:2221)
        //     at com.strobel.assembler.metadata.MetadataHelper$8.visitParameterizedType(MetadataHelper.java:2146)
        //     at com.strobel.assembler.metadata.CoreMetadataFactory$UnresolvedGenericType.accept(CoreMetadataFactory.java:653)
        //     at com.strobel.assembler.metadata.DefaultTypeVisitor.visit(DefaultTypeVisitor.java:25)
        //     at com.strobel.assembler.metadata.MetadataHelper.asSuper(MetadataHelper.java:833)
        //     at com.strobel.assembler.metadata.MetadataHelper.asMemberOf(MetadataHelper.java:945)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2496)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferBinaryExpression(TypeAnalysis.java:2124)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1545)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1565)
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
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ScanSeedCoordinator<T, R> extends Operators.MultiSubscriptionSubscriber<R, R>
    {
        final Supplier<R> initialSupplier;
        final Flux<? extends T> source;
        final BiFunction<R, ? super T, R> accumulator;
        volatile int wip;
        long produced;
        private ScanSeedSubscriber<T, R> seedSubscriber;
        static final AtomicIntegerFieldUpdater<ScanSeedCoordinator> WIP;
        
        ScanSeedCoordinator(final CoreSubscriber<? super R> actual, final Flux<? extends T> source, final BiFunction<R, ? super T, R> accumulator, final Supplier<R> initialSupplier) {
            super(actual);
            this.source = source;
            this.accumulator = accumulator;
            this.initialSupplier = initialSupplier;
        }
        
        @Override
        public void onComplete() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     3: aload_0         /* this */
            //     4: invokevirtual   java/util/concurrent/atomic/AtomicIntegerFieldUpdater.getAndIncrement:(Ljava/lang/Object;)I
            //     7: ifne            173
            //    10: aload_0         /* this */
            //    11: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.isCancelled:()Z
            //    14: ifeq            18
            //    17: return         
            //    18: aconst_null    
            //    19: aload_0         /* this */
            //    20: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.seedSubscriber:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedSubscriber;
            //    23: if_acmpeq       47
            //    26: aload_0         /* this */
            //    27: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.subscription:Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;
            //    30: aload_0         /* this */
            //    31: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.seedSubscriber:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedSubscriber;
            //    34: if_acmpne       47
            //    37: aload_0         /* this */
            //    38: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    41: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onComplete:()V
            //    46: return         
            //    47: aload_0         /* this */
            //    48: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.produced:J
            //    51: lstore_1        /* c */
            //    52: lload_1         /* c */
            //    53: lconst_0       
            //    54: lcmp           
            //    55: ifeq            68
            //    58: aload_0         /* this */
            //    59: lconst_0       
            //    60: putfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.produced:J
            //    63: aload_0         /* this */
            //    64: lload_1         /* c */
            //    65: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.produced:(J)V
            //    68: aconst_null    
            //    69: aload_0         /* this */
            //    70: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.seedSubscriber:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedSubscriber;
            //    73: if_acmpne       144
            //    76: aload_0         /* this */
            //    77: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.initialSupplier:Ljava/util/function/Supplier;
            //    80: invokeinterface java/util/function/Supplier.get:()Ljava/lang/Object;
            //    85: ldc             "The initial value supplied is null"
            //    87: invokestatic    java/util/Objects.requireNonNull:(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
            //    90: astore_3        /* initialValue */
            //    91: goto            115
            //    94: astore          e
            //    96: aload_0         /* this */
            //    97: aload           e
            //    99: aload_0         /* this */
            //   100: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //   103: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
            //   108: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.onOperatorError:(Ljava/lang/Throwable;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)Ljava/lang/Throwable;
            //   111: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.onError:(Ljava/lang/Throwable;)V
            //   114: return         
            //   115: aload_0         /* this */
            //   116: aload_0         /* this */
            //   117: aload_3         /* initialValue */
            //   118: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.scalarSubscription:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;
            //   121: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.onSubscribe:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;)V
            //   124: aload_0         /* this */
            //   125: new             Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedSubscriber;
            //   128: dup            
            //   129: aload_0         /* this */
            //   130: aload_0         /* this */
            //   131: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.accumulator:Ljava/util/function/BiFunction;
            //   134: aload_3         /* initialValue */
            //   135: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedSubscriber.<init>:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;Ljava/util/function/BiFunction;Ljava/lang/Object;)V
            //   138: putfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.seedSubscriber:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedSubscriber;
            //   141: goto            155
            //   144: aload_0         /* this */
            //   145: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.source:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/Flux;
            //   148: aload_0         /* this */
            //   149: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.seedSubscriber:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedSubscriber;
            //   152: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/Flux.subscribe:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;)V
            //   155: aload_0         /* this */
            //   156: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.isCancelled:()Z
            //   159: ifeq            163
            //   162: return         
            //   163: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxScanSeed$ScanSeedCoordinator.WIP:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
            //   166: aload_0         /* this */
            //   167: invokevirtual   java/util/concurrent/atomic/AtomicIntegerFieldUpdater.decrementAndGet:(Ljava/lang/Object;)I
            //   170: ifne            10
            //   173: return         
            //    StackMapTable: 00 0A 0A 07 1C FC 00 14 04 59 07 00 40 FC 00 14 07 00 79 FA 00 1C 0A FA 00 07 09
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type                 
            //  -----  -----  -----  -----  ---------------------
            //  76     91     94     115    Ljava/lang/Throwable;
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
        public void onNext(final R r) {
            ++this.produced;
            this.actual.onNext(r);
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
            WIP = AtomicIntegerFieldUpdater.newUpdater(ScanSeedCoordinator.class, "wip");
        }
    }
    
    static final class ScanSeedSubscriber<T, R> implements InnerOperator<T, R>
    {
        final CoreSubscriber<? super R> actual;
        final BiFunction<R, ? super T, R> accumulator;
        Subscription s;
        R value;
        boolean done;
        
        ScanSeedSubscriber(final CoreSubscriber<? super R> actual, final BiFunction<R, ? super T, R> accumulator, final R initialValue) {
            this.actual = actual;
            this.accumulator = accumulator;
            this.value = initialValue;
        }
        
        @Override
        public CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.value = null;
            this.actual.onComplete();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            this.value = null;
            this.actual.onError(t);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            R r = this.value;
            try {
                r = Objects.requireNonNull(this.accumulator.apply(r, t), "The accumulator returned a null value");
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
                return;
            }
            this.actual.onNext(r);
            this.value = r;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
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
            return super.scanUnsafe(key);
        }
    }
}
