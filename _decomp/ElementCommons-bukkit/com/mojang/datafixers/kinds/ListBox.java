// 
// Decompiled by Procyon v0.6.0
// 

package com.mojang.datafixers.kinds;

import java.util.Iterator;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;

public final class ListBox<T> implements App<Mu, T>
{
    private final List<T> value;
    
    public static <T> List<T> unbox(final App<Mu, T> box) {
        return (List<T>)((ListBox)box).value;
    }
    
    public static <T> ListBox<T> create(final List<T> value) {
        return new ListBox<T>(value);
    }
    
    private ListBox(final List<T> value) {
        this.value = value;
    }
    
    public static <F extends K1, A, B> App<F, List<B>> traverse(final Applicative<F, ?> applicative, final Function<A, App<F, B>> function, final List<A> input) {
        return applicative.map((Function<? super App<Mu, B>, ? extends List<B>>)ListBox::unbox, Instance.INSTANCE.traverse(applicative, function, create(input)));
    }
    
    public static <F extends K1, A> App<F, List<A>> flip(final Applicative<F, ?> applicative, final List<App<F, A>> input) {
        return applicative.map((Function<? super App<Mu, Object>, ? extends List<A>>)ListBox::unbox, ((Traversable<Mu, Mu>)Instance.INSTANCE).flip(applicative, (App<Mu, App<F, Object>>)create(input)));
    }
    
    public static final class Mu implements K1
    {
    }
    
    public enum Instance implements Traversable<ListBox.Mu, Mu>
    {
        INSTANCE;
        
        @Override
        public <T, R> App<ListBox.Mu, R> map(final Function<? super T, ? extends R> func, final App<ListBox.Mu, T> ts) {
            return (App<ListBox.Mu, R>)ListBox.create((List<Object>)ListBox.unbox(ts).stream().map((Function<? super Object, ?>)func).collect((Collector<? super Object, ?, List<T>>)Collectors.toList()));
        }
        
        @Override
        public <F extends K1, A, B> App<F, App<ListBox.Mu, B>> traverse(final Applicative<F, ?> applicative, final Function<A, App<F, B>> function, final App<ListBox.Mu, A> input) {
            final List<? extends A> list = ListBox.unbox((App<ListBox.Mu, ? extends A>)input);
            App<F, ImmutableList.Builder<B>> result = applicative.point(ImmutableList.builder());
            for (final A a : list) {
                final App<F, B> fb = function.apply(a);
                result = applicative.ap2((App<F, BiFunction<ImmutableList.Builder<B>, B, ImmutableList.Builder<B>>>)applicative.point((BiFunction<A, B, R>)ImmutableList.Builder::add), result, fb);
            }
            return applicative.map(b -> ListBox.create((List<Object>)b.build()), result);
        }
        
        public static final class Mu implements Traversable.Mu
        {
        }
    }
}
