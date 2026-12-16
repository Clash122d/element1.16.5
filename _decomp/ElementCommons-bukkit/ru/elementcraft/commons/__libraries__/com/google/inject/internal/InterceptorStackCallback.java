// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.lang.reflect.AccessibleObject;
import ru.elementcraft.commons.__libraries__.org.aopalliance.intercept.MethodInvocation;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.List;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.aopalliance.intercept.MethodInterceptor;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationHandler;

final class InterceptorStackCallback implements InvocationHandler
{
    private static final String GUICE_INTERNAL_AOP_PACKAGE = "ru.elementcraft.commons.__libraries__.com.google.inject.internal.aop";
    final Method method;
    final MethodInterceptor[] interceptors;
    final BiFunction<Object, Object[], Object> superInvoker;
    
    public InterceptorStackCallback(final Method method, final List<MethodInterceptor> interceptors, final BiFunction<Object, Object[], Object> superInvoker) {
        this.method = method;
        this.interceptors = interceptors.toArray(new MethodInterceptor[interceptors.size()]);
        this.superInvoker = superInvoker;
    }
    
    @Override
    public Object invoke(final Object proxy, final Method unused, final Object[] arguments) throws Throwable {
        return new InterceptedMethodInvocation(proxy, arguments, 0).proceed();
    }
    
    private void pruneStacktrace(final Throwable throwable) {
        for (Throwable t = throwable; t != null; t = t.getCause()) {
            final StackTraceElement[] stackTrace = t.getStackTrace();
            final List<StackTraceElement> pruned = (List<StackTraceElement>)Lists.newArrayList();
            for (final StackTraceElement element : stackTrace) {
                final String className = element.getClassName();
                if (!className.startsWith(InterceptorStackCallback.class.getName()) && !className.startsWith("ru.elementcraft.commons.__libraries__.com.google.inject.internal.aop") && !className.contains("$$EnhancerByGuice$$")) {
                    pruned.add(element);
                }
            }
            t.setStackTrace(pruned.toArray(new StackTraceElement[pruned.size()]));
        }
    }
    
    private class InterceptedMethodInvocation implements MethodInvocation
    {
        final Object proxy;
        final Object[] arguments;
        final int interceptorIndex;
        
        public InterceptedMethodInvocation(final Object proxy, final Object[] arguments, final int interceptorIndex) {
            this.proxy = proxy;
            this.arguments = arguments;
            this.interceptorIndex = interceptorIndex;
        }
        
        @Override
        public Object proceed() throws Throwable {
            try {
                return (this.interceptorIndex == InterceptorStackCallback.this.interceptors.length) ? InterceptorStackCallback.this.superInvoker.apply(this.proxy, this.arguments) : InterceptorStackCallback.this.interceptors[this.interceptorIndex].invoke(new InterceptedMethodInvocation(this.proxy, this.arguments, this.interceptorIndex + 1));
            }
            catch (final Throwable t) {
                InterceptorStackCallback.this.pruneStacktrace(t);
                throw t;
            }
        }
        
        @Override
        public Method getMethod() {
            return InterceptorStackCallback.this.method;
        }
        
        @Override
        public Object[] getArguments() {
            return this.arguments;
        }
        
        @Override
        public Object getThis() {
            return this.proxy;
        }
        
        @Override
        public AccessibleObject getStaticPart() {
            return this.getMethod();
        }
    }
}
