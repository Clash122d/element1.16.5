// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.event;

import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.exception.ExceptionUtils;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableConsumer;
import java.util.Iterator;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ArrayUtils;
import java.lang.reflect.Proxy;
import java.lang.reflect.InvocationHandler;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.Validate;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;
import java.io.Serializable;

public class EventListenerSupport<L> implements Serializable
{
    private static final long serialVersionUID = 3593265990380473632L;
    private List<L> listeners;
    private transient L proxy;
    private transient L[] prototypeArray;
    
    public static <T> EventListenerSupport<T> create(final Class<T> listenerInterface) {
        return new EventListenerSupport<T>(listenerInterface);
    }
    
    private EventListenerSupport() {
        this.listeners = new CopyOnWriteArrayList<L>();
    }
    
    public EventListenerSupport(final Class<L> listenerInterface) {
        this(listenerInterface, Thread.currentThread().getContextClassLoader());
    }
    
    public EventListenerSupport(final Class<L> listenerInterface, final ClassLoader classLoader) {
        this();
        Objects.requireNonNull(listenerInterface, "listenerInterface");
        Objects.requireNonNull(classLoader, "classLoader");
        Validate.isTrue(listenerInterface.isInterface(), "Class %s is not an interface", listenerInterface.getName());
        this.initializeTransientFields(listenerInterface, classLoader);
    }
    
    public void addListener(final L listener) {
        this.addListener(listener, true);
    }
    
    public void addListener(final L listener, final boolean allowDuplicate) {
        Objects.requireNonNull(listener, "listener");
        if (allowDuplicate || !this.listeners.contains(listener)) {
            this.listeners.add(listener);
        }
    }
    
    protected InvocationHandler createInvocationHandler() {
        return new ProxyInvocationHandler();
    }
    
    private void createProxy(final Class<L> listenerInterface, final ClassLoader classLoader) {
        this.proxy = listenerInterface.cast(Proxy.newProxyInstance(classLoader, new Class[] { listenerInterface }, this.createInvocationHandler()));
    }
    
    public L fire() {
        return this.proxy;
    }
    
    int getListenerCount() {
        return this.listeners.size();
    }
    
    public L[] getListeners() {
        return this.listeners.toArray(this.prototypeArray);
    }
    
    private void initializeTransientFields(final Class<L> listenerInterface, final ClassLoader classLoader) {
        this.prototypeArray = ArrayUtils.newInstance(listenerInterface, 0);
        this.createProxy(listenerInterface, classLoader);
    }
    
    private void readObject(final ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        final L[] srcListeners = (L[])objectInputStream.readObject();
        this.listeners = new CopyOnWriteArrayList<L>(srcListeners);
        final Class<L> listenerInterface = ArrayUtils.getComponentType(srcListeners);
        this.initializeTransientFields(listenerInterface, Thread.currentThread().getContextClassLoader());
    }
    
    public void removeListener(final L listener) {
        Objects.requireNonNull(listener, "listener");
        this.listeners.remove(listener);
    }
    
    private void writeObject(final ObjectOutputStream objectOutputStream) throws IOException {
        final ArrayList<L> serializableListeners = new ArrayList<L>();
        ObjectOutputStream testObjectOutputStream = new ObjectOutputStream(new ByteArrayOutputStream());
        for (final L listener : this.listeners) {
            try {
                testObjectOutputStream.writeObject(listener);
                serializableListeners.add(listener);
            }
            catch (final IOException exception) {
                testObjectOutputStream = new ObjectOutputStream(new ByteArrayOutputStream());
            }
        }
        objectOutputStream.writeObject(serializableListeners.toArray(this.prototypeArray));
    }
    
    protected class ProxyInvocationHandler implements InvocationHandler
    {
        private final FailableConsumer<Throwable, IllegalAccessException> handler;
        
        public ProxyInvocationHandler(final EventListenerSupport this$0) {
            this(ExceptionUtils::rethrow);
        }
        
        public ProxyInvocationHandler(final FailableConsumer<Throwable, IllegalAccessException> handler) {
            this.handler = Objects.requireNonNull(handler);
        }
        
        protected void handle(final Throwable t) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.handler.accept(t);
        }
        
        @Override
        public Object invoke(final Object unusedProxy, final Method method, final Object[] args) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            for (final L listener : EventListenerSupport.this.listeners) {
                try {
                    method.invoke(listener, args);
                }
                catch (final Throwable t) {
                    this.handle(t);
                }
            }
            return null;
        }
    }
}
