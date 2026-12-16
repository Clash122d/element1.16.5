// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.lang.reflect.Method;

public class InterfaceAdapter
{
    private final Object proxyHelper;
    
    static Object create(final Context cx, final Class<?> cl, final ScriptableObject object) {
        if (!cl.isInterface()) {
            throw new IllegalArgumentException();
        }
        final Scriptable topScope = ScriptRuntime.getTopCallScope(cx);
        final ClassCache cache = ClassCache.get(topScope);
        InterfaceAdapter adapter = (InterfaceAdapter)cache.getInterfaceAdapter(cl);
        final ContextFactory cf = cx.getFactory();
        if (adapter == null) {
            final Method[] methods = cl.getMethods();
            if (object instanceof Callable) {
                final int length = methods.length;
                if (length == 0) {
                    throw Context.reportRuntimeError1("msg.no.empty.interface.conversion", cl.getName());
                }
                if (length > 1) {
                    final String methodName = methods[0].getName();
                    for (int i = 1; i < length; ++i) {
                        if (!methodName.equals(methods[i].getName())) {
                            throw Context.reportRuntimeError1("msg.no.function.interface.conversion", cl.getName());
                        }
                    }
                }
            }
            adapter = new InterfaceAdapter(cf, cl);
            cache.cacheInterfaceAdapter(cl, adapter);
        }
        return VMBridge.instance.newInterfaceProxy(adapter.proxyHelper, cf, adapter, object, topScope);
    }
    
    private InterfaceAdapter(final ContextFactory cf, final Class<?> cl) {
        this.proxyHelper = VMBridge.instance.getInterfaceProxyHelper(cf, new Class[] { cl });
    }
    
    public Object invoke(final ContextFactory cf, final Object target, final Scriptable topScope, final Object thisObject, final Method method, final Object[] args) {
        final ContextAction action = new ContextAction() {
            @Override
            public Object run(final Context cx) {
                return InterfaceAdapter.this.invokeImpl(cx, target, topScope, thisObject, method, args);
            }
        };
        return cf.call(action);
    }
    
    Object invokeImpl(final Context cx, final Object target, final Scriptable topScope, final Object thisObject, final Method method, Object[] args) {
        Callable function;
        if (target instanceof Callable) {
            function = (Callable)target;
        }
        else {
            final Scriptable s = (Scriptable)target;
            final String methodName = method.getName();
            final Object value = ScriptableObject.getProperty(s, methodName);
            if (value == ScriptableObject.NOT_FOUND) {
                Context.reportWarning(ScriptRuntime.getMessage1("msg.undefined.function.interface", methodName));
                final Class<?> resultType = method.getReturnType();
                if (resultType == Void.TYPE) {
                    return null;
                }
                return Context.jsToJava(null, resultType);
            }
            else {
                if (!(value instanceof Callable)) {
                    throw Context.reportRuntimeError1("msg.not.function.interface", methodName);
                }
                function = (Callable)value;
            }
        }
        final WrapFactory wf = cx.getWrapFactory();
        if (args == null) {
            args = ScriptRuntime.emptyArgs;
        }
        else {
            for (int i = 0, N = args.length; i != N; ++i) {
                final Object arg = args[i];
                if (!(arg instanceof String) && !(arg instanceof Number) && !(arg instanceof Boolean)) {
                    args[i] = wf.wrap(cx, topScope, arg, null);
                }
            }
        }
        final Scriptable thisObj = wf.wrapAsJavaObject(cx, topScope, thisObject, null);
        Object result = function.call(cx, topScope, thisObj, args);
        final Class<?> javaResultType = method.getReturnType();
        if (javaResultType == Void.TYPE) {
            result = null;
        }
        else {
            result = Context.jsToJava(result, javaResultType);
        }
        return result;
    }
}
