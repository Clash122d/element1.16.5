// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers;

import blib.com.mojang.datafixers.types.templates.Tag;
import blib.com.mojang.datafixers.types.templates.TaggedChoice;
import java.util.Objects;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.types.Type;

final class NamedChoiceFinder<FT> implements OpticFinder<FT>
{
    private final String name;
    private final Type<FT> type;
    
    public NamedChoiceFinder(final String name, final Type<FT> type) {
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
        if (!(o instanceof NamedChoiceFinder)) {
            return false;
        }
        final NamedChoiceFinder<?> that = (NamedChoiceFinder<?>)o;
        return Objects.equals(this.name, that.name) && Objects.equals(this.type, that.type);
    }
    
    @Override
    public int hashCode() {
        int result = this.name.hashCode();
        result = 31 * result + this.type.hashCode();
        return result;
    }
    
    private static class Matcher<FT, FR> implements Type.TypeMatcher<FT, FR>
    {
        private final Type<FR> resultType;
        private final String name;
        private final Type<FT> type;
        
        public Matcher(final String name, final Type<FT> type, final Type<FR> resultType) {
            this.resultType = resultType;
            this.name = name;
            this.type = type;
        }
        
        @Override
        public <S> Either<TypedOptic<S, ?, FT, FR>, Type.FieldNotFoundException> match(final Type<S> targetType) {
            if (targetType instanceof final TaggedChoice.TaggedChoiceType taggedChoiceType) {
                final TaggedChoice.TaggedChoiceType<?> choiceType = taggedChoiceType;
                final Type<?> elementType = choiceType.types().get(this.name);
                if (elementType == null) {
                    return (Either<TypedOptic<S, ?, FT, FR>, Type.FieldNotFoundException>)Either.right(new Type.Continue());
                }
                if (!Objects.equals(this.type, elementType)) {
                    return Either.right(new Type.FieldNotFoundException(String.format("Type error for choice type \"%s\": expected type: %s, actual type: %s)", this.name, targetType, elementType)));
                }
                return Either.left((TypedOptic<S, ?, FT, FR>)TypedOptic.tagged(choiceType, this.name, this.type, this.resultType));
            }
            else {
                if (targetType instanceof Tag.TagType) {
                    return Either.right(new Type.FieldNotFoundException("in tag"));
                }
                return (Either<TypedOptic<S, ?, FT, FR>, Type.FieldNotFoundException>)Either.right(new Type.Continue());
            }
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
            result = 31 * result + this.name.hashCode();
            result = 31 * result + this.type.hashCode();
            return result;
        }
    }
}
