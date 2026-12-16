// 
// Decompiled by Procyon v0.6.0
// 

package com.mojang.datafixers.optics.profunctors;

import ru.elementcraft.commons.__libraries__.com.google.common.reflect.TypeToken;
import java.util.function.Function;
import java.util.Objects;
import com.mojang.datafixers.kinds.K1;
import com.mojang.datafixers.kinds.CocartesianLike;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.kinds.App2;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.K2;

public interface Cocartesian<P extends K2, Mu extends Mu> extends Profunctor<P, Mu>
{
    default <P extends K2, Proof extends Mu> Cocartesian<P, Proof> unbox(final App<Proof, P> proofBox) {
        return (Cocartesian)proofBox;
    }
    
     <A, B, C> App2<P, Either<A, C>, Either<B, C>> left(final App2<P, A, B> p0);
    
    default <A, B, C> App2<P, Either<C, A>, Either<C, B>> right(final App2<P, A, B> input) {
        return (App2<P, Either<C, A>, Either<C, B>>)this.dimap(this.left((App2<P, Object, Object>)input), Either::swap, Either::swap);
    }
    
    default FunctorProfunctor<CocartesianLike.Mu, P, FunctorProfunctor.Mu<CocartesianLike.Mu>> toFP() {
        return new FunctorProfunctor<CocartesianLike.Mu, P, FunctorProfunctor.Mu<CocartesianLike.Mu>>() {
            @Override
            public <A, B, F extends K1> App2<P, App<F, A>, App<F, B>> distribute(final App<? extends CocartesianLike.Mu, F> proof, final App2<P, A, B> input) {
                return this.cap((CocartesianLike<F, Object, ?>)CocartesianLike.unbox((App<?, F>)proof), input);
            }
            
            private <A, B, F extends K1, C> App2<P, App<F, A>, App<F, B>> cap(final CocartesianLike<F, C, ?> cLike, final App2<P, A, B> input) {
                final Cocartesian this$0 = Cocartesian.this;
                final App2<P, Either<A, Object>, Either<B, Object>> left = Cocartesian.this.left(input);
                final Function<Object, Either<Object, Object>> g = e -> Either.unbox((App<Either.Mu<Object>, Object>)cLike.to(e));
                Objects.requireNonNull(cLike);
                return (App2<P, App<F, A>, App<F, B>>)this$0.dimap(left, g, cLike::from);
            }
        };
    }
    
    public interface Mu extends Profunctor.Mu
    {
        public static final TypeToken<Mu> TYPE_TOKEN = new TypeToken<Mu>() {};
    }
}
