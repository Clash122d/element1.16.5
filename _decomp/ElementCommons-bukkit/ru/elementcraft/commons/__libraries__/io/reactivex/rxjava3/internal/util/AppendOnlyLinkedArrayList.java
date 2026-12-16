// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;

public class AppendOnlyLinkedArrayList<T>
{
    final int capacity;
    final Object[] head;
    Object[] tail;
    int offset;
    
    public AppendOnlyLinkedArrayList(final int capacity) {
        this.capacity = capacity;
        this.head = new Object[capacity + 1];
        this.tail = this.head;
    }
    
    public void add(final T value) {
        final int c = this.capacity;
        int o = this.offset;
        if (o == c) {
            final Object[] next = new Object[c + 1];
            this.tail[c] = next;
            this.tail = next;
            o = 0;
        }
        this.tail[o] = value;
        this.offset = o + 1;
    }
    
    public void setFirst(final T value) {
        this.head[0] = value;
    }
    
    public void forEachWhile(final NonThrowingPredicate<? super T> consumer) {
        Object[] a = this.head;
        for (int c = this.capacity; a != null; a = (Object[])a[c]) {
            for (final Object o : a) {
                if (o == null) {
                    break;
                }
                if (consumer.test((Object)o)) {
                    return;
                }
            }
        }
    }
    
    public <U> boolean accept(final Subscriber<? super U> subscriber) {
        Object[] a = this.head;
        for (int c = this.capacity; a != null; a = (Object[])a[c]) {
            for (final Object o : a) {
                if (o == null) {
                    break;
                }
                if (NotificationLite.acceptFull(o, (Subscriber<? super Object>)subscriber)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public <U> boolean accept(final Observer<? super U> observer) {
        Object[] a = this.head;
        for (int c = this.capacity; a != null; a = (Object[])a[c]) {
            for (final Object o : a) {
                if (o == null) {
                    break;
                }
                if (NotificationLite.acceptFull(o, (Observer<? super Object>)observer)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public <S> void forEachWhile(final S state, final BiPredicate<? super S, ? super T> consumer) throws Throwable {
        Object[] a = this.head;
        final int c = this.capacity;
        while (true) {
            for (final Object o : a) {
                if (o == null) {
                    return;
                }
                if (consumer.test((Object)state, (Object)o)) {
                    return;
                }
            }
            a = (Object[])a[c];
        }
    }
    
    public interface NonThrowingPredicate<T> extends Predicate<T>
    {
        boolean test(final T t);
    }
}
