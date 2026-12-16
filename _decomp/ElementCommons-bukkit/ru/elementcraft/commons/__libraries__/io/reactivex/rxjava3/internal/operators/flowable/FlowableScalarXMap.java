// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.ScalarSubscription;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public final class FlowableScalarXMap
{
    private FlowableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }
    
    public static <T, R> boolean tryScalarXMapSubscribe(final Publisher<T> source, final Subscriber<? super R> subscriber, final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        if (!(source instanceof Supplier)) {
            return false;
        }
        T t;
        try {
            t = ((Supplier)source).get();
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptySubscription.error(ex, subscriber);
            return true;
        }
        if (t == null) {
            EmptySubscription.complete(subscriber);
            return true;
        }
        Publisher<? extends R> r;
        try {
            r = Objects.requireNonNull((Publisher<? extends R>)mapper.apply(t), "The mapper returned a null Publisher");
        }
        catch (final Throwable ex2) {
            Exceptions.throwIfFatal(ex2);
            EmptySubscription.error(ex2, subscriber);
            return true;
        }
        if (r instanceof Supplier) {
            R u;
            try {
                u = ((Supplier)r).get();
            }
            catch (final Throwable ex3) {
                Exceptions.throwIfFatal(ex3);
                EmptySubscription.error(ex3, subscriber);
                return true;
            }
            if (u == null) {
                EmptySubscription.complete(subscriber);
                return true;
            }
            subscriber.onSubscribe(new ScalarSubscription<Object>(subscriber, u));
        }
        else {
            r.subscribe(subscriber);
        }
        return true;
    }
    
    public static <T, U> Flowable<U> scalarXMap(final T value, final Function<? super T, ? extends Publisher<? extends U>> mapper) {
        return RxJavaPlugins.onAssembly((Flowable<U>)new ScalarXMapFlowable(value, (Function<? super Object, ? extends Publisher<?>>)mapper));
    }
    
    static final class ScalarXMapFlowable<T, R> extends Flowable<R>
    {
        final T value;
        final Function<? super T, ? extends Publisher<? extends R>> mapper;
        
        ScalarXMapFlowable(final T value, final Function<? super T, ? extends Publisher<? extends R>> mapper) {
            this.value = value;
            this.mapper = mapper;
        }
        
        public void subscribeActual(final Subscriber<? super R> s) {
            Publisher<? extends R> other;
            try {
                other = Objects.requireNonNull((Publisher<? extends R>)this.mapper.apply(this.value), "The mapper returned a null Publisher");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                EmptySubscription.error(e, s);
                return;
            }
            if (other instanceof Supplier) {
                R u;
                try {
                    u = ((Supplier)other).get();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    EmptySubscription.error(ex, s);
                    return;
                }
                if (u == null) {
                    EmptySubscription.complete(s);
                    return;
                }
                s.onSubscribe(new ScalarSubscription<Object>(s, u));
            }
            else {
                other.subscribe(s);
            }
        }
    }
}
