// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;

public enum SubscriptionHelper implements Subscription
{
    CANCELLED;
    
    @Override
    public void request(final long n) {
    }
    
    @Override
    public void cancel() {
    }
    
    public static boolean validate(final Subscription current, final Subscription next) {
        if (next == null) {
            RxJavaPlugins.onError(new NullPointerException("next is null"));
            return false;
        }
        if (current != null) {
            next.cancel();
            reportSubscriptionSet();
            return false;
        }
        return true;
    }
    
    public static void reportSubscriptionSet() {
        RxJavaPlugins.onError(new ProtocolViolationException("Subscription already set!"));
    }
    
    public static boolean validate(final long n) {
        if (n <= 0L) {
            RxJavaPlugins.onError(new IllegalArgumentException("n > 0 required but it was " + n));
            return false;
        }
        return true;
    }
    
    public static void reportMoreProduced(final long n) {
        RxJavaPlugins.onError(new ProtocolViolationException("More produced than requested: " + n));
    }
    
    public static boolean set(final AtomicReference<Subscription> field, final Subscription s) {
        while (true) {
            final Subscription current = field.get();
            if (current == SubscriptionHelper.CANCELLED) {
                if (s != null) {
                    s.cancel();
                }
                return false;
            }
            if (field.compareAndSet(current, s)) {
                if (current != null) {
                    current.cancel();
                }
                return true;
            }
        }
    }
    
    public static boolean setOnce(final AtomicReference<Subscription> field, final Subscription s) {
        Objects.requireNonNull(s, "s is null");
        if (!field.compareAndSet(null, s)) {
            s.cancel();
            if (field.get() != SubscriptionHelper.CANCELLED) {
                reportSubscriptionSet();
            }
            return false;
        }
        return true;
    }
    
    public static boolean replace(final AtomicReference<Subscription> field, final Subscription s) {
        while (true) {
            final Subscription current = field.get();
            if (current == SubscriptionHelper.CANCELLED) {
                if (s != null) {
                    s.cancel();
                }
                return false;
            }
            if (field.compareAndSet(current, s)) {
                return true;
            }
        }
    }
    
    public static boolean cancel(final AtomicReference<Subscription> field) {
        Subscription current = field.get();
        if (current != SubscriptionHelper.CANCELLED) {
            current = field.getAndSet(SubscriptionHelper.CANCELLED);
            if (current != SubscriptionHelper.CANCELLED) {
                if (current != null) {
                    current.cancel();
                }
                return true;
            }
        }
        return false;
    }
    
    public static boolean deferredSetOnce(final AtomicReference<Subscription> field, final AtomicLong requested, final Subscription s) {
        if (setOnce(field, s)) {
            final long r = requested.getAndSet(0L);
            if (r != 0L) {
                s.request(r);
            }
            return true;
        }
        return false;
    }
    
    public static void deferredRequest(final AtomicReference<Subscription> field, final AtomicLong requested, final long n) {
        Subscription s = field.get();
        if (s != null) {
            s.request(n);
        }
        else if (validate(n)) {
            BackpressureHelper.add(requested, n);
            s = field.get();
            if (s != null) {
                final long r = requested.getAndSet(0L);
                if (r != 0L) {
                    s.request(r);
                }
            }
        }
    }
    
    public static boolean setOnce(final AtomicReference<Subscription> field, final Subscription s, final long request) {
        if (setOnce(field, s)) {
            s.request(request);
            return true;
        }
        return false;
    }
}
