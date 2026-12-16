// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.stream.Stream;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.Iterator;
import java.util.Arrays;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.Queue;
import java.util.function.Supplier;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxZip<T, R> extends Flux<R> implements SourceProducer<R>
{
    final Publisher<? extends T>[] sources;
    final Iterable<? extends Publisher<? extends T>> sourcesIterable;
    final Function<? super Object[], ? extends R> zipper;
    final Supplier<? extends Queue<T>> queueSupplier;
    final int prefetch;
    
     <U> FluxZip(final Publisher<? extends T> p1, final Publisher<? extends U> p2, final BiFunction<? super T, ? super U, ? extends R> zipper2, final Supplier<? extends Queue<T>> queueSupplier, final int prefetch) {
        this(new Publisher[] { Objects.requireNonNull(p1, "p1"), Objects.requireNonNull(p2, "p2") }, (Function)new PairwiseZipper(new BiFunction[] { Objects.requireNonNull(zipper2, "zipper2") }), queueSupplier, prefetch);
    }
    
    FluxZip(final Publisher<? extends T>[] sources, final Function<? super Object[], ? extends R> zipper, final Supplier<? extends Queue<T>> queueSupplier, final int prefetch) {
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.sources = Objects.requireNonNull(sources, "sources");
        if (sources.length == 0) {
            throw new IllegalArgumentException("at least one source is required");
        }
        this.sourcesIterable = null;
        this.zipper = Objects.requireNonNull(zipper, "zipper");
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
        this.prefetch = prefetch;
    }
    
    FluxZip(final Iterable<? extends Publisher<? extends T>> sourcesIterable, final Function<? super Object[], ? extends R> zipper, final Supplier<? extends Queue<T>> queueSupplier, final int prefetch) {
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.sources = null;
        this.sourcesIterable = Objects.requireNonNull(sourcesIterable, "sourcesIterable");
        this.zipper = Objects.requireNonNull(zipper, "zipper");
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
        this.prefetch = prefetch;
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Nullable
    FluxZip<T, R> zipAdditionalSource(final Publisher source, final BiFunction zipper) {
        final Publisher[] oldSources = this.sources;
        if (oldSources != null && this.zipper instanceof PairwiseZipper) {
            final int oldLen = oldSources.length;
            final Publisher<? extends T>[] newSources = new Publisher[oldLen + 1];
            System.arraycopy(oldSources, 0, newSources, 0, oldLen);
            newSources[oldLen] = source;
            final Function<Object[], R> z = ((PairwiseZipper)this.zipper).then(zipper);
            return new FluxZip<T, R>(newSources, (Function<? super Object[], ? extends R>)z, this.queueSupplier, this.prefetch);
        }
        return null;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super R> actual) {
        final Publisher<? extends T>[] srcs = this.sources;
        try {
            if (srcs != null) {
                this.handleArrayMode(actual, srcs);
            }
            else {
                this.handleIterableMode(actual, this.sourcesIterable);
            }
        }
        catch (final Throwable e) {
            Operators.reportThrowInSubscribe(actual, e);
        }
    }
    
    void handleIterableMode(final CoreSubscriber<? super R> s, final Iterable<? extends Publisher<? extends T>> sourcesIterable) {
        Object[] scalars = new Object[8];
        Publisher<? extends T>[] srcs = new Publisher[8];
        int n = 0;
        int sc = 0;
        for (final Publisher<? extends T> p : sourcesIterable) {
            if (p == null) {
                Operators.error(s, Operators.onOperatorError(new NullPointerException("The sourcesIterable returned a null Publisher"), s.currentContext()));
                return;
            }
            if (p instanceof Callable) {
                final Callable<T> callable = (Callable)p;
                T v;
                try {
                    v = callable.call();
                }
                catch (final Throwable e) {
                    Operators.error(s, Operators.onOperatorError(e, s.currentContext()));
                    return;
                }
                if (v == null) {
                    Operators.complete(s);
                    return;
                }
                if (n == scalars.length) {
                    final Object[] b = new Object[n + (n >> 1)];
                    System.arraycopy(scalars, 0, b, 0, n);
                    final Publisher<T>[] c = new Publisher[b.length];
                    System.arraycopy(srcs, 0, c, 0, n);
                    scalars = b;
                    srcs = (Publisher<? extends T>[])c;
                }
                scalars[n] = v;
                ++sc;
            }
            else {
                if (n == srcs.length) {
                    final Object[] b2 = new Object[n + (n >> 1)];
                    System.arraycopy(scalars, 0, b2, 0, n);
                    final Publisher<T>[] c2 = new Publisher[b2.length];
                    System.arraycopy(srcs, 0, c2, 0, n);
                    scalars = b2;
                    srcs = (Publisher<? extends T>[])c2;
                }
                srcs[n] = p;
            }
            ++n;
        }
        if (n == 0) {
            Operators.complete(s);
            return;
        }
        if (n < scalars.length) {
            scalars = Arrays.copyOfRange(scalars, 0, n, scalars.getClass());
        }
        this.handleBoth(s, srcs, scalars, n, sc);
    }
    
    void handleArrayMode(final CoreSubscriber<? super R> s, final Publisher<? extends T>[] srcs) {
        Object[] scalars = null;
        final int n = srcs.length;
        int sc = 0;
        for (int j = 0; j < n; ++j) {
            final Publisher<? extends T> p = srcs[j];
            if (p == null) {
                Operators.error(s, new NullPointerException("The sources contained a null Publisher"));
                return;
            }
            if (p instanceof Callable) {
                Object v;
                try {
                    v = ((Callable)p).call();
                }
                catch (final Throwable e) {
                    Operators.error(s, Operators.onOperatorError(e, s.currentContext()));
                    return;
                }
                if (v == null) {
                    Operators.complete(s);
                    return;
                }
                if (scalars == null) {
                    scalars = new Object[n];
                }
                scalars[j] = v;
                ++sc;
            }
        }
        this.handleBoth(s, srcs, scalars, n, sc);
    }
    
    void handleBoth(final CoreSubscriber<? super R> s, final Publisher<? extends T>[] srcs, @Nullable final Object[] scalars, final int n, final int sc) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     4: iload           sc
        //     6: ifeq            80
        //     9: aload_3         /* scalars */
        //    10: ifnull          80
        //    13: iload           n
        //    15: iload           sc
        //    17: if_icmpeq       58
        //    20: new             Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator;
        //    23: dup            
        //    24: aload_1         /* s */
        //    25: aload_3         /* scalars */
        //    26: iload           n
        //    28: iload           sc
        //    30: aload_0         /* this */
        //    31: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip.zipper:Ljava/util/function/Function;
        //    34: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.<init>:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;[Ljava/lang/Object;IILjava/util/function/Function;)V
        //    37: astore          coordinator
        //    39: aload_1         /* s */
        //    40: aload           coordinator
        //    42: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onSubscribe:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;)V
        //    47: aload           coordinator
        //    49: iload           n
        //    51: aload_2         /* srcs */
        //    52: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.subscribe:(I[Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher;)V
        //    55: goto            120
        //    58: aload_1         /* s */
        //    59: new             Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipScalarCoordinator;
        //    62: dup            
        //    63: aload_1         /* s */
        //    64: aload_0         /* this */
        //    65: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip.zipper:Ljava/util/function/Function;
        //    68: aload_3         /* scalars */
        //    69: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipScalarCoordinator.<init>:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;Ljava/util/function/Function;[Ljava/lang/Object;)V
        //    72: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onSubscribe:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;)V
        //    77: goto            120
        //    80: new             Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipCoordinator;
        //    83: dup            
        //    84: aload_1         /* s */
        //    85: aload_0         /* this */
        //    86: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip.zipper:Ljava/util/function/Function;
        //    89: iload           n
        //    91: aload_0         /* this */
        //    92: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip.queueSupplier:Ljava/util/function/Supplier;
        //    95: aload_0         /* this */
        //    96: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip.prefetch:I
        //    99: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipCoordinator.<init>:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;Ljava/util/function/Function;ILjava/util/function/Supplier;I)V
        //   102: astore          coordinator
        //   104: aload_1         /* s */
        //   105: aload           coordinator
        //   107: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onSubscribe:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;)V
        //   112: aload           coordinator
        //   114: aload_2         /* srcs */
        //   115: iload           n
        //   117: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipCoordinator.subscribe:([Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher;I)V
        //   120: return         
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber<-TR;>;[Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher<+TT;>;[Ljava/lang/Object;II)V
        //    StackMapTable: 00 03 3A 15 27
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
        //     at com.strobel.assembler.ir.Frame.merge(Frame.java:254)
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
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.PREFETCH) {
            return this.prefetch;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ZipScalarCoordinator<R> implements InnerProducer<R>, Fuseable, QueueSubscription<R>
    {
        final CoreSubscriber<? super R> actual;
        final Function<? super Object[], ? extends R> zipper;
        final Object[] scalars;
        volatile int state;
        static final AtomicIntegerFieldUpdater<ZipScalarCoordinator> STATE;
        boolean done;
        boolean cancelled;
        
        ZipScalarCoordinator(final CoreSubscriber<? super R> actual, final Function<? super Object[], ? extends R> zipper, final Object[] scalars) {
            this.actual = actual;
            this.zipper = zipper;
            this.scalars = scalars;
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
            if (key == Scannable.Attr.BUFFERED) {
                return this.scalars.length;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            if (this.done) {
                return;
            }
            this.done = true;
            final int state = this.state;
            if (state == 0 && ZipScalarCoordinator.STATE.compareAndSet(this, 0, 1)) {
                R r;
                try {
                    r = Objects.requireNonNull((R)this.zipper.apply(this.scalars), "The zipper returned a null value");
                }
                catch (final Throwable e) {
                    this.actual.onError(Operators.onOperatorError(e, this.actual.currentContext()));
                    return;
                }
                this.actual.onNext(r);
                this.actual.onComplete();
            }
        }
        
        @Override
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            final int state = this.state;
            if (state == 0 && ZipScalarCoordinator.STATE.compareAndSet(this, 0, 2)) {
                final Context context = this.actual.currentContext();
                for (final Object scalar : this.scalars) {
                    Operators.onDiscard(scalar, context);
                }
            }
        }
        
        @Override
        public R poll() {
            if (this.done) {
                return null;
            }
            this.done = true;
            return Objects.requireNonNull((R)this.zipper.apply(this.scalars), "The zipper returned a null value");
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return requestedMode & 0x1;
        }
        
        @Override
        public int size() {
            return this.done ? 0 : 1;
        }
        
        @Override
        public boolean isEmpty() {
            return this.done;
        }
        
        @Override
        public void clear() {
            if (this.done || this.cancelled) {
                return;
            }
            this.cancelled = true;
            final Context context = this.actual.currentContext();
            for (final Object scalar : this.scalars) {
                Operators.onDiscard(scalar, context);
            }
        }
        
        static {
            STATE = AtomicIntegerFieldUpdater.newUpdater(ZipScalarCoordinator.class, "state");
        }
    }
    
    static final class ZipSingleCoordinator<T, R> extends Operators.MonoSubscriber<R, R>
    {
        final Function<? super Object[], ? extends R> zipper;
        final Object[] scalars;
        final ZipSingleSubscriber<T>[] subscribers;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<ZipSingleCoordinator> WIP;
        
        ZipSingleCoordinator(final CoreSubscriber<? super R> subscriber, final Object[] scalars, final int n, final int sc, final Function<? super Object[], ? extends R> zipper) {
            super(subscriber);
            this.zipper = zipper;
            this.scalars = scalars;
            final ZipSingleSubscriber<T>[] a = new ZipSingleSubscriber[n];
            for (int i = 0; i < n; ++i) {
                if (scalars[i] == null) {
                    a[i] = new ZipSingleSubscriber<T>(this, i);
                }
            }
            this.subscribers = a;
            ZipSingleCoordinator.WIP.lazySet(this, n - sc);
        }
        
        void subscribe(final int n, final Publisher<? extends T>[] sources) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     4: astore_3        /* a */
            //     5: iconst_0       
            //     6: istore          i
            //     8: iload           i
            //    10: iload_1         /* n */
            //    11: if_icmpge       71
            //    14: aload_0         /* this */
            //    15: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.wip:I
            //    18: ifle            71
            //    21: aload_0         /* this */
            //    22: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.isCancelled:()Z
            //    25: ifeq            31
            //    28: goto            71
            //    31: aload_3         /* a */
            //    32: iload           i
            //    34: aaload         
            //    35: astore          s
            //    37: aload           s
            //    39: ifnull          65
            //    42: aload_2         /* sources */
            //    43: iload           i
            //    45: aaload         
            //    46: aload           s
            //    48: invokeinterface ru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher.subscribe:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscriber;)V
            //    53: goto            65
            //    56: astore          e
            //    58: aload           s
            //    60: aload           e
            //    62: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.reportThrowInSubscribe:(Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;Ljava/lang/Throwable;)V
            //    65: iinc            i, 1
            //    68: goto            8
            //    71: return         
            //    Signature:
            //  (I[Lru/elementcraft/commons/__libraries__/org/reactivestreams/Publisher<+TT;>;)V
            //    StackMapTable: 00 05 FD 00 08 07 00 34 01 16 FF 00 18 00 06 07 00 02 01 07 00 5D 07 00 34 01 07 00 08 00 01 07 00 50 FA 00 08 FA 00 05
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type                 
            //  -----  -----  -----  -----  ---------------------
            //  42     53     56     65     Ljava/lang/Throwable;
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
        
        void next(final T value, final int index) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     4: astore_3        /* a */
            //     5: aload_3         /* a */
            //     6: iload_2         /* index */
            //     7: aload_1         /* value */
            //     8: aastore        
            //     9: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.WIP:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
            //    12: aload_0         /* this */
            //    13: invokevirtual   java/util/concurrent/atomic/AtomicIntegerFieldUpdater.decrementAndGet:(Ljava/lang/Object;)I
            //    16: istore          wip
            //    18: iload           wip
            //    20: ifne            80
            //    23: aload_0         /* this */
            //    24: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.zipper:Ljava/util/function/Function;
            //    27: aload_3         /* a */
            //    28: invokeinterface java/util/function/Function.apply:(Ljava/lang/Object;)Ljava/lang/Object;
            //    33: ldc             "The zipper returned a null value"
            //    35: invokestatic    java/util/Objects.requireNonNull:(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
            //    38: astore          r
            //    40: goto            71
            //    43: astore          e
            //    45: aload_0         /* this */
            //    46: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    49: aload_0         /* this */
            //    50: aload           e
            //    52: aload_1         /* value */
            //    53: aload_0         /* this */
            //    54: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    57: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
            //    62: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.onOperatorError:(Lru/elementcraft/commons/__libraries__/org/reactivestreams/Subscription;Ljava/lang/Throwable;Ljava/lang/Object;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)Ljava/lang/Throwable;
            //    65: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onError:(Ljava/lang/Throwable;)V
            //    70: return         
            //    71: aload_0         /* this */
            //    72: aload           r
            //    74: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.complete:(Ljava/lang/Object;)V
            //    77: goto            98
            //    80: iload           wip
            //    82: ifge            98
            //    85: aload_1         /* value */
            //    86: aload_0         /* this */
            //    87: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    90: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
            //    95: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.onDiscard:(Ljava/lang/Object;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)V
            //    98: return         
            //    Signature:
            //  (TT;I)V
            //    StackMapTable: 00 04 FF 00 2B 00 05 07 00 02 07 00 7C 01 07 00 31 01 00 01 07 00 50 FC 00 1B 07 00 7C FA 00 08 11
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type                 
            //  -----  -----  -----  -----  ---------------------
            //  23     40     43     71     Ljava/lang/Throwable;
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
        
        void error(final Throwable e, final int index) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     4: iconst_0       
            //     5: invokevirtual   java/util/concurrent/atomic/AtomicIntegerFieldUpdater.getAndSet:(Ljava/lang/Object;I)I
            //     8: ifle            28
            //    11: aload_0         /* this */
            //    12: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.cancelAll:()V
            //    15: aload_0         /* this */
            //    16: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    19: aload_1         /* e */
            //    20: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onError:(Ljava/lang/Throwable;)V
            //    25: goto            41
            //    28: aload_1         /* e */
            //    29: aload_0         /* this */
            //    30: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    33: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
            //    38: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.onErrorDropped:(Ljava/lang/Throwable;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)V
            //    41: return         
            //    StackMapTable: 00 02 1C 0C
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
        
        void complete(final int index) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     4: iconst_0       
            //     5: invokevirtual   java/util/concurrent/atomic/AtomicIntegerFieldUpdater.getAndSet:(Ljava/lang/Object;I)I
            //     8: ifle            24
            //    11: aload_0         /* this */
            //    12: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.cancelAll:()V
            //    15: aload_0         /* this */
            //    16: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.actual:Lru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber;
            //    19: invokeinterface ru/elementcraft/commons/__libraries__/reactor/core/CoreSubscriber.onComplete:()V
            //    24: return         
            //    StackMapTable: 00 01 18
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
        public void cancel() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators$MonoSubscriber.cancel:()V
            //     4: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.WIP:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
            //     7: aload_0         /* this */
            //     8: iconst_0       
            //     9: invokevirtual   java/util/concurrent/atomic/AtomicIntegerFieldUpdater.getAndSet:(Ljava/lang/Object;I)I
            //    12: ifle            19
            //    15: aload_0         /* this */
            //    16: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.cancelAll:()V
            //    19: return         
            //    StackMapTable: 00 01 13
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
        protected void discard(final R v) {
            if (v != null) {
                if (v instanceof Iterable) {
                    Operators.onDiscardMultiple(((Iterable)v).iterator(), true, this.actual.currentContext());
                }
                else if (v.getClass().isArray()) {
                    Operators.onDiscardMultiple(Arrays.asList((Object[])(Object[])(Object)v), this.actual.currentContext());
                }
                else {
                    Operators.onDiscard(v, this.actual.currentContext());
                }
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr.TERMINATED:Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr;
            //     4: if_acmpne       30
            //     7: aload_0         /* this */
            //     8: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.wip:I
            //    11: ifne            25
            //    14: aload_0         /* this */
            //    15: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.isCancelled:()Z
            //    18: ifne            25
            //    21: iconst_1       
            //    22: goto            26
            //    25: iconst_0       
            //    26: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
            //    29: areturn        
            //    30: aload_1         /* key */
            //    31: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr.BUFFERED:Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr;
            //    34: if_acmpne       57
            //    37: aload_0         /* this */
            //    38: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.wip:I
            //    41: ifle            52
            //    44: aload_0         /* this */
            //    45: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.scalars:[Ljava/lang/Object;
            //    48: arraylength    
            //    49: goto            53
            //    52: iconst_0       
            //    53: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
            //    56: areturn        
            //    57: aload_1         /* key */
            //    58: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr.RUN_STYLE:Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr;
            //    61: if_acmpne       68
            //    64: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr$RunStyle.SYNC:Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr$RunStyle;
            //    67: areturn        
            //    68: aload_0         /* this */
            //    69: aload_1         /* key */
            //    70: invokespecial   ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators$MonoSubscriber.scanUnsafe:(Lru/elementcraft/commons/__libraries__/reactor/core/Scannable$Attr;)Ljava/lang/Object;
            //    73: areturn        
            //    StackMapTable: 00 07 19 40 01 03 15 40 01 03 0A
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
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])this.subscribers);
        }
        
        void cancelAll() {
            for (final ZipSingleSubscriber<T> s : this.subscribers) {
                if (s != null) {
                    s.dispose();
                }
            }
            final Object[] scalars = this.scalars;
            Operators.onDiscardMultiple(Arrays.asList(scalars), this.actual.currentContext());
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(ZipSingleCoordinator.class, "wip");
        }
    }
    
    static final class ZipSingleSubscriber<T> implements InnerConsumer<T>, Disposable
    {
        final ZipSingleCoordinator<T, ?> parent;
        final int index;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<ZipSingleSubscriber, Subscription> S;
        boolean done;
        boolean hasFirstValue;
        
        ZipSingleSubscriber(final ZipSingleCoordinator<T, ?> parent, final int index) {
            this.parent = parent;
            this.index = index;
        }
        
        @Override
        public Context currentContext() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.parent:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator;
            //     4: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
            //     7: areturn        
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
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done || this.hasFirstValue;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (this.parent.scalars[this.index] != null) ? 1 : 0;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(ZipSingleSubscriber.S, this, s)) {
                (this.s = s).request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.done:Z
            //     4: ifeq            18
            //     7: aload_1         /* t */
            //     8: aload_0         /* this */
            //     9: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.parent:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator;
            //    12: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
            //    15: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.onNextDropped:(Ljava/lang/Object;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)V
            //    18: aload_0         /* this */
            //    19: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.hasFirstValue:Z
            //    22: ifeq            37
            //    25: aload_1         /* t */
            //    26: aload_0         /* this */
            //    27: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.parent:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator;
            //    30: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
            //    33: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.onDiscard:(Ljava/lang/Object;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)V
            //    36: return         
            //    37: aload_0         /* this */
            //    38: iconst_1       
            //    39: putfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.hasFirstValue:Z
            //    42: getstatic       ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.S:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
            //    45: aload_0         /* this */
            //    46: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.terminate:(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;)Z
            //    49: pop            
            //    50: aload_0         /* this */
            //    51: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.parent:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator;
            //    54: aload_1         /* t */
            //    55: aload_0         /* this */
            //    56: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.index:I
            //    59: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.next:(Ljava/lang/Object;I)V
            //    62: return         
            //    Signature:
            //  (TT;)V
            //    StackMapTable: 00 02 12 12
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
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:782)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:778)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2535)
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
        public void onError(final Throwable t) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.hasFirstValue:Z
            //     4: ifne            14
            //     7: aload_0         /* this */
            //     8: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.done:Z
            //    11: ifeq            26
            //    14: aload_1         /* t */
            //    15: aload_0         /* this */
            //    16: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.parent:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator;
            //    19: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.currentContext:()Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;
            //    22: invokestatic    ru/elementcraft/commons/__libraries__/reactor/core/publisher/Operators.onErrorDropped:(Ljava/lang/Throwable;Lru/elementcraft/commons/__libraries__/reactor/util/context/Context;)V
            //    25: return         
            //    26: aload_0         /* this */
            //    27: iconst_1       
            //    28: putfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.done:Z
            //    31: aload_0         /* this */
            //    32: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.parent:Lru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator;
            //    35: aload_1         /* t */
            //    36: aload_0         /* this */
            //    37: getfield        ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleSubscriber.index:I
            //    40: invokevirtual   ru/elementcraft/commons/__libraries__/reactor/core/publisher/FluxZip$ZipSingleCoordinator.error:(Ljava/lang/Throwable;I)V
            //    43: return         
            //    StackMapTable: 00 02 0E 0B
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
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2715)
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
            if (this.hasFirstValue || this.done) {
                return;
            }
            this.done = true;
            this.parent.complete(this.index);
        }
        
        @Override
        public void dispose() {
            Operators.terminate(ZipSingleSubscriber.S, this);
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(ZipSingleSubscriber.class, Subscription.class, "s");
        }
    }
    
    static final class ZipCoordinator<T, R> implements InnerProducer<R>
    {
        final CoreSubscriber<? super R> actual;
        final ZipInner<T>[] subscribers;
        final Function<? super Object[], ? extends R> zipper;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<ZipCoordinator> WIP;
        volatile long requested;
        static final AtomicLongFieldUpdater<ZipCoordinator> REQUESTED;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<ZipCoordinator, Throwable> ERROR;
        volatile boolean cancelled;
        final Object[] current;
        
        ZipCoordinator(final CoreSubscriber<? super R> actual, final Function<? super Object[], ? extends R> zipper, final int n, final Supplier<? extends Queue<T>> queueSupplier, final int prefetch) {
            this.actual = actual;
            this.zipper = zipper;
            final ZipInner<T>[] a = new ZipInner[n];
            for (int i = 0; i < n; ++i) {
                a[i] = new ZipInner<T>(this, prefetch, i, queueSupplier);
            }
            this.current = new Object[n];
            this.subscribers = a;
        }
        
        void subscribe(final Publisher<? extends T>[] sources, final int n) {
            final ZipInner<T>[] a = this.subscribers;
            for (int i = 0; i < n; ++i) {
                if (this.cancelled || this.error != null) {
                    return;
                }
                final ZipInner<T> s = a[i];
                try {
                    sources[i].subscribe(s);
                }
                catch (final Throwable e) {
                    Operators.reportThrowInSubscribe(s, e);
                }
            }
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(ZipCoordinator.REQUESTED, this, n);
                this.drain(null, null);
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.cancelAll();
                if (ZipCoordinator.WIP.getAndIncrement(this) == 0) {
                    this.discardAll(1);
                }
            }
        }
        
        @Override
        public CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])this.subscribers);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        void error(final Throwable e, final int index) {
            if (Exceptions.addThrowable(ZipCoordinator.ERROR, this, e)) {
                this.drain(null, null);
            }
            else {
                Operators.onErrorDropped(e, this.actual.currentContext());
            }
        }
        
        void cancelAll() {
            for (final ZipInner<T> s : this.subscribers) {
                s.cancel();
            }
        }
        
        void discardAll(int m) {
            final Context context = this.actual.currentContext();
            final Object[] values = this.current;
            Operators.onDiscardMultiple(Arrays.asList(values), context);
            Arrays.fill(values, null);
            while (true) {
                for (final ZipInner<T> s : this.subscribers) {
                    final Queue<T> queue = s.queue;
                    final int sourceMode = s.sourceMode;
                    if (queue != null) {
                        if (sourceMode == 2) {
                            queue.clear();
                        }
                        else {
                            Operators.onDiscardQueueWithClear(queue, context, null);
                        }
                    }
                }
                final int missed = this.wip;
                if (m == missed) {
                    if (ZipCoordinator.WIP.compareAndSet(this, m, Integer.MIN_VALUE)) {
                        break;
                    }
                    m = this.wip;
                }
                else {
                    m = missed;
                }
            }
        }
        
        void drain(@Nullable final ZipInner<T> callerInner, @Nullable final Object dataSignal) {
            final int previousWork = addWork(this);
            if (previousWork != 0) {
                if (callerInner != null) {
                    if (callerInner.sourceMode == 2 && previousWork == Integer.MIN_VALUE) {
                        callerInner.queue.clear();
                    }
                    else if (dataSignal != null && this.cancelled) {
                        Operators.onDiscard(dataSignal, this.actual.currentContext());
                    }
                }
                return;
            }
            final CoreSubscriber<? super R> a = this.actual;
            final ZipInner<T>[] qs = this.subscribers;
            final int n = qs.length;
            final Object[] values = this.current;
            int missed = 1;
            while (true) {
                final long r = this.requested;
                long e = 0L;
                while (r != e) {
                    if (this.cancelled) {
                        this.discardAll(missed);
                        return;
                    }
                    if (this.error != null) {
                        this.cancelAll();
                        this.discardAll(missed);
                        final Throwable ex = Exceptions.terminate(ZipCoordinator.ERROR, this);
                        a.onError(ex);
                        return;
                    }
                    boolean empty = false;
                    for (int j = 0; j < n; ++j) {
                        final ZipInner<T> inner = qs[j];
                        if (values[j] == null) {
                            try {
                                final boolean d = inner.done;
                                final Queue<T> q = inner.queue;
                                final T v = (q != null) ? q.poll() : null;
                                final boolean sourceEmpty = v == null;
                                if (d && sourceEmpty) {
                                    this.cancelAll();
                                    this.discardAll(missed);
                                    a.onComplete();
                                    return;
                                }
                                if (!sourceEmpty) {
                                    values[j] = v;
                                }
                                else {
                                    empty = true;
                                }
                            }
                            catch (Throwable ex2) {
                                ex2 = Operators.onOperatorError(ex2, this.actual.currentContext());
                                this.cancelAll();
                                this.discardAll(missed);
                                Exceptions.addThrowable(ZipCoordinator.ERROR, this, ex2);
                                ex2 = Exceptions.terminate(ZipCoordinator.ERROR, this);
                                a.onError(ex2);
                                return;
                            }
                        }
                    }
                    if (empty) {
                        break;
                    }
                    R v2;
                    try {
                        v2 = Objects.requireNonNull((R)this.zipper.apply(values.clone()), "The zipper returned a null value");
                    }
                    catch (Throwable ex3) {
                        ex3 = Operators.onOperatorError(null, ex3, values.clone(), this.actual.currentContext());
                        this.cancelAll();
                        this.discardAll(missed);
                        Exceptions.addThrowable(ZipCoordinator.ERROR, this, ex3);
                        ex3 = Exceptions.terminate(ZipCoordinator.ERROR, this);
                        a.onError(ex3);
                        return;
                    }
                    a.onNext(v2);
                    ++e;
                    Arrays.fill(values, null);
                }
                if (r == e) {
                    if (this.cancelled) {
                        return;
                    }
                    if (this.error != null) {
                        this.cancelAll();
                        this.discardAll(missed);
                        final Throwable ex = Exceptions.terminate(ZipCoordinator.ERROR, this);
                        a.onError(ex);
                        return;
                    }
                    for (int i = 0; i < n; ++i) {
                        final ZipInner<T> inner2 = qs[i];
                        if (values[i] == null) {
                            try {
                                final boolean d2 = inner2.done;
                                final Queue<T> q2 = inner2.queue;
                                final T v3 = (q2 != null) ? q2.poll() : null;
                                final boolean empty2 = v3 == null;
                                if (d2 && empty2) {
                                    this.cancelAll();
                                    this.discardAll(missed);
                                    a.onComplete();
                                    return;
                                }
                                if (!empty2) {
                                    values[i] = v3;
                                }
                            }
                            catch (Throwable ex3) {
                                ex3 = Operators.onOperatorError(null, ex3, values, this.actual.currentContext());
                                this.cancelAll();
                                this.discardAll(missed);
                                Exceptions.addThrowable(ZipCoordinator.ERROR, this, ex3);
                                ex3 = Exceptions.terminate(ZipCoordinator.ERROR, this);
                                a.onError(ex3);
                                return;
                            }
                        }
                    }
                }
                if (e != 0L) {
                    for (final ZipInner<T> inner2 : qs) {
                        inner2.request(e);
                    }
                    if (r != Long.MAX_VALUE) {
                        ZipCoordinator.REQUESTED.addAndGet(this, -e);
                    }
                }
                missed = ZipCoordinator.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        static int addWork(final ZipCoordinator<?, ?> instance) {
            while (true) {
                final int state = instance.wip;
                if (state == Integer.MIN_VALUE) {
                    return Integer.MIN_VALUE;
                }
                if (ZipCoordinator.WIP.compareAndSet(instance, state, state + 1)) {
                    return state;
                }
            }
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(ZipCoordinator.class, "wip");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(ZipCoordinator.class, "requested");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(ZipCoordinator.class, Throwable.class, "error");
        }
    }
    
    static final class ZipInner<T> implements InnerConsumer<T>
    {
        final ZipCoordinator<T, ?> parent;
        final int prefetch;
        final int limit;
        final int index;
        final Supplier<? extends Queue<T>> queueSupplier;
        volatile Queue<T> queue;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<ZipInner, Subscription> S;
        long produced;
        volatile boolean done;
        int sourceMode;
        
        ZipInner(final ZipCoordinator<T, ?> parent, final int prefetch, final int index, final Supplier<? extends Queue<T>> queueSupplier) {
            this.parent = parent;
            this.prefetch = prefetch;
            this.index = index;
            this.queueSupplier = queueSupplier;
            this.limit = Operators.unboundedOrLimit(prefetch);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(ZipInner.S, this, s)) {
                if (s instanceof Fuseable.QueueSubscription) {
                    final Fuseable.QueueSubscription<T> f = (Fuseable.QueueSubscription<T>)s;
                    final int m = f.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = 1;
                        this.queue = f;
                        this.done = true;
                        this.parent.drain(this, null);
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = 2;
                        this.queue = f;
                    }
                    else {
                        this.queue = (Queue)this.queueSupplier.get();
                    }
                }
                else {
                    this.queue = (Queue)this.queueSupplier.get();
                }
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
                this.parent.drain(this, null);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode != 2 && !this.queue.offer(t)) {
                Operators.onDiscard(t, this.currentContext());
                this.onError(Operators.onOperatorError(this.s, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), this.currentContext()));
                return;
            }
            this.parent.drain(this, t);
        }
        
        @Override
        public Context currentContext() {
            return this.parent.actual.currentContext();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.currentContext());
                return;
            }
            this.done = true;
            this.parent.error(t, this.index);
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.parent.drain(this, null);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (this.queue != null) ? this.queue.size() : 0;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done && this.s != Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        void cancel() {
            Operators.terminate(ZipInner.S, this);
        }
        
        void request(final long n) {
            if (this.sourceMode != 1) {
                final long p = this.produced + n;
                if (p >= this.limit) {
                    this.produced = 0L;
                    this.s.request(p);
                }
                else {
                    this.produced = p;
                }
            }
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(ZipInner.class, Subscription.class, "s");
        }
    }
    
    static final class PairwiseZipper<R> implements Function<Object[], R>
    {
        final BiFunction[] zippers;
        
        PairwiseZipper(final BiFunction[] zippers) {
            this.zippers = zippers;
        }
        
        @Override
        public R apply(final Object[] args) {
            Object o = this.zippers[0].apply(args[0], args[1]);
            for (int i = 1; i < this.zippers.length; ++i) {
                o = this.zippers[i].apply(o, args[i + 1]);
            }
            return (R)o;
        }
        
        public PairwiseZipper then(final BiFunction zipper) {
            final BiFunction[] zippers = this.zippers;
            final int n = zippers.length;
            final BiFunction[] newZippers = new BiFunction[n + 1];
            System.arraycopy(zippers, 0, newZippers, 0, n);
            newZippers[n] = zipper;
            return new PairwiseZipper(newZippers);
        }
    }
}
