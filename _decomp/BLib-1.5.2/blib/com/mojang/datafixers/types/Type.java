// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.types;

import blib.com.mojang.datafixers.kinds.K1;
import com.google.common.collect.Maps;
import blib.com.mojang.datafixers.DSL;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.FieldFinder;
import blib.com.mojang.datafixers.OpticFinder;
import java.util.concurrent.atomic.AtomicReference;
import blib.com.mojang.datafixers.Typed;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.serialization.DataResult;
import blib.com.mojang.serialization.Dynamic;
import blib.com.mojang.datafixers.types.templates.TaggedChoice;
import blib.com.mojang.datafixers.types.families.RecursiveTypeFamily;
import blib.com.mojang.datafixers.functions.PointFreeRule;
import blib.com.mojang.datafixers.View;
import java.util.function.Function;
import blib.com.mojang.datafixers.functions.PointFree;
import blib.com.mojang.datafixers.functions.Functions;
import blib.com.mojang.datafixers.TypedOptic;
import blib.com.mojang.datafixers.DataFixUtils;
import blib.com.mojang.datafixers.TypeRewriteRule;
import blib.com.mojang.serialization.Codec;
import javax.annotation.Nullable;
import blib.com.mojang.datafixers.types.templates.TypeTemplate;
import blib.com.mojang.datafixers.RewriteResult;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.Map;
import blib.com.mojang.datafixers.kinds.App;

public abstract class Type<A> implements App<Mu, A>
{
    private static final Map<RewriteCacheKey, CompletableFuture<Optional<? extends RewriteResult<?, ?>>>> PENDING_REWRITE_CACHE;
    private static final Map<RewriteCacheKey, Optional<? extends RewriteResult<?, ?>>> REWRITE_CACHE;
    @Nullable
    private TypeTemplate template;
    @Nullable
    private Codec<A> codec;
    
    public static <A> Type<A> unbox(final App<Mu, A> box) {
        return (Type)box;
    }
    
    public RewriteResult<A, ?> rewriteOrNop(final TypeRewriteRule rule) {
        return DataFixUtils.orElseGet((Optional<? extends RewriteResult<A, ?>>)rule.rewrite((Type<Object>)this), () -> RewriteResult.nop((Type<Object>)this));
    }
    
    public static <S, T, A, B> RewriteResult<S, T> opticView(final Type<S> type, final RewriteResult<A, B> view, final TypedOptic<S, T, A, B> optic) {
        if (view.view().isNop()) {
            return (RewriteResult<S, T>)RewriteResult.nop(type);
        }
        return RewriteResult.create((View<S, T>)View.create((PointFree<Function<A, B>>)Functions.app((PointFree<Function<Function<A, B>, Function<A, B>>>)Functions.profunctorTransformer(optic), view.view().function())), view.recData());
    }
    
    public RewriteResult<A, ?> all(final TypeRewriteRule rule, final boolean recurse, final boolean checkIndex) {
        return (RewriteResult<A, ?>)RewriteResult.nop((Type<?>)this);
    }
    
    public Optional<RewriteResult<A, ?>> one(final TypeRewriteRule rule) {
        return Optional.empty();
    }
    
    public Optional<RewriteResult<A, ?>> everywhere(final TypeRewriteRule rule, final PointFreeRule optimizationRule, final boolean recurse, final boolean checkIndex) {
        final TypeRewriteRule rule2 = TypeRewriteRule.seq(TypeRewriteRule.orElse(rule, TypeRewriteRule::nop), TypeRewriteRule.all(TypeRewriteRule.everywhere(rule, optimizationRule, recurse, checkIndex), recurse, checkIndex));
        return this.rewrite(rule2, optimizationRule);
    }
    
    public Type<?> updateMu(final RecursiveTypeFamily newFamily) {
        return this;
    }
    
    public TypeTemplate template() {
        if (this.template == null) {
            this.template = this.buildTemplate();
        }
        return this.template;
    }
    
    public abstract TypeTemplate buildTemplate();
    
    public Optional<TaggedChoice.TaggedChoiceType<?>> findChoiceType(final String name, final int index) {
        return Optional.empty();
    }
    
    public Optional<Type<?>> findCheckedType(final int index) {
        return Optional.empty();
    }
    
