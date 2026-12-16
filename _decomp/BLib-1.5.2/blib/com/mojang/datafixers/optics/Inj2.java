// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import java.util.function.Function;
import blib.com.mojang.datafixers.util.Either;

public final class Inj2<F, G, G2> implements Prism<Either<F, G>, Either<F, G2>, G, G2>
{
    public static final Inj2<?, ?, ?> INSTANCE;
    
    private Inj2() {
    }
    
    @Override
    public Either<Either<F, G2>, G> match(final Either<F, G> either) {
        return either.map(f -> Either.left(Either.left(f)), (Function<? super G, ? extends Either<Either<F, G2>, G>>)Either::right);
    }
    
    @Override
    public Either<F, G2> build(final G2 g2) {
        return Either.right(g2);
    }
    
    @Override
    public String toString() {
        return "inj2";
    }
    
    static {
        INSTANCE = new Inj2<Object, Object, Object>();
    }
}
