// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Queue;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class QueueFactory
{
    private static final QueueFactory INSTANCE;
    private final Dispatcher dispatcher;
    private static final boolean ACCESS_CONTROLLER;
    
    private QueueFactory() {
        this.dispatcher = doPrivileged((PrivilegedAction<Dispatcher>)JavaDispatcher.of((Class<T>)Dispatcher.class));
    }
    
    public static <T> Queue<T> make() {
        final Queue<T> queue = QueueFactory.INSTANCE.dispatcher.arrayDeque();
        return (queue == null) ? new LinkedList<T>() : queue;
    }
    
    public static <T> Queue<T> make(final Collection<? extends T> elements) {
        final Queue<T> queue = QueueFactory.INSTANCE.dispatcher.arrayDeque(elements);
        return (queue == null) ? new LinkedList<T>(elements) : queue;
    }
    
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action) {
        if (QueueFactory.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action);
        }
        return action.run();
    }
    
    static {
        try {
            Class.forName("java.security.AccessController", false, null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
        }
        catch (final ClassNotFoundException ex) {
            ACCESS_CONTROLLER = false;
        }
        catch (final SecurityException ex2) {
            ACCESS_CONTROLLER = true;
        }
        INSTANCE = new QueueFactory();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.dispatcher.equals(((QueueFactory)o).dispatcher));
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.dispatcher.hashCode();
    }
    
    @JavaDispatcher.Defaults
    @JavaDispatcher.Proxied("java.util.ArrayDeque")
    protected interface Dispatcher
    {
        @MaybeNull
        @JavaDispatcher.IsConstructor
        @JavaDispatcher.Proxied("arrayDeque")
         <T> Queue<T> arrayDeque();
        
        @MaybeNull
        @JavaDispatcher.IsConstructor
        @JavaDispatcher.Proxied("arrayDeque")
         <T> Queue<T> arrayDeque(final Collection<? extends T> p0);
    }
}
