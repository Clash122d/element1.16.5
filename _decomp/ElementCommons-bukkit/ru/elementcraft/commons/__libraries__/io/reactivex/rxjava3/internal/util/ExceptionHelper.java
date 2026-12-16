// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import java.util.concurrent.TimeUnit;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

public final class ExceptionHelper
{
    public static final Throwable TERMINATED;
    
    private ExceptionHelper() {
        throw new IllegalStateException("No instances!");
    }
    
    public static RuntimeException wrapOrThrow(final Throwable error) {
        if (error instanceof Error) {
            throw (Error)error;
        }
        if (error instanceof RuntimeException) {
            return (RuntimeException)error;
        }
        return new RuntimeException(error);
    }
    
    public static boolean addThrowable(final AtomicReference<Throwable> field, final Throwable exception) {
        while (true) {
            final Throwable current = field.get();
            if (current == ExceptionHelper.TERMINATED) {
                return false;
            }
            Throwable update;
            if (current == null) {
                update = exception;
            }
            else {
                update = new CompositeException(new Throwable[] { current, exception });
            }
            if (field.compareAndSet(current, update)) {
                return true;
            }
        }
    }
    
    public static Throwable terminate(final AtomicReference<Throwable> field) {
        Throwable current = field.get();
        if (current != ExceptionHelper.TERMINATED) {
            current = field.getAndSet(ExceptionHelper.TERMINATED);
        }
        return current;
    }
    
    public static List<Throwable> flatten(final Throwable t) {
        final List<Throwable> list = new ArrayList<Throwable>();
        final ArrayDeque<Throwable> deque = new ArrayDeque<Throwable>();
        deque.offer(t);
        while (!deque.isEmpty()) {
            final Throwable e = deque.removeFirst();
            if (e instanceof CompositeException) {
                final CompositeException ce = (CompositeException)e;
                final List<Throwable> exceptions = ce.getExceptions();
                for (int i = exceptions.size() - 1; i >= 0; --i) {
                    deque.offerFirst(exceptions.get(i));
                }
            }
            else {
                list.add(e);
            }
        }
        return list;
    }
    
    public static <E extends Throwable> Exception throwIfThrowable(final Throwable e) throws E, Throwable {
        if (e instanceof Exception) {
            return (Exception)e;
        }
        throw e;
    }
    
    public static String timeoutMessage(final long timeout, final TimeUnit unit) {
        return "The source did not signal an event for " + timeout + " " + unit.toString().toLowerCase() + " and has been terminated.";
    }
    
    public static String nullWarning(final String prefix) {
        return prefix + " Null values are generally not allowed in 3.x operators and sources.";
    }
    
    public static NullPointerException createNullPointerException(final String prefix) {
        return new NullPointerException(nullWarning(prefix));
    }
    
    public static <T> T nullCheck(final T value, final String prefix) {
        if (value == null) {
            throw createNullPointerException(prefix);
        }
        return value;
    }
    
    static {
        TERMINATED = new Termination();
    }
    
    static final class Termination extends Throwable
    {
        private static final long serialVersionUID = -4649703670690200604L;
        
        Termination() {
            super("No further exceptions");
        }
        
        @Override
        public Throwable fillInStackTrace() {
            return this;
        }
    }
}
