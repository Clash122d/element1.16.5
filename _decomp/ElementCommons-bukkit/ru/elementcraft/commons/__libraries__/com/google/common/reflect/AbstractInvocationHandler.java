// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.reflect;

import java.util.Arrays;
import java.lang.reflect.Proxy;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationHandler;

@ElementTypesAreNonnullByDefault
public abstract class AbstractInvocationHandler implements InvocationHandler
{
    private static final Object[] NO_ARGS;
    
    @CheckForNull
    @Override
    public final Object invoke(final Object proxy, final Method method, @CheckForNull Object[] args) throws Throwable {
        if (args == null) {
            args = AbstractInvocationHandler.NO_ARGS;
        }
        if (args.length == 0 && method.getName().equals("hashCode")) {
            return this.hashCode();
        }
        if (args.length == 1 && method.getName().equals("equals") && method.getParameterTypes()[0] == Object.class) {
            final Object arg = args[0];
            if (arg == null) {
                return false;
            }
            if (proxy == arg) {
                return true;
            }
            return isProxyOfSameInterfaces(arg, proxy.getClass()) && this.equals(Proxy.getInvocationHandler(arg));
        }
        else {
            if (args.length == 0 && method.getName().equals("toString")) {
                return this.toString();
            }
            return this.handleInvocation(proxy, method, args);
        }
    }
    
    @CheckForNull
    protected abstract Object handleInvocation(final Object proxy, final Method method, final Object[] args) throws Throwable;
    
    @Override
    public boolean equals(@CheckForNull final Object obj) {
        return super.equals(obj);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode();
    }
    
    @Override
    public String toString() {
        return super.toString();
    }
    
    private static boolean isProxyOfSameInterfaces(final Object arg, final Class<?> proxyClass) {
        return proxyClass.isInstance(arg) || (Proxy.isProxyClass(arg.getClass()) && Arrays.equals(arg.getClass().getInterfaces(), proxyClass.getInterfaces()));
    }
    
    static {
        NO_ARGS = new Object[0];
    }
}
