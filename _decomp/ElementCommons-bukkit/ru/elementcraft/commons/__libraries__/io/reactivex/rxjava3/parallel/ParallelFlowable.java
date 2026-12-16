// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.ParallelCollector;
import java.util.stream.Collector;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.ParallelFlatMapStream;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.ParallelMapTryOptional;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.ParallelMapOptional;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelFlatMapIterable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelConcatMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelFlatMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelFromArray;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelCollect;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelDoOnNextTry;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelPeek;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import java.util.List;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelJoin;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelReduce;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelReduceFull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelRunOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelFilterTry;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelFilter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelMapTry;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel.ParallelFromPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.SchedulerSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureKind;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;

public abstract class ParallelFlowable<T>
{
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public abstract void subscribe(@NonNull final Subscriber<? super T>[] subscribers);
    
    @CheckReturnValue
    public abstract int parallelism();
    
    protected final boolean validate(@NonNull final Subscriber<?>[] subscribers) {
        Objects.requireNonNull(subscribers, "subscribers is null");
        final int p = this.parallelism();
        if (subscribers.length != p) {
            final Throwable iae = new IllegalArgumentException("parallelism = " + p + ", subscribers = " + subscribers.length);
            for (final Subscriber<?> s : subscribers) {
                EmptySubscription.error(iae, s);
            }
            return false;
        }
        return true;
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T> ParallelFlowable<T> from(@NonNull final Publisher<? extends T> source) {
        return from(source, Runtime.getRuntime().availableProcessors(), Flowable.bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T> ParallelFlowable<T> from(@NonNull final Publisher<? extends T> source, final int parallelism) {
        return from(source, parallelism, Flowable.bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T> ParallelFlowable<T> from(@NonNull final Publisher<? extends T> source, final int parallelism, final int prefetch) {
        Objects.requireNonNull(source, "source is null");
        ObjectHelper.verifyPositive(parallelism, "parallelism");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly(new ParallelFromPublisher<T>(source, parallelism, prefetch));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public final <R> ParallelFlowable<R> map(@NonNull final Function<? super T, ? extends R> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((ParallelFlowable<R>)new ParallelMap((ParallelFlowable<Object>)this, (Function<? super Object, ?>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public final <R> ParallelFlowable<R> map(@NonNull final Function<? super T, ? extends R> mapper, @NonNull final ParallelFailureHandling errorHandler) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return RxJavaPlugins.onAssembly((ParallelFlowable<R>)new ParallelMapTry((ParallelFlowable<Object>)this, (Function<? super Object, ?>)mapper, errorHandler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public final <R> ParallelFlowable<R> map(@NonNull final Function<? super T, ? extends R> mapper, @NonNull final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return RxJavaPlugins.onAssembly((ParallelFlowable<R>)new ParallelMapTry((ParallelFlowable<Object>)this, (Function<? super Object, ?>)mapper, errorHandler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public final ParallelFlowable<T> filter(@NonNull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new ParallelFilter<T>(this, predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public final ParallelFlowable<T> filter(@NonNull final Predicate<? super T> predicate, @NonNull final ParallelFailureHandling errorHandler) {
        Objects.requireNonNull(predicate, "predicate is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return RxJavaPlugins.onAssembly(new ParallelFilterTry<T>(this, predicate, errorHandler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public final ParallelFlowable<T> filter(@NonNull final Predicate<? super T> predicate, @NonNull final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler) {
        Objects.requireNonNull(predicate, "predicate is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return RxJavaPlugins.onAssembly(new ParallelFilterTry<T>(this, predicate, errorHandler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final ParallelFlowable<T> runOn(@NonNull final Scheduler scheduler) {
        return this.runOn(scheduler, Flowable.bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final ParallelFlowable<T> runOn(@NonNull final Scheduler scheduler, final int prefetch) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly(new ParallelRunOn<T>((ParallelFlowable<? extends T>)this, scheduler, prefetch));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> reduce(@NonNull final BiFunction<T, T, T> reducer) {
        Objects.requireNonNull(reducer, "reducer is null");
        return RxJavaPlugins.onAssembly(new ParallelReduceFull<T>((ParallelFlowable<? extends T>)this, reducer));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <R> ParallelFlowable<R> reduce(@NonNull final Supplier<R> initialSupplier, @NonNull final BiFunction<R, ? super T, R> reducer) {
        Objects.requireNonNull(initialSupplier, "initialSupplier is null");
        Objects.requireNonNull(reducer, "reducer is null");
        return RxJavaPlugins.onAssembly((ParallelFlowable<R>)new ParallelReduce(this, (Supplier<Object>)initialSupplier, (BiFunction<Object, ? super Object, Object>)reducer));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @CheckReturnValue
    @NonNull
    public final Flowable<T> sequential() {
        return this.sequential(Flowable.bufferSize());
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @CheckReturnValue
    @NonNull
    public final Flowable<T> sequential(final int prefetch) {
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly(new ParallelJoin<T>((ParallelFlowable<? extends T>)this, prefetch, false));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @CheckReturnValue
    @NonNull
    public final Flowable<T> sequentialDelayError() {
        return this.sequentialDelayError(Flowable.bufferSize());
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @CheckReturnValue
    @NonNull
    public final Flowable<T> sequentialDelayError(final int prefetch) {
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly(new ParallelJoin<T>((ParallelFlowable<? extends T>)this, prefetch, true));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> sorted(@NonNull final Comparator<? super T> comparator) {
        return this.sorted(comparator, 16);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> sorted(@NonNull final Comparator<? super T> comparator, final int capacityHint) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "comparator is null"
        //     3: invokestatic    java/util/Objects.requireNonNull:(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
        //     6: pop            
        //     7: iload_2         /* capacityHint */
        //     8: ldc_w           "capacityHint"
        //    11: invokestatic    ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/functions/ObjectHelper.verifyPositive:(ILjava/lang/String;)I
        //    14: pop            
        //    15: iload_2         /* capacityHint */
        //    16: aload_0         /* this */
        //    17: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/parallel/ParallelFlowable.parallelism:()I
        //    20: idiv           
        //    21: iconst_1       
        //    22: iadd           
        //    23: istore_3        /* ch */
        //    24: aload_0         /* this */
        //    25: iload_3         /* ch */
        //    26: invokestatic    ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/functions/Functions.createArrayList:(I)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/functions/Supplier;
        //    29: invokestatic    ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/util/ListAddBiConsumer.instance:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/functions/BiFunction;
        //    32: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/parallel/ParallelFlowable.reduce:(Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/functions/Supplier;Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/functions/BiFunction;)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/parallel/ParallelFlowable;
        //    35: astore          railReduced
        //    37: aload           railReduced
        //    39: new             Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/util/SorterFunction;
        //    42: dup            
        //    43: aload_1         /* comparator */
        //    44: invokespecial   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/util/SorterFunction.<init>:(Ljava/util/Comparator;)V
        //    47: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/parallel/ParallelFlowable.map:(Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/functions/Function;)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/parallel/ParallelFlowable;
        //    50: astore          railSorted
        //    52: new             Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/operators/parallel/ParallelSortedJoin;
        //    55: dup            
        //    56: aload           railSorted
        //    58: aload_1         /* comparator */
        //    59: invokespecial   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/operators/parallel/ParallelSortedJoin.<init>:(Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/parallel/ParallelFlowable;Ljava/util/Comparator;)V
        //    62: invokestatic    ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/plugins/RxJavaPlugins.onAssembly:(Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/core/Flowable;)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/core/Flowable;
        //    65: areturn        
        //    Signature:
        //  (Ljava/util/Comparator<-TT;>;I)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/core/Flowable<TT;>;
        //    RuntimeInvisibleTypeAnnotations: 00 02 14 00 00 07 00 00 16 00 00 00 07 00 00
        //    MethodParameters:
        //  Name          Flags  
        //  ------------  -----
        //  comparator    
        //  capacityHint  
        // 
        // The error that occurred was:
        // 
        // java.lang.UnsupportedOperationException: The requested operation is not supported.
        //     at com.strobel.util.ContractUtils.unsupported(ContractUtils.java:27)
        //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:284)
        //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:279)
        //     at com.strobel.assembler.metadata.TypeReference.makeGenericType(TypeReference.java:154)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:225)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
        //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitWildcard(TypeSubstitutionVisitor.java:115)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitWildcard(TypeSubstitutionVisitor.java:25)
        //     at com.strobel.assembler.metadata.WildcardType.accept(WildcardType.java:83)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:211)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
        //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameters(TypeSubstitutionVisitor.java:406)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitMethod(TypeSubstitutionVisitor.java:317)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2611)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:782)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:892)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypesForVariables(TypeAnalysis.java:593)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:405)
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
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<List<T>> toSortedList(@NonNull final Comparator<? super T> comparator) {
        return this.toSortedList(comparator, 16);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<List<T>> toSortedList(@NonNull final Comparator<? super T> comparator, final int capacityHint) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "comparator is null"
        //     3: invokestatic    java/util/Objects.requireNonNull:(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
        //     6: pop            
        //     7: iload_2         /* capacityHint */
        //     8: ldc_w           "capacityHint"
        //    11: invokestatic    ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/functions/ObjectHelper.verifyPositive:(ILjava/lang/String;)I
        //    14: pop            
        //    15: iload_2         /* capacityHint */
        //    16: aload_0         /* this */
        //    17: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/parallel/ParallelFlowable.parallelism:()I
        //    20: idiv           
        //    21: iconst_1       
        //    22: iadd           
        //    23: istore_3        /* ch */
        //    24: aload_0         /* this */
        //    25: iload_3         /* ch */
        //    26: invokestatic    ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/functions/Functions.createArrayList:(I)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/functions/Supplier;
        //    29: invokestatic    ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/util/ListAddBiConsumer.instance:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/functions/BiFunction;
        //    32: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/parallel/ParallelFlowable.reduce:(Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/functions/Supplier;Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/functions/BiFunction;)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/parallel/ParallelFlowable;
        //    35: astore          railReduced
        //    37: aload           railReduced
        //    39: new             Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/util/SorterFunction;
        //    42: dup            
        //    43: aload_1         /* comparator */
        //    44: invokespecial   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/util/SorterFunction.<init>:(Ljava/util/Comparator;)V
        //    47: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/parallel/ParallelFlowable.map:(Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/functions/Function;)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/parallel/ParallelFlowable;
        //    50: astore          railSorted
        //    52: aload           railSorted
        //    54: new             Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/util/MergerBiFunction;
        //    57: dup            
        //    58: aload_1         /* comparator */
        //    59: invokespecial   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/internal/util/MergerBiFunction.<init>:(Ljava/util/Comparator;)V
        //    62: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/parallel/ParallelFlowable.reduce:(Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/functions/BiFunction;)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/core/Flowable;
        //    65: astore          merged
        //    67: aload           merged
        //    69: invokestatic    ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/plugins/RxJavaPlugins.onAssembly:(Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/core/Flowable;)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/core/Flowable;
        //    72: areturn        
        //    Signature:
        //  (Ljava/util/Comparator<-TT;>;I)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/core/Flowable<Ljava/util/List<TT;>;>;
        //    RuntimeInvisibleTypeAnnotations: 00 03 14 01 03 00 00 07 00 00 14 00 00 07 00 00 16 00 00 00 07 00 00
        //    MethodParameters:
        //  Name          Flags  
        //  ------------  -----
        //  comparator    
        //  capacityHint  
        // 
        // The error that occurred was:
        // 
        // java.lang.UnsupportedOperationException: The requested operation is not supported.
        //     at com.strobel.util.ContractUtils.unsupported(ContractUtils.java:27)
        //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:284)
        //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:279)
        //     at com.strobel.assembler.metadata.TypeReference.makeGenericType(TypeReference.java:154)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:225)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
        //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitWildcard(TypeSubstitutionVisitor.java:115)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitWildcard(TypeSubstitutionVisitor.java:25)
        //     at com.strobel.assembler.metadata.WildcardType.accept(WildcardType.java:83)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:211)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
        //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameters(TypeSubstitutionVisitor.java:406)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitMethod(TypeSubstitutionVisitor.java:317)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2611)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:782)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:892)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypesForVariables(TypeAnalysis.java:593)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:405)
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
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final ParallelFlowable<T> doOnNext(@NonNull final Consumer<? super T> onNext) {
        Objects.requireNonNull(onNext, "onNext is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek<T>(this, onNext, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, Functions.EMPTY_ACTION));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final ParallelFlowable<T> doOnNext(@NonNull final Consumer<? super T> onNext, @NonNull final ParallelFailureHandling errorHandler) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return RxJavaPlugins.onAssembly(new ParallelDoOnNextTry<T>(this, onNext, errorHandler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final ParallelFlowable<T> doOnNext(@NonNull final Consumer<? super T> onNext, @NonNull final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return RxJavaPlugins.onAssembly(new ParallelDoOnNextTry<T>(this, onNext, errorHandler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final ParallelFlowable<T> doAfterNext(@NonNull final Consumer<? super T> onAfterNext) {
        Objects.requireNonNull(onAfterNext, "onAfterNext is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek<T>(this, Functions.emptyConsumer(), onAfterNext, Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, Functions.EMPTY_ACTION));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final ParallelFlowable<T> doOnError(@NonNull final Consumer<? super Throwable> onError) {
        Objects.requireNonNull(onError, "onError is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek<T>(this, Functions.emptyConsumer(), Functions.emptyConsumer(), onError, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, Functions.EMPTY_ACTION));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final ParallelFlowable<T> doOnComplete(@NonNull final Action onComplete) {
        Objects.requireNonNull(onComplete, "onComplete is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek<T>(this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), onComplete, Functions.EMPTY_ACTION, Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, Functions.EMPTY_ACTION));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final ParallelFlowable<T> doAfterTerminated(@NonNull final Action onAfterTerminate) {
        Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek<T>(this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, onAfterTerminate, Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, Functions.EMPTY_ACTION));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final ParallelFlowable<T> doOnSubscribe(@NonNull final Consumer<? super Subscription> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek<T>(this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, onSubscribe, Functions.EMPTY_LONG_CONSUMER, Functions.EMPTY_ACTION));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final ParallelFlowable<T> doOnRequest(@NonNull final LongConsumer onRequest) {
        Objects.requireNonNull(onRequest, "onRequest is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek<T>(this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.emptyConsumer(), onRequest, Functions.EMPTY_ACTION));
    }
    
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @CheckReturnValue
    @NonNull
    public final ParallelFlowable<T> doOnCancel(@NonNull final Action onCancel) {
        Objects.requireNonNull(onCancel, "onCancel is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek<T>(this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, onCancel));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <C> ParallelFlowable<C> collect(@NonNull final Supplier<? extends C> collectionSupplier, @NonNull final BiConsumer<? super C, ? super T> collector) {
        Objects.requireNonNull(collectionSupplier, "collectionSupplier is null");
        Objects.requireNonNull(collector, "collector is null");
        return RxJavaPlugins.onAssembly((ParallelFlowable<C>)new ParallelCollect(this, collectionSupplier, (BiConsumer<? super Object, ? super Object>)collector));
    }
    
    @CheckReturnValue
    @SafeVarargs
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public static <T> ParallelFlowable<T> fromArray(@NonNull final Publisher<T>... publishers) {
        Objects.requireNonNull(publishers, "publishers is null");
        if (publishers.length == 0) {
            throw new IllegalArgumentException("Zero publishers not supported");
        }
        return RxJavaPlugins.onAssembly(new ParallelFromArray<T>(publishers));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <R> R to(@NonNull final ParallelFlowableConverter<T, R> converter) {
        return Objects.requireNonNull(converter, "converter is null").apply(this);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <U> ParallelFlowable<U> compose(@NonNull final ParallelTransformer<T, U> composer) {
        return RxJavaPlugins.onAssembly(Objects.requireNonNull(composer, "composer is null").apply(this));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> ParallelFlowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return this.flatMap(mapper, false, Flowable.bufferSize(), Flowable.bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> ParallelFlowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean delayError) {
        return this.flatMap(mapper, delayError, Flowable.bufferSize(), Flowable.bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> ParallelFlowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean delayError, final int maxConcurrency) {
        return this.flatMap(mapper, delayError, maxConcurrency, Flowable.bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> ParallelFlowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean delayError, final int maxConcurrency, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((ParallelFlowable<R>)new ParallelFlatMap((ParallelFlowable<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper, delayError, maxConcurrency, prefetch));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> ParallelFlowable<R> concatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return this.concatMap(mapper, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> ParallelFlowable<R> concatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((ParallelFlowable<R>)new ParallelConcatMap((ParallelFlowable<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper, prefetch, ErrorMode.IMMEDIATE));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> ParallelFlowable<R> concatMapDelayError(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean tillTheEnd) {
        return this.concatMapDelayError(mapper, 2, tillTheEnd);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> ParallelFlowable<R> concatMapDelayError(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final int prefetch, final boolean tillTheEnd) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((ParallelFlowable<R>)new ParallelConcatMap((ParallelFlowable<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper, prefetch, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U> ParallelFlowable<U> flatMapIterable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper) {
        return this.flatMapIterable(mapper, Flowable.bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U> ParallelFlowable<U> flatMapIterable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((ParallelFlowable<U>)new ParallelFlatMapIterable((ParallelFlowable<Object>)this, (Function<? super Object, ? extends Iterable<?>>)mapper, bufferSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public final <R> ParallelFlowable<R> mapOptional(@NonNull final Function<? super T, Optional<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((ParallelFlowable<R>)new ParallelMapOptional((ParallelFlowable<Object>)this, (Function<? super Object, Optional<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public final <R> ParallelFlowable<R> mapOptional(@NonNull final Function<? super T, Optional<? extends R>> mapper, @NonNull final ParallelFailureHandling errorHandler) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return RxJavaPlugins.onAssembly((ParallelFlowable<R>)new ParallelMapTryOptional((ParallelFlowable<Object>)this, (Function<? super Object, Optional<?>>)mapper, errorHandler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public final <R> ParallelFlowable<R> mapOptional(@NonNull final Function<? super T, Optional<? extends R>> mapper, @NonNull final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return RxJavaPlugins.onAssembly((ParallelFlowable<R>)new ParallelMapTryOptional((ParallelFlowable<Object>)this, (Function<? super Object, Optional<?>>)mapper, errorHandler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> ParallelFlowable<R> flatMapStream(@NonNull final Function<? super T, ? extends Stream<? extends R>> mapper) {
        return this.flatMapStream(mapper, Flowable.bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> ParallelFlowable<R> flatMapStream(@NonNull final Function<? super T, ? extends Stream<? extends R>> mapper, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((ParallelFlowable<R>)new ParallelFlatMapStream((ParallelFlowable<Object>)this, (Function<? super Object, ? extends Stream<?>>)mapper, prefetch));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <A, R> Flowable<R> collect(@NonNull final Collector<T, A, R> collector) {
        Objects.requireNonNull(collector, "collector is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new ParallelCollector(this, (Collector<Object, Object, Object>)collector));
    }
}
