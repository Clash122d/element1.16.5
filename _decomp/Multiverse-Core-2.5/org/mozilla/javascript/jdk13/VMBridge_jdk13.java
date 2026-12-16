// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.jdk13;

import java.lang.reflect.Member;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.InterfaceAdapter;
import java.lang.reflect.Constructor;
import org.mozilla.javascript.Kit;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.mozilla.javascript.ContextFactory;
import java.lang.reflect.AccessibleObject;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.VMBridge;

public class VMBridge_jdk13 extends VMBridge
{
    private ThreadLocal<Object[]> contextLocal;
    
    public VMBridge_jdk13() {
        this.contextLocal = new ThreadLocal<Object[]>();
    }
    
    @Override
    protected Object getThreadContextHelper() {
        Object[] storage = this.contextLocal.get();
        if (storage == null) {
            storage = new Object[] { null };
            this.contextLocal.set(storage);
        }
        return storage;
    }
    
    @Override
    protected Context getContext(final Object contextHelper) {
        final Object[] storage = (Object[])contextHelper;
        return (Context)storage[0];
    }
    
    @Override
    protected void setContext(final Object contextHelper, final Context cx) {
        final Object[] storage = (Object[])contextHelper;
        storage[0] = cx;
    }
    
    @Override
    protected ClassLoader getCurrentThreadClassLoader() {
        return Thread.currentThread().getContextClassLoader();
    }
    
    @Override
    protected boolean tryToMakeAccessible(final Object accessibleObject) {
        if (!(accessibleObject instanceof AccessibleObject)) {
            return false;
        }
        final AccessibleObject accessible = (AccessibleObject)accessibleObject;
        if (accessible.isAccessible()) {
            return true;
        }
        try {
            accessible.setAccessible(true);
        }
        catch (final Exception ex) {}
        return accessible.isAccessible();
    }
    
    @Override
    protected Object getInterfaceProxyHelper(final ContextFactory cf, final Class<?>[] interfaces) {
        final ClassLoader loader = interfaces[0].getClassLoader();
        final Class<?> cl = Proxy.getProxyClass(loader, interfaces);
        Constructor<?> c;
        try {
            c = cl.getConstructor(InvocationHandler.class);
        }
        catch (final NoSuchMethodException ex) {
            throw Kit.initCause(new IllegalStateException(), ex);
        }
        return c;
    }
    
    @Override
    protected Object newInterfaceProxy(final Object proxyHelper, final ContextFactory cf, final InterfaceAdapter adapter, final Object target, final Scriptable topScope) {
        final Constructor<?> c = (Constructor<?>)proxyHelper;
        final InvocationHandler handler = new InvocationHandler() {
            @Override
            public Object invoke(final Object proxy, final Method method, final Object[] args) {
                if (method.getDeclaringClass() == Object.class) {
                    final String methodName = method.getName();
                    if (methodName.equals("equals")) {
                        final Object other = args[0];
                        return proxy == other;
                    }
                    if (methodName.equals("hashCode")) {
                        return target.hashCode();
                    }
                    if (methodName.equals("toString")) {
                        return "Proxy[" + target.toString() + "]";
                    }
                }
                return adapter.invoke(cf, target, topScope, proxy, method, args);
            }
        };
        Object proxy;
        try {
            proxy = c.newInstance(handler);
        }
        catch (final InvocationTargetException ex) {
            throw Context.throwAsScriptRuntimeEx(ex);
        }
        catch (final IllegalAccessException ex2) {
            throw Kit.initCause(new IllegalStateException(), ex2);
        }
        catch (final InstantiationException ex3) {
            throw Kit.initCause(new IllegalStateException(), ex3);
        }
        return proxy;
    }
    
    @Override
    protected boolean isVarArgs(final Member member) {
        return false;
    }
}
