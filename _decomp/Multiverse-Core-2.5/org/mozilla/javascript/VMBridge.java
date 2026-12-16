// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.util.Iterator;
import java.lang.reflect.Member;

public abstract class VMBridge
{
    static final VMBridge instance;
    
    static {
        instance = makeInstance();
    }
    
    private static VMBridge makeInstance() {
        final String[] classNames = { "org.mozilla.javascript.VMBridge_custom", "org.mozilla.javascript.jdk15.VMBridge_jdk15", "org.mozilla.javascript.jdk13.VMBridge_jdk13", "org.mozilla.javascript.jdk11.VMBridge_jdk11" };
        for (int i = 0; i != classNames.length; ++i) {
            final String className = classNames[i];
            final Class<?> cl = Kit.classOrNull(className);
            if (cl != null) {
                final VMBridge bridge = (VMBridge)Kit.newInstanceOrNull(cl);
                if (bridge != null) {
                    return bridge;
                }
            }
        }
        throw new IllegalStateException("Failed to create VMBridge instance");
    }
    
    protected abstract Object getThreadContextHelper();
    
    protected abstract Context getContext(final Object p0);
    
    protected abstract void setContext(final Object p0, final Context p1);
    
    protected abstract ClassLoader getCurrentThreadClassLoader();
    
    protected abstract boolean tryToMakeAccessible(final Object p0);
    
    protected Object getInterfaceProxyHelper(final ContextFactory cf, final Class<?>[] interfaces) {
        throw Context.reportRuntimeError("VMBridge.getInterfaceProxyHelper is not supported");
    }
    
    protected Object newInterfaceProxy(final Object proxyHelper, final ContextFactory cf, final InterfaceAdapter adapter, final Object target, final Scriptable topScope) {
        throw Context.reportRuntimeError("VMBridge.newInterfaceProxy is not supported");
    }
    
    protected abstract boolean isVarArgs(final Member p0);
    
    public Iterator<?> getJavaIterator(final Context cx, final Scriptable scope, final Object obj) {
        if (obj instanceof Wrapper) {
            final Object unwrapped = ((Wrapper)obj).unwrap();
            Iterator<?> iterator = null;
            if (unwrapped instanceof Iterator) {
                iterator = (Iterator)unwrapped;
            }
            return iterator;
        }
        return null;
    }
}