    public final <T> DataResult<Pair<A, Dynamic<T>>> read(final Dynamic<T> input) {
        return this.codec().decode(input.getOps(), input.getValue()).map(v -> v.mapSecond(t -> new Dynamic(input.getOps(), t)));
    }
    
    public final Codec<A> codec() {
        if (this.codec == null) {
            this.codec = this.buildCodec();
        }
        return this.codec;
    }
    
    protected abstract Codec<A> buildCodec();
    
    public final <T> DataResult<T> write(final DynamicOps<T> ops, final A value) {
        return this.codec().encode(value, ops, ops.empty());
    }
    
    public final <T> DataResult<Dynamic<T>> writeDynamic(final DynamicOps<T> ops, final A value) {
        return this.write((DynamicOps<Object>)ops, value).map(result -> new Dynamic(ops, result));
    }
    
    public <T> DataResult<Pair<Typed<A>, T>> readTyped(final Dynamic<T> input) {
        return this.readTyped(input.getOps(), input.getValue());
    }
    
    public <T> DataResult<Pair<Typed<A>, T>> readTyped(final DynamicOps<T> ops, final T input) {
        return this.codec().decode(ops, input).map(vo -> vo.mapFirst(v -> new Typed((Type<Object>)this, ops, v)));
    }
    
    public <T> DataResult<Pair<Optional<?>, T>> read(final DynamicOps<T> ops, final TypeRewriteRule rule, final PointFreeRule fRule, final T input) {
        return this.codec().decode(ops, input).map(vo -> vo.mapFirst(v -> this.rewrite(rule, fRule).map(r -> r.view().function().evalCached().apply(ops).apply(v))));
    }
    
    public <T> DataResult<T> readAndWrite(final DynamicOps<T> ops, final Type<?> expectedType, final TypeRewriteRule rule, final PointFreeRule fRule, final T input) {
        final Optional<RewriteResult<A, ?>> rewriteResult = this.rewrite(rule, fRule);
        if (!rewriteResult.isPresent()) {
            return DataResult.error(() -> "Could not build a rewrite rule: " + rule + " " + fRule, input);
        }
        final View<A, ?> view = rewriteResult.get().view();
        if (view.isNop()) {
            return DataResult.success(input);
        }
        return this.codec().decode(ops, input).flatMap(pair -> this.capWrite(ops, expectedType, pair.getSecond(), pair.getFirst(), (View<A, Object>)view));
    }
    
    private <T, B> DataResult<T> capWrite(final DynamicOps<T> ops, final Type<?> expectedType, final T rest, final A value, final View<A, B> f) {
        if (!expectedType.equals(f.newType(), true, true)) {
            return DataResult.error(() -> "Rewritten type doesn't match");
        }
        return f.newType().codec().encode(f.function().evalCached().apply(ops).apply(value), ops, rest);
    }
    
    public Optional<RewriteResult<A, ?>> rewrite(final TypeRewriteRule rule, final PointFreeRule fRule) {
        final RewriteCacheKey key = new RewriteCacheKey(this, rule, fRule);
        final Optional<? extends RewriteResult<?, ?>> rewrite = Type.REWRITE_CACHE.get(key);
        if (rewrite != null) {
            return (Optional<RewriteResult<A, ?>>)rewrite;
        }
        final AtomicReference<CompletableFuture<Optional<? extends RewriteResult<?, ?>>>> ref = new AtomicReference<CompletableFuture<Optional<? extends RewriteResult<?, ?>>>>();
        final CompletableFuture<Optional<? extends RewriteResult<?, ?>>> pending = Type.PENDING_REWRITE_CACHE.computeIfAbsent(key, k -> {
            final CompletableFuture<Optional<? extends RewriteResult<?, ?>>> value = new CompletableFuture<Optional<? extends RewriteResult<?, ?>>>();
            ref.setPlain(value);
            return value;
        });
        if (ref.getPlain() != null) {
            final Optional<RewriteResult<A, ?>> result = rule.rewrite((Type<Object>)this).flatMap(r -> r.view().rewrite(fRule).map(view -> RewriteResult.create((View<Object, Object>)view, r.recData())));
            Type.REWRITE_CACHE.put(key, result);
            pending.complete(result);
            Type.PENDING_REWRITE_CACHE.remove(key);
            return result;
        }
        return pending.join();
    }
    
