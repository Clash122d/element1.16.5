// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import java.util.Objects;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;

public enum NotificationLite
{
    COMPLETE;
    
    public static <T> Object next(final T value) {
        return value;
    }
    
    public static Object complete() {
        return NotificationLite.COMPLETE;
    }
    
    public static Object error(final Throwable e) {
        return new ErrorNotification(e);
    }
    
    public static Object subscription(final Subscription s) {
        return new SubscriptionNotification(s);
    }
    
    public static Object disposable(final Disposable d) {
        return new DisposableNotification(d);
    }
    
    public static boolean isComplete(final Object o) {
        return o == NotificationLite.COMPLETE;
    }
    
    public static boolean isError(final Object o) {
        return o instanceof ErrorNotification;
    }
    
    public static boolean isSubscription(final Object o) {
        return o instanceof SubscriptionNotification;
    }
    
    public static boolean isDisposable(final Object o) {
        return o instanceof DisposableNotification;
    }
    
    public static <T> T getValue(final Object o) {
        return (T)o;
    }
    
    public static Throwable getError(final Object o) {
        return ((ErrorNotification)o).e;
    }
    
    public static Subscription getSubscription(final Object o) {
        return ((SubscriptionNotification)o).upstream;
    }
    
    public static Disposable getDisposable(final Object o) {
        return ((DisposableNotification)o).upstream;
    }
    
    public static <T> boolean accept(final Object o, final Subscriber<? super T> s) {
        if (o == NotificationLite.COMPLETE) {
            s.onComplete();
            return true;
        }
        if (o instanceof ErrorNotification) {
            s.onError(((ErrorNotification)o).e);
            return true;
        }
        s.onNext((Object)o);
        return false;
    }
    
    public static <T> boolean accept(final Object o, final Observer<? super T> observer) {
        if (o == NotificationLite.COMPLETE) {
            observer.onComplete();
            return true;
        }
        if (o instanceof ErrorNotification) {
            observer.onError(((ErrorNotification)o).e);
            return true;
        }
        observer.onNext((Object)o);
        return false;
    }
    
    public static <T> boolean acceptFull(final Object o, final Subscriber<? super T> s) {
        if (o == NotificationLite.COMPLETE) {
            s.onComplete();
            return true;
        }
        if (o instanceof ErrorNotification) {
            s.onError(((ErrorNotification)o).e);
            return true;
        }
        if (o instanceof SubscriptionNotification) {
            s.onSubscribe(((SubscriptionNotification)o).upstream);
            return false;
        }
        s.onNext((Object)o);
        return false;
    }
    
    public static <T> boolean acceptFull(final Object o, final Observer<? super T> observer) {
        if (o == NotificationLite.COMPLETE) {
            observer.onComplete();
            return true;
        }
        if (o instanceof ErrorNotification) {
            observer.onError(((ErrorNotification)o).e);
            return true;
        }
        if (o instanceof DisposableNotification) {
            observer.onSubscribe(((DisposableNotification)o).upstream);
            return false;
        }
        observer.onNext((Object)o);
        return false;
    }
    
    @Override
    public String toString() {
        return "NotificationLite.Complete";
    }
    
    static final class ErrorNotification implements Serializable
    {
        private static final long serialVersionUID = -8759979445933046293L;
        final Throwable e;
        
        ErrorNotification(final Throwable e) {
            this.e = e;
        }
        
        @Override
        public String toString() {
            return "NotificationLite.Error[" + this.e + "]";
        }
        
        @Override
        public int hashCode() {
            return this.e.hashCode();
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj instanceof ErrorNotification) {
                final ErrorNotification n = (ErrorNotification)obj;
                return Objects.equals(this.e, n.e);
            }
            return false;
        }
    }
    
    static final class SubscriptionNotification implements Serializable
    {
        private static final long serialVersionUID = -1322257508628817540L;
        final Subscription upstream;
        
        SubscriptionNotification(final Subscription s) {
            this.upstream = s;
        }
        
        @Override
        public String toString() {
            return "NotificationLite.Subscription[" + this.upstream + "]";
        }
    }
    
    static final class DisposableNotification implements Serializable
    {
        private static final long serialVersionUID = -7482590109178395495L;
        final Disposable upstream;
        
        DisposableNotification(final Disposable d) {
            this.upstream = d;
        }
        
        @Override
        public String toString() {
            return "NotificationLite.Disposable[" + this.upstream + "]";
        }
    }
}
