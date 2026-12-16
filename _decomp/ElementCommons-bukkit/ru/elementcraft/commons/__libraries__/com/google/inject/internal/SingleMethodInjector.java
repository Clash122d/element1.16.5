// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.lang.reflect.Modifier;
import java.lang.reflect.InvocationTargetException;
import java.util.function.BiFunction;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;

final class SingleMethodInjector implements SingleMemberInjector
{
    private final InjectorImpl.MethodInvoker methodInvoker;
    private final SingleParameterInjector<?>[] parameterInjectors;
    private final InjectionPoint injectionPoint;
    
    SingleMethodInjector(final InjectorImpl injector, final InjectionPoint injectionPoint, final Errors errors) throws ErrorsException {
        this.injectionPoint = injectionPoint;
        final Method method = (Method)injectionPoint.getMember();
        this.methodInvoker = this.createMethodInvoker(method);
        this.parameterInjectors = injector.getParametersInjectors(injectionPoint.getDependencies(), errors);
    }
    
    private InjectorImpl.MethodInvoker createMethodInvoker(final Method method) {
        if (InternalFlags.isBytecodeGenEnabled()) {
            try {
                final BiFunction<Object, Object[], Object> fastMethod = BytecodeGen.fastMethod(method);
                if (fastMethod != null) {
                    return new InjectorImpl.MethodInvoker(this) {
                        @Override
                        public Object invoke(final Object target, final Object... parameters) throws InvocationTargetException {
                            try {
                                return fastMethod.apply(target, parameters);
                            }
                            catch (final Throwable e) {
                                throw new InvocationTargetException(e);
                            }
                        }
                    };
                }
            }
            catch (final Exception | LinkageError exception | LinkageError) {}
        }
        final int modifiers = method.getModifiers();
        if (!Modifier.isPublic(modifiers) || !Modifier.isPublic(method.getDeclaringClass().getModifiers())) {
            method.setAccessible(true);
        }
        return new InjectorImpl.MethodInvoker(this) {
            @Override
            public Object invoke(final Object target, final Object... parameters) throws IllegalAccessException, InvocationTargetException {
                return method.invoke(target, parameters);
            }
        };
    }
    
    @Override
    public InjectionPoint getInjectionPoint() {
        return this.injectionPoint;
    }
    
    @Override
    public void inject(final InternalContext context, final Object o) throws InternalProvisionException {
        final Object[] parameters = SingleParameterInjector.getAll(context, this.parameterInjectors);
        try {
            this.methodInvoker.invoke(o, parameters);
        }
        catch (final IllegalAccessException e) {
            throw new AssertionError((Object)e);
        }
        catch (final InvocationTargetException userException) {
            final Throwable cause = (userException.getCause() != null) ? userException.getCause() : userException;
            throw InternalProvisionException.errorInjectingMethod(cause).addSource(this.injectionPoint);
        }
    }
}
