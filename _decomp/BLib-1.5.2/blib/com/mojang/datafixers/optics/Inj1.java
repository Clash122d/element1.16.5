// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import java.util.function.Function;
import blib.com.mojang.datafixers.util.Either;

public final class Inj1<F, G, F2> implements Prism<Either<F, G>, Either<F2, G>, F, F2>
{
    public static final Inj1<?, ?, ?> INSTANCE;
    
    private Inj1() {
    }
    
    @Override
    public Either<Either<F2, G>, F> match(final Either<F, G> either) {
        return either.map((Function<? super F, ? extends Either<Either<F2, G>, F>>)Either::right, g -> Either.left(Either.right(g)));
    }
    
    @Override
    public Either<F2, G> build(final F2 f2) {
        return Either.left(f2);
    }
    
    @Override
    public String toString() {
        return "inj1";
    }
    
    static {
        INSTANCE = new Inj1<Object, Object, Object>();
    }
}