    public <FT, FR> Type<?> getSetType(final OpticFinder<FT> optic, final Type<FR> newType) {
        return optic.findType((Type<Object>)this, newType, false).orThrow().tType();
    }
    
    public Optional<Type<?>> findFieldTypeOpt(final String name) {
        return Optional.empty();
    }
    
    public Type<?> findFieldType(final String name) {
        return this.findFieldTypeOpt(name).orElseThrow(() -> new IllegalArgumentException("Field not found: " + name));
    }
    
    public OpticFinder<?> findField(final String name) {
        return new FieldFinder<Object>(name, this.findFieldType(name));
    }
    
    public Optional<A> point(final DynamicOps<?> ops) {
        return Optional.empty();
    }
    
    public Optional<Typed<A>> pointTyped(final DynamicOps<?> ops) {
        return this.point(ops).map(value -> new Typed((Type<Object>)this, ops, value));
    }
    
    public <FT, FR> Either<TypedOptic<A, ?, FT, FR>, FieldNotFoundException> findTypeCached(final Type<FT> type, final Type<FR> resultType, final TypeMatcher<FT, FR> matcher, final boolean recurse) {
        return (Either<TypedOptic<A, ?, FT, FR>, FieldNotFoundException>)this.findType((Type<Object>)type, (Type<Object>)resultType, (TypeMatcher<Object, Object>)matcher, recurse);
    }
    
    public <FT, FR> Either<TypedOptic<A, ?, FT, FR>, FieldNotFoundException> findType(final Type<FT> type, final Type<FR> resultType, final TypeMatcher<FT, FR> matcher, final boolean recurse) {
        return matcher.match((Type<Object>)this).map((Function<? super TypedOptic<Object, ?, FT, FR>, ? extends Either<TypedOptic<A, ?, FT, FR>, FieldNotFoundException>>)Either::left, r -> {
            if (r instanceof Continue) {
                return this.findTypeInChildren(type, resultType, (TypeMatcher<Object, Object>)matcher, recurse);
            }
            else {
                return (Either<TypedOptic<A, ?, Object, Object>, FieldNotFoundException>)Either.right(r);
            }
        });
    }
    
    public <FT, FR> Either<TypedOptic<A, ?, FT, FR>, FieldNotFoundException> findTypeInChildren(final Type<FT> type, final Type<FR> resultType, final TypeMatcher<FT, FR> matcher, final boolean recurse) {
        return Either.right(new FieldNotFoundException("No more children"));
    }
    
    public OpticFinder<A> finder() {
        return DSL.typeFinder(this);
    }
    
    public <B> Optional<A> ifSame(final Typed<B> value) {
        return this.ifSame(value.getType(), value.getValue());
    }
    
    public <B> Optional<A> ifSame(final Type<B> type, final B value) {
        if (this.equals(type, true, true)) {
            return Optional.of((A)value);
        }
        return Optional.empty();
    }
    
    public <B> Optional<RewriteResult<A, ?>> ifSame(final Type<B> type, final RewriteResult<B, ?> value) {
        if (this.equals(type, true, true)) {
            return Optional.of((RewriteResult<A, ?>)value);
        }
        return Optional.empty();
    }
    
    @Override
    public final boolean equals(final Object o) {
        return this == o || this.equals(o, false, true);
    }
    
    public abstract boolean equals(final Object p0, final boolean p1, final boolean p2);
    
    static {
        PENDING_REWRITE_CACHE = Maps.newConcurrentMap();
        REWRITE_CACHE = Maps.newConcurrentMap();
    }
    
    record RewriteCacheKey(Type<?> type, TypeRewriteRule rule, PointFreeRule optimizationRule) {}
    
    public static class Mu implements K1
    {
    }
    
    public abstract static class TypeError
    {
        private final String message;
        
        public TypeError(final String message) {
            this.message = message;
        }
        
        @Override
        public String toString() {
            return this.message;
        }
    }
    
    public static class FieldNotFoundException extends TypeError
    {
        public FieldNotFoundException(final String message) {
            super(message);
        }
    }
    
    public static final class Continue extends FieldNotFoundException
    {
        public Continue() {
            super("Continue");
        }
    }
    
    public interface TypeMatcher<FT, FR>
    {
         <S> Either<TypedOptic<S, ?, FT, FR>, FieldNotFoundException> match(final Type<S> p0);
    }
}
