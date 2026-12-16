// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.types.templates;

import java.util.Objects;
import blib.com.mojang.datafixers.types.families.RecursiveTypeFamily;
import java.util.Optional;
import blib.com.mojang.datafixers.TypeRewriteRule;
import blib.com.mojang.serialization.Lifecycle;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.serialization.DataResult;
import blib.com.mojang.serialization.Codec;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.datafixers.TypedOptic;
import blib.com.mojang.datafixers.RewriteResult;
import java.util.function.IntFunction;
import blib.com.mojang.datafixers.util.Either;
import javax.annotation.Nullable;
import blib.com.mojang.datafixers.types.Type;
import blib.com.mojang.datafixers.FamilyOptic;
import blib.com.mojang.datafixers.DSL;
import blib.com.mojang.datafixers.types.families.TypeFamily;

record Hook(TypeTemplate element, HookFunction preRead, HookFunction postWrite) implements TypeTemplate {
    @Override
    public int size() {
        return this.element.size();
    }
    
    @Override
    public TypeFamily apply(final TypeFamily family) {
        return index -> DSL.hook(this.element.apply(family).apply(index), this.preRead, this.postWrite);
    }
    
    @Override
    public <A, B> FamilyOptic<A, B> applyO(final FamilyOptic<A, B> input, final Type<A> aType, final Type<B> bType) {
        return TypeFamily.familyOptic(i -> this.element.applyO(input, (Type<Object>)aType, (Type<Object>)bType).apply(i));
    }
    
    @Override
    public <FT, FR> Either<TypeTemplate, Type.FieldNotFoundException> findFieldOrType(final int index, @Nullable final String name, final Type<FT> type, final Type<FR> resultType) {
        return this.element.findFieldOrType(index, name, type, resultType);
    }
    
    @Override
    public IntFunction<RewriteResult<?, ?>> hmap(final TypeFamily family, final IntFunction<RewriteResult<?, ?>> function) {
        return index -> {
            final RewriteResult<?, ?> elementResult = this.element.hmap(family, function).apply(index);
            return this.cap(family, index, elementResult);
        };
    }
    
    private <A> RewriteResult<A, ?> cap(final TypeFamily family, final int index, final RewriteResult<A, ?> elementResult) {
        return HookType.fix((HookType)this.apply(family).apply(index), elementResult);
    }
    
    @Override
    public String toString() {
        return "Hook[" + this.element + ", " + this.preRead + ", " + this.postWrite;
    }
    
    public interface HookFunction
    {
        public static final HookFunction IDENTITY = new HookFunction() {
            @Override
            public <T> T apply(final DynamicOps<T> ops, final T value) {
                return value;
            }
        };
        
         <T> T apply(final DynamicOps<T> p0, final T p1);
    }
    
    public static final class HookType<A> extends Type<A>
    {
        private final Type<A> delegate;
        private final HookFunction preRead;
        private final HookFunction postWrite;
        
        public HookType(final Type<A> delegate, final HookFunction preRead, final HookFunction postWrite) {
            this.delegate = delegate;
            this.preRead = preRead;
            this.postWrite = postWrite;
        }
        
        @Override
        protected Codec<A> buildCodec() {
            return new Codec<A>() {
                @Override
                public <T> DataResult<Pair<A, T>> decode(final DynamicOps<T> ops, final T input) {
                    return (DataResult<Pair<A, T>>)HookType.this.delegate.codec().decode(ops, (T)HookType.this.preRead.apply((DynamicOps<T>)ops, (T)input)).setLifecycle(Lifecycle.experimental());
                }
                
                @Override
                public <T> DataResult<T> encode(final A input, final DynamicOps<T> ops, final T prefix) {
                    return HookType.this.delegate.codec().encode(input, ops, prefix).map(v -> HookType.this.postWrite.apply(ops, v)).setLifecycle(Lifecycle.experimental());
                }
            };
        }
        
        @Override
        public RewriteResult<A, ?> all(final TypeRewriteRule rule, final boolean recurse, final boolean checkIndex) {
            return fix(this, this.delegate.rewriteOrNop(rule));
        }
        
        @Override
        public Optional<RewriteResult<A, ?>> one(final TypeRewriteRule rule) {
            return rule.rewrite(this.delegate).map(view -> fix((HookType<Object>)this, (RewriteResult<Object, Object>)view));
        }
        
        @Override
        public Type<?> updateMu(final RecursiveTypeFamily newFamily) {
            return new HookType<Object>(this.delegate.updateMu(newFamily), this.preRead, this.postWrite);
        }
        
        @Override
        public TypeTemplate buildTemplate() {
            return DSL.hook(this.delegate.template(), this.preRead, this.postWrite);
        }
        
        @Override
        public Optional<TaggedChoice.TaggedChoiceType<?>> findChoiceType(final String name, final int index) {
            return this.delegate.findChoiceType(name, index);
        }
        
        @Override
        public Optional<Type<?>> findCheckedType(final int index) {
            return this.delegate.findCheckedType(index);
        }
        
        @Override
        public Optional<Type<?>> findFieldTypeOpt(final String name) {
            return this.delegate.findFieldTypeOpt(name);
        }
        
        @Override
        public Optional<A> point(final DynamicOps<?> ops) {
            return this.delegate.point(ops);
        }
        
        @Override
        public <FT, FR> Either<TypedOptic<A, ?, FT, FR>, FieldNotFoundException> findTypeInChildren(final Type<FT> type, final Type<FR> resultType, final TypeMatcher<FT, FR> matcher, final boolean recurse) {
            return this.delegate.findType(type, resultType, matcher, recurse).mapLeft(optic -> wrapOptic((TypedOptic<Object, Object, Object, Object>)optic, this.preRead, this.postWrite));
        }
        
        public static <A, B> RewriteResult<A, ?> fix(final HookType<A> type, final RewriteResult<A, B> instance) {
            if (instance.view().isNop()) {
                return (RewriteResult<A, ?>)RewriteResult.nop((Type<?>)type);
            }
            return Type.opticView(type, instance, (TypedOptic<A, ?, A, B>)wrapOptic((TypedOptic<S, T, A, B>)TypedOptic.adapter(instance.view().type(), instance.view().newType()), type.preRead, type.postWrite));
        }
        
        protected static <A, B, FT, FR> TypedOptic<A, B, FT, FR> wrapOptic(final TypedOptic<A, B, FT, FR> optic, final HookFunction preRead, final HookFunction postWrite) {
            return optic.castOuter(DSL.hook(optic.sType(), preRead, postWrite), DSL.hook(optic.tType(), preRead, postWrite));
        }
        
        @Override
        public String toString() {
            return "HookType[" + this.delegate + ", " + this.preRead + ", " + this.postWrite;
        }
        
        @Override
        public boolean equals(final Object obj, final boolean ignoreRecursionPoints, final boolean checkIndex) {
            if (!(obj instanceof HookType)) {
                return false;
            }
            final HookType<?> type = (HookType<?>)obj;
            return this.delegate.equals(type.delegate, ignoreRecursionPoints, checkIndex) && Objects.equals(this.preRead, type.preRead) && Objects.equals(this.postWrite, type.postWrite);
        }
        
        @Override
        public int hashCode() {
            int result = this.delegate.hashCode();
            result = 31 * result + this.preRead.hashCode();
            result = 31 * result + this.postWrite.hashCode();
            return result;
        }
    }
}
