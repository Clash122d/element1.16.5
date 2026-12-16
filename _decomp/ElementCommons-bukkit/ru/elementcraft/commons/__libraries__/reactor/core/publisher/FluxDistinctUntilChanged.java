// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.Function;

final class FluxDistinctUntilChanged<T, K> extends InternalFluxOperator<T, T>
{
    final Function<? super T, K> keyExtractor;
    final BiPredicate<? super K, ? super K> keyComparator;
    
    FluxDistinctUntilChanged(final Flux<? extends T> source, final Function<? super T, K> keyExtractor, final BiPredicate<? super K, ? super K> keyComparator) {
        super(source);
        this.keyExtractor = Objects.requireNonNull(keyExtractor, "keyExtractor");
        this.keyComparator = Objects.requireNonNull(keyComparator, "keyComparator");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        if (actual instanceof Fuseable.ConditionalSubscriber) {
            return new DistinctUntilChangedConditionalSubscriber<Object, Object>((Fuseable.ConditionalSubscriber)actual, this.keyExtractor, this.keyComparator);
        }
        return new DistinctUntilChangedSubscriber<Object, Object>(actual, this.keyExtractor, this.keyComparator);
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
    
    static final class DistinctUntilChangedSubscriber<T, K> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        final Function<? super T, K> keyExtractor;
        final BiPredicate<? super K, ? super K> keyComparator;
        Subscription s;
        boolean done;
        @Nullable
        K lastKey;
        
        DistinctUntilChangedSubscriber(final CoreSubscriber<? super T> actual, final Function<? super T, K> keyExtractor, final BiPredicate<? super K, ? super K> keyComparator) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.keyExtractor = keyExtractor;
            this.keyComparator = keyComparator;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.tryOnNext(t)) {
                this.s.request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return true;
            }
            K k;
            try {
                k = Objects.requireNonNull(this.keyExtractor.apply(t), "The distinct extractor returned a null value.");
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.ctx));
                Operators.onDiscard(t, this.ctx);
                return true;
            }
            if (null == this.lastKey) {
                this.lastKey = k;
                this.actual.onNext(t);
                return true;
            }
            boolean equiv;
            try {
                equiv = this.keyComparator.test((Object)this.lastKey, (Object)k);
            }
            catch (final Throwable e2) {
                this.onError(Operators.onOperatorError(this.s, e2, t, this.ctx));
                Operators.onDiscard(t, this.ctx);
                return true;
            }
            if (equiv) {
                Operators.onDiscard(t, this.ctx);
                return false;
            }
            this.lastKey = k;
            this.actual.onNext(t);
            return true;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.ctx);
                return;
            }
            this.done = true;
            this.lastKey = null;
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.lastKey = null;
            this.actual.onComplete();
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
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            this.lastKey = null;
        }
    }
    
    static final class DistinctUntilChangedConditionalSubscriber<T, K> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T>
    {
        final Fuseable.ConditionalSubscriber<? super T> actual;
        final Context ctx;
        final Function<? super T, K> keyExtractor;
        final BiPredicate<? super K, ? super K> keyComparator;
        Subscription s;
        boolean done;
        @Nullable
        K lastKey;
        
        DistinctUntilChangedConditionalSubscriber(final Fuseable.ConditionalSubscriber<? super T> actual, final Function<? super T, K> keyExtractor, final BiPredicate<? super K, ? super K> keyComparator) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.keyExtractor = keyExtractor;
            this.keyComparator = keyComparator;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.tryOnNext(t)) {
                this.s.request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return true;
            }
            K k;
            try {
                k = Objects.requireNonNull(this.keyExtractor.apply(t), "The distinct extractor returned a null value.");
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.ctx));
                Operators.onDiscard(t, this.ctx);
                return true;
            }
            if (null == this.lastKey) {
                this.lastKey = k;
                return this.actual.tryOnNext(t);
            }
            boolean equiv;
            try {
                equiv = this.keyComparator.test((Object)this.lastKey, (Object)k);
            }
            catch (final Throwable e2) {
                this.onError(Operators.onOperatorError(this.s, e2, t, this.ctx));
                Operators.onDiscard(t, this.ctx);
                return true;
            }
            if (equiv) {
                Operators.onDiscard(t, this.ctx);
                return false;
            }
            this.lastKey = k;
            return this.actual.tryOnNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.ctx);
                return;
            }
            this.done = true;
            this.lastKey = null;
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.lastKey = null;
            this.actual.onComplete();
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
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            this.lastKey = null;
        }
    }
}
