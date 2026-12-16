// 
// Decompiled by Procyon v0.6.0
// 

package com.mojang.datafixers;

import com.mojang.datafixers.optics.profunctors.Cartesian;
import com.mojang.datafixers.util.Pair;
import com.mojang.datafixers.types.templates.TaggedChoice;
import com.mojang.datafixers.types.templates.Tag;
import com.mojang.datafixers.optics.Optic;
import com.mojang.datafixers.kinds.K1;
import ru.elementcraft.commons.__libraries__.com.google.common.reflect.TypeToken;
import com.mojang.datafixers.optics.Optics;
import com.mojang.datafixers.optics.profunctors.Profunctor;
import java.util.Objects;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.types.Type;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;

public final class FieldFinder<FT> implements OpticFinder<FT>
{
    @Nullable
    private final String name;
    private final Type<FT> type;
    
    public FieldFinder(@Nullable final String name, final Type<FT> type) {
        this.name = name;
        this.type = type;
    }
    
    @Override
    public Type<FT> type() {
        return this.type;
    }
    
    @Override
    public <A, FR> Either<TypedOptic<A, ?, FT, FR>, Type.FieldNotFoundException> findType(final Type<A> containerType, final Type<FR> resultType, final boolean recurse) {
        return containerType.findTypeCached(this.type, resultType, new Matcher<FT, FR>(this.name, this.type, resultType), recurse);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FieldFinder)) {
            return false;
        }
        final FieldFinder<?> that = (FieldFinder<?>)o;
        return Objects.equals(this.name, that.name) && Objects.equals(this.type, that.type);
    }
    
    @Override
    public int hashCode() {
        int result = (this.name != null) ? this.name.hashCode() : 0;
        result = 31 * result + this.type.hashCode();
        return result;
    }
    
    private static final class Matcher<FT, FR> implements Type.TypeMatcher<FT, FR>
    {
        private final Type<FR> resultType;
        @Nullable
        private final String name;
        private final Type<FT> type;
        
        public Matcher(@Nullable final String name, final Type<FT> type, final Type<FR> resultType) {
            this.resultType = resultType;
            this.name = name;
            this.type = type;
        }
        
        @Override
        public <S> Either<TypedOptic<S, ?, FT, FR>, Type.FieldNotFoundException> match(final Type<S> targetType) {
            if (this.name == null && this.type.equals(targetType, true, false)) {
                return Either.left((TypedOptic<S, ?, FT, FR>)new TypedOptic<S, Object, FT, FR>(Profunctor.Mu.TYPE_TOKEN, targetType, this.resultType, (Type<FT>)targetType, this.resultType, (Optic<?, S, ?, FT, FR>)Optics.id()));
            }
            if (!(targetType instanceof Tag.TagType)) {
                if (targetType instanceof final TaggedChoice.TaggedChoiceType taggedChoiceType) {
                    final TaggedChoice.TaggedChoiceType<FT> choiceType = taggedChoiceType;
                    if (Objects.equals(this.name, choiceType.getName())) {
                        if (!Objects.equals(this.type, choiceType.getKeyType())) {
                            return Either.right(new Type.FieldNotFoundException(String.format("Type error for field \"%s\": expected type: %s, actual type: %s)", this.name, this.type, choiceType.getKeyType())));
                        }
                        if (!Objects.equals(this.type, this.resultType)) {
                            return Either.right(new Type.FieldNotFoundException("TaggedChoiceType key type change is unsupported."));
                        }
                        return Either.left((TypedOptic<S, ?, FT, FR>)this.capChoice(choiceType));
                    }
                }
                return (Either<TypedOptic<S, ?, FT, FR>, Type.FieldNotFoundException>)Either.right(new Type.Continue());
            }
            final Tag.TagType<S> tagType = (Tag.TagType)targetType;
            if (!Objects.equals(tagType.name(), this.name)) {
                return Either.right(new Type.FieldNotFoundException(String.format("Not found: \"%s\" (in type: %s)", this.name, targetType)));
            }
            if (!Objects.equals(this.type, tagType.element())) {
                return Either.right(new Type.FieldNotFoundException(String.format("Type error for field \"%s\": expected type: %s, actual type: %s)", this.name, this.type, tagType.element())));
            }
            return Either.left((TypedOptic<S, ?, FT, FR>)new TypedOptic<S, Object, FT, FR>(Profunctor.Mu.TYPE_TOKEN, tagType, DSL.field(tagType.name(), this.resultType), this.type, this.resultType, (Optic<?, S, ?, FT, FR>)Optics.id()));
        }
        
        private <V> TypedOptic<Pair<FT, V>, ?, FT, FT> capChoice(final Type<?> choiceType) {
            return new TypedOptic<Pair<FT, V>, Object, FT, FT>(Cartesian.Mu.TYPE_TOKEN, (Type<Pair<FT, V>>)choiceType, choiceType, this.type, this.type, (Optic<?, Pair<FT, V>, ?, FT, FT>)Optics.proj1());
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final Matcher<?, ?> matcher = (Matcher<?, ?>)o;
            return Objects.equals(this.resultType, matcher.resultType) && Objects.equals(this.name, matcher.name) && Objects.equals(this.type, matcher.type);
        }
        
        @Override
        public int hashCode() {
            int result = this.resultType.hashCode();
            result = 31 * result + ((this.name != null) ? this.name.hashCode() : 0);
            result = 31 * result + this.type.hashCode();
            return result;
        }
    }
}
