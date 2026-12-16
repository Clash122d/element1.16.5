// 
// Decompiled by Procyon v0.6.0
// 

package com.mojang.datafixers;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.types.Type;

public interface OpticFinder<FT>
{
    Type<FT> type();
    
     <A, FR> Either<TypedOptic<A, ?, FT, FR>, Type.FieldNotFoundException> findType(final Type<A> p0, final Type<FR> p1, final boolean p2);
    
    default <A> Either<TypedOptic<A, ?, FT, FT>, Type.FieldNotFoundException> findType(final Type<A> containerType, final boolean recurse) {
        return this.findType(containerType, this.type(), recurse);
    }
    
    default <GT> OpticFinder<FT> inField(@Nullable final String name, final Type<GT> type) {
        final OpticFinder<FT> outer = this;
        return new OpticFinder<FT>() {
            @Override
            public Type<FT> type() {
                return outer.type();
            }
            
            @Override
            public <A, FR> Either<TypedOptic<A, ?, FT, FR>, Type.FieldNotFoundException> findType(final Type<A> containerType, final Type<FR> resultType, final boolean recurse) {
                final Either<TypedOptic<GT, ?, FT, FR>, Type.FieldNotFoundException> secondOptic = outer.findType(type, resultType, recurse);
                return secondOptic.map(l -> this.cap((Type<Object>)containerType, (TypedOptic<GT, Object, FT, Object>)l, recurse), (Function<? super Type.FieldNotFoundException, ? extends Either<TypedOptic<A, ?, FT, FR>, Type.FieldNotFoundException>>)Either::right);
            }
            
            private <A, FR, GR> Either<TypedOptic<A, ?, FT, FR>, Type.FieldNotFoundException> cap(final Type<A> containterType, final TypedOptic<GT, GR, FT, FR> l1, final boolean recurse) {
                final Either<TypedOptic<A, ?, GT, GR>, Type.FieldNotFoundException> first = DSL.fieldFinder(name, type).findType(containterType, l1.tType(), recurse);
                return first.mapLeft(l -> l.compose(l1));
            }
        };
    }
}
