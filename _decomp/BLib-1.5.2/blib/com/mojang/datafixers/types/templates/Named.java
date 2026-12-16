// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.types.templates;

import blib.com.mojang.datafixers.optics.Optic;
import blib.com.mojang.datafixers.kinds.K1;
import com.google.common.reflect.TypeToken;
import blib.com.mojang.datafixers.optics.Optics;
import blib.com.mojang.datafixers.optics.profunctors.Cartesian;
import java.util.Objects;
import blib.com.mojang.serialization.Lifecycle;
import blib.com.mojang.serialization.DataResult;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.serialization.Codec;
import blib.com.mojang.datafixers.types.families.RecursiveTypeFamily;
import java.util.Optional;
import blib.com.mojang.datafixers.TypeRewriteRule;
import blib.com.mojang.datafixers.TypedOptic;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.RewriteResult;
import java.util.function.IntFunction;
import blib.com.mojang.datafixers.util.Either;
import javax.annotation.Nullable;
import blib.com.mojang.datafixers.types.Type;
import blib.com.mojang.datafixers.FamilyOptic;
import blib.com.mojang.datafixers.DSL;
import blib.com.mojang.datafixers.types.families.TypeFamily;

record Named(String name, TypeTemplate element) implements TypeTemplate {
    @Override
    public int size() {
        return this.element.size();
    }
    
    @Override
    public TypeFamily apply(final TypeFamily family) {
        return index -> DSL.named(this.name, this.element.apply(family).apply(index));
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
        return (IntFunction<RewriteResult<?, ?>>)(index -> {
            final RewriteResult<?, ?> elementResult = this.element.hmap(family, function).apply(index);
            return this.cap(family, index, elementResult);
        });
    }
    
    private <A> RewriteResult<Pair<String, A>, ?> cap(final TypeFamily family, final int index, final RewriteResult<A, ?> elementResult) {
        return NamedType.fix((NamedType)this.apply(family).apply(index), elementResult);
    }
    
    @Override
    public String toString() {
        return "NamedTypeTag[" + this.name + ": " + this.element;
    }
    
    public static final class NamedType<A> extends Type<Pair<String, A>>
    {
        protected final String name;
        protected final Type<A> element;
        
        public NamedType(final String name, final Type<A> element) {
            this.name = name;
            this.element = element;
        }
        
        public static <A, B> RewriteResult<Pair<String, A>, ?> fix(final NamedType<A> type, final RewriteResult<A, B> instance) {
            if (instance.view().isNop()) {
                return (RewriteResult<Pair<String, A>, ?>)RewriteResult.nop(type);
            }
            return Type.opticView(type, instance, (TypedOptic<Pair<String, A>, ?, A, B>)wrapOptic(type.name, (TypedOptic<A, B, A, B>)TypedOptic.adapter(instance.view().type(), instance.view().newType())));
        }
        
        @Override
        public RewriteResult<Pair<String, A>, ?> all(final TypeRewriteRule rule, final boolean recurse, final boolean checkIndex) {
            final RewriteResult<A, ?> elementView = this.element.rewriteOrNop(rule);
            return fix(this, elementView);
        }
        
        @Override
        public Optional<RewriteResult<Pair<String, A>, ?>> one(final TypeRewriteRule rule) {
            final Optional<RewriteResult<A, ?>> view = rule.rewrite(this.element);
            return view.map(instance -> fix((NamedType<Object>)this, (RewriteResult<Object, Object>)instance));
        }
        
        @Override
        public Type<?> updateMu(final RecursiveTypeFamily newFamily) {
            return DSL.named(this.name, this.element.updateMu(newFamily));
        }
        
        @Override
        public TypeTemplate buildTemplate() {
            return DSL.named(this.name, this.element.template());
        }
        
        @Override
        public Optional<TaggedChoice.TaggedChoiceType<?>> findChoiceType(final String name, final int index) {
            return this.element.findChoiceType(name, index);
        }
        
        @Override
        public Optional<Type<?>> findCheckedType(final int index) {
            return this.element.findCheckedType(index);
        }
        
        @Override
        protected Codec<Pair<String, A>> buildCodec() {
            return new Codec<Pair<String, A>>() {
                @Override
                public <T> DataResult<Pair<Pair<String, A>, T>> decode(final DynamicOps<T> ops, final T input) {
                    return NamedType.this.element.codec().decode(ops, input).map(vo -> vo.mapFirst(v -> Pair.of(NamedType.this.name, v))).setLifecycle(Lifecycle.experimental());
                }
                
                @Override
                public <T> DataResult<T> encode(final Pair<String, A> input, final DynamicOps<T> ops, final T prefix) {
                    if (!Objects.equals(input.getFirst(), NamedType.this.name)) {
                        return DataResult.error(() -> "Named type name doesn't match: expected: " + NamedType.this.name + ", got: " + (String)input.getFirst(), prefix);
                    }
                    return NamedType.this.element.codec().encode(input.getSecond(), ops, prefix).setLifecycle(Lifecycle.experimental());
                }
            };
        }
        
        @Override
        public String toString() {
            return "NamedType[\"" + this.name + "\", " + this.element;
        }
        
        public String name() {
            return this.name;
        }
        
        public Type<A> element() {
            return this.element;
        }
        
        @Override
        public boolean equals(final Object obj, final boolean ignoreRecursionPoints, final boolean checkIndex) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NamedType)) {
                return false;
            }
            final NamedType<?> other = (NamedType<?>)obj;
            return Objects.equals(this.name, other.name) && this.element.equals(other.element, ignoreRecursionPoints, checkIndex);
        }
        
        @Override
        public int hashCode() {
            int result = this.name.hashCode();
            result = 31 * result + this.element.hashCode();
            return result;
        }
        
        @Override
        public Optional<Type<?>> findFieldTypeOpt(final String name) {
            return this.element.findFieldTypeOpt(name);
        }
        
        @Override
        public Optional<Pair<String, A>> point(final DynamicOps<?> ops) {
            return this.element.point(ops).map(value -> Pair.of(this.name, value));
        }
        
        @Override
        public <FT, FR> Either<TypedOptic<Pair<String, A>, ?, FT, FR>, FieldNotFoundException> findTypeInChildren(final Type<FT> type, final Type<FR> resultType, final TypeMatcher<FT, FR> matcher, final boolean recurse) {
            return this.element.findType(type, resultType, matcher, recurse).mapLeft(o -> wrapOptic(this.name, (TypedOptic<Object, Object, Object, Object>)o));
        }
        
        protected static <A, B, FT, FR> TypedOptic<Pair<String, A>, Pair<String, B>, FT, FR> wrapOptic(final String name, final TypedOptic<A, B, FT, FR> optic) {
            return new TypedOptic<Pair<String, A>, Pair<String, B>, A, B>(Cartesian.Mu.TYPE_TOKEN, DSL.named(name, optic.sType()), DSL.named(name, optic.tType()), optic.sType(), optic.tType(), (Optic<?, Pair<String, A>, Pair<String, B>, A, B>)Optics.proj2()).compose(optic);
        }
    }
}
