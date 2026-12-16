// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import java.util.Objects;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.FunctionType;
import java.util.function.Function;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.optics.profunctors.AffineP;
import blib.com.mojang.datafixers.kinds.K2;
import java.util.Optional;
import blib.com.mojang.datafixers.kinds.App2;

public interface ForgetOpt<R, A, B> extends App2<Mu<R>, A, B>
{
    default <R, A, B> ForgetOpt<R, A, B> unbox(final App2<Mu<R>, A, B> box) {
        return (ForgetOpt)box;
    }
    
    Optional<R> run(final A p0);
    
    public static final class Mu<R> implements K2
    {
    }
    
    public static final class Instance<R> implements AffineP<ForgetOpt.Mu<R>, Mu<R>>, App<Mu<R>, ForgetOpt.Mu<R>>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<ForgetOpt.Mu<R>, A, B>, App2<ForgetOpt.Mu<R>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<ForgetOpt.Mu<R>, A, B>, App2<ForgetOpt.Mu<R>, C, D>>)(input -> Optics.forgetOpt(c -> ForgetOpt.unbox((App2<ForgetOpt.Mu<Object>, Object, Object>)input).run(g.apply(c))));
        }
        
        @Override
        public <A, B, C> App2<ForgetOpt.Mu<R>, Pair<A, C>, Pair<B, C>> first(final App2<ForgetOpt.Mu<R>, A, B> input) {
            return (App2<ForgetOpt.Mu<R>, Pair<A, C>, Pair<B, C>>)Optics.forgetOpt(p -> ForgetOpt.unbox((App2<ForgetOpt.Mu<Object>, Object, Object>)input).run(p.getFirst()));
        }
        
        @Override
        public <A, B, C> App2<ForgetOpt.Mu<R>, Pair<C, A>, Pair<C, B>> second(final App2<ForgetOpt.Mu<R>, A, B> input) {
            return (App2<ForgetOpt.Mu<R>, Pair<C, A>, Pair<C, B>>)Optics.forgetOpt(p -> ForgetOpt.unbox((App2<ForgetOpt.Mu<Object>, Object, Object>)input).run(p.getSecond()));
        }
        
        @Override
        public <A, B, C> App2<ForgetOpt.Mu<R>, Either<A, C>, Either<B, C>> left(final App2<ForgetOpt.Mu<R>, A, B> input) {
            return (App2<ForgetOpt.Mu<R>, Either<A, C>, Either<B, C>>)Optics.forgetOpt(e -> {
                e.left();
                ForgetOpt.unbox((App2<ForgetOpt.Mu<Object>, Object, Object>)input);
                final ForgetOpt obj;
                Objects.requireNonNull(obj);
                final Optional optional;
                return optional.flatMap(obj::run);
            });
        }
        
        @Override
        public <A, B, C> App2<ForgetOpt.Mu<R>, Either<C, A>, Either<C, B>> right(final App2<ForgetOpt.Mu<R>, A, B> input) {
            return (App2<ForgetOpt.Mu<R>, Either<C, A>, Either<C, B>>)Optics.forgetOpt(e -> {
                e.right();
                ForgetOpt.unbox((App2<ForgetOpt.Mu<Object>, Object, Object>)input);
                final ForgetOpt obj;
                Objects.requireNonNull(obj);
                final Optional optional;
                return optional.flatMap(obj::run);
            });
        }
        
        public static final class Mu<R> implements AffineP.Mu
        {
        }
    }
}
