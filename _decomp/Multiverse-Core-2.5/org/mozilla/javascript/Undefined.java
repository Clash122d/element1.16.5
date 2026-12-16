// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.lang.reflect.Proxy;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationHandler;
import java.io.Serializable;

public class Undefined implements Serializable
{
    static final long serialVersionUID = 9195680630202616767L;
    public static final Object instance;
    public static final Scriptable SCRIPTABLE_UNDEFINED;
    
    static {
        instance = new Undefined();
        SCRIPTABLE_UNDEFINED = (Scriptable)Proxy.newProxyInstance(Undefined.class.getClassLoader(), new Class[] { Scriptable.class }, new InvocationHandler() {
            @Override
            public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
                if (method.getName().equals("toString")) {
                    return "undefined";
                }
                if (!method.getName().equals("equals")) {
                    throw new UnsupportedOperationException("undefined doesn't support " + method.getName());
                }
                if (args.length > 0 && Undefined.isUndefined(args[0])) {
                    return true;
                }
                return false;
            }
        });
    }
    
    private Undefined() {
    }
    
    public Object readResolve() {
        return Undefined.instance;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return isUndefined(obj) || super.equals(obj);
    }
    
    public static boolean isUndefined(final Object obj) {
        return Undefined.instance == obj || Undefined.SCRIPTABLE_UNDEFINED == obj;
    }
}
