// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import java.lang.reflect.Proxy;
import java.lang.reflect.InvocationHandler;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import java.util.Set;
import java.lang.reflect.Type;
import java.lang.reflect.Constructor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Maps;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableMap;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import java.util.Iterator;
import java.lang.invoke.MethodHandles;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.ErrorsException;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;
import ru.elementcraft.commons.__libraries__.com.google.inject.ConfigurationException;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Annotations;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Errors;
import java.lang.reflect.Method;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.HasDependencies;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;

@Deprecated
public class FactoryProvider<F> implements Provider<F>, HasDependencies
{
    private Injector injector;
    private final TypeLiteral<F> factoryType;
    private final TypeLiteral<?> implementationType;
    private final Map<Method, AssistedConstructor<?>> factoryMethodToConstructor;
    
    public static <F> Provider<F> newFactory(final Class<F> factoryType, final Class<?> implementationType) {
        return newFactory((TypeLiteral<F>)TypeLiteral.get((Class<F>)factoryType), TypeLiteral.get(implementationType));
    }
    
    public static <F> Provider<F> newFactory(final TypeLiteral<F> factoryType, final TypeLiteral<?> implementationType) {
        final Map<Method, AssistedConstructor<?>> factoryMethodToConstructor = createMethodMapping(factoryType, implementationType);
        if (!factoryMethodToConstructor.isEmpty()) {
            return new FactoryProvider<F>(factoryType, implementationType, factoryMethodToConstructor);
        }
        final BindingCollector collector = new BindingCollector();
        final Errors errors = new Errors();
        final Key<?> implementationKey = Key.get(implementationType);
        try {
            for (final Method method : factoryType.getRawType().getMethods()) {
                final Key<?> returnType = Annotations.getKey(factoryType.getReturnType(method), method, method.getAnnotations(), errors);
                if (!implementationKey.equals(returnType)) {
                    collector.addBinding(returnType, implementationType);
                }
            }
        }
        catch (final ErrorsException e) {
            throw new ConfigurationException(e.getErrors().getMessages());
        }
        return new FactoryProvider2<F>(Key.get(factoryType), collector, null);
    }
    
    private FactoryProvider(final TypeLiteral<F> factoryType, final TypeLiteral<?> implementationType, final Map<Method, AssistedConstructor<?>> factoryMethodToConstructor) {
        this.factoryType = factoryType;
        this.implementationType = implementationType;
        this.factoryMethodToConstructor = factoryMethodToConstructor;
        this.checkDeclaredExceptionsMatch();
    }
    
    @Inject
    void setInjectorAndCheckUnboundParametersAreInjectable(final Injector injector) {
        this.injector = injector;
        for (final AssistedConstructor<?> c : this.factoryMethodToConstructor.values()) {
            for (final Parameter p : c.getAllParameters()) {
                if (!p.isProvidedByFactory() && !this.paramCanBeInjected(p, injector)) {
                    throw newConfigurationException("Parameter of type '%s' is not injectable or annotated with @Assisted for Constructor '%s'", p, c);
                }
            }
        }
    }
    
    private void checkDeclaredExceptionsMatch() {
        for (final Map.Entry<Method, AssistedConstructor<?>> entry : this.factoryMethodToConstructor.entrySet()) {
            for (final Class<?> constructorException : entry.getValue().getDeclaredExceptions()) {
                if (!this.isConstructorExceptionCompatibleWithFactoryExeception(constructorException, entry.getKey().getExceptionTypes())) {
                    throw newConfigurationException("Constructor %s declares an exception, but no compatible exception is thrown by the factory method %s", entry.getValue(), entry.getKey());
                }
            }
        }
    }
    
    private boolean isConstructorExceptionCompatibleWithFactoryExeception(final Class<?> constructorException, final Class<?>[] factoryExceptions) {
        for (final Class<?> factoryException : factoryExceptions) {
            if (factoryException.isAssignableFrom(constructorException)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean paramCanBeInjected(final Parameter parameter, final Injector injector) {
        return parameter.isBound(injector);
    }
    
    private static Map<Method, AssistedConstructor<?>> createMethodMapping(final TypeLiteral<?> factoryType, final TypeLiteral<?> implementationType) {
        final List<AssistedConstructor<?>> constructors = (List<AssistedConstructor<?>>)Lists.newArrayList();
        for (final Constructor<?> constructor : implementationType.getRawType().getDeclaredConstructors()) {
            if (constructor.isAnnotationPresent(AssistedInject.class)) {
                final AssistedConstructor<?> assistedConstructor = AssistedConstructor.create(constructor, implementationType.getParameterTypes(constructor));
                constructors.add(assistedConstructor);
            }
        }
        if (constructors.isEmpty()) {
            return (Map<Method, AssistedConstructor<?>>)ImmutableMap.of();
        }
        final Method[] factoryMethods = factoryType.getRawType().getMethods();
        if (constructors.size() != factoryMethods.length) {
            throw newConfigurationException("Constructor mismatch: %s has %s @AssistedInject constructors, factory %s has %s creation methods", implementationType, constructors.size(), factoryType, factoryMethods.length);
        }
        final Map<ParameterListKey, AssistedConstructor<?>> paramsToConstructor = (Map<ParameterListKey, AssistedConstructor<?>>)Maps.newHashMap();
        for (final AssistedConstructor<?> c : constructors) {
            if (paramsToConstructor.containsKey(c.getAssistedParameters())) {
                throw new RuntimeException("Duplicate constructor, " + c);
            }
            paramsToConstructor.put(c.getAssistedParameters(), c);
        }
        final Map<Method, AssistedConstructor<?>> result = (Map<Method, AssistedConstructor<?>>)Maps.newHashMap();
        for (final Method method : factoryMethods) {
            if (!method.getReturnType().isAssignableFrom(implementationType.getRawType())) {
                throw newConfigurationException("Return type of method %s is not assignable from %s", method, implementationType);
            }
            final List<Type> parameterTypes = (List<Type>)Lists.newArrayList();
            for (final TypeLiteral<?> parameterType : factoryType.getParameterTypes(method)) {
                parameterTypes.add(parameterType.getType());
            }
            final ParameterListKey methodParams = new ParameterListKey(parameterTypes);
            if (!paramsToConstructor.containsKey(methodParams)) {
                throw newConfigurationException("%s has no @AssistInject constructor that takes the @Assisted parameters %s in that order. @AssistInject constructors are %s", implementationType, methodParams, paramsToConstructor.values());
            }
            method.getParameterAnnotations();
            for (final Annotation[] array2 : method.getParameterAnnotations()) {
                final Annotation[] parameterAnnotations = array2;
                for (final Annotation parameterAnnotation : array2) {
                    if (parameterAnnotation.annotationType() == Assisted.class) {
                        throw newConfigurationException("Factory method %s has an @Assisted parameter, which is incompatible with the deprecated @AssistedInject annotation. Please replace @AssistedInject with @Inject on the %s constructor.", method, implementationType);
                    }
                }
            }
            final AssistedConstructor<?> matchingConstructor = paramsToConstructor.remove(methodParams);
            result.put(method, matchingConstructor);
        }
        return result;
    }
    
    @Override
    public Set<Dependency<?>> getDependencies() {
        final List<Dependency<?>> dependencies = (List<Dependency<?>>)Lists.newArrayList();
        for (final AssistedConstructor<?> constructor : this.factoryMethodToConstructor.values()) {
            for (final Parameter parameter : constructor.getAllParameters()) {
                if (!parameter.isProvidedByFactory()) {
                    dependencies.add(Dependency.get(parameter.getPrimaryBindingKey()));
                }
            }
        }
        return (Set<Dependency<?>>)ImmutableSet.copyOf((Collection<?>)dependencies);
    }
    
    @Override
    public F get() {
        final InvocationHandler invocationHandler = new InvocationHandler() {
            @Override
            public Object invoke(final Object proxy, final Method method, final Object[] creationArgs) throws Throwable {
                if (!method.getDeclaringClass().equals(Object.class)) {
                    final AssistedConstructor<?> constructor = FactoryProvider.this.factoryMethodToConstructor.get(method);
                    final Object[] constructorArgs = this.gatherArgsForConstructor(constructor, creationArgs);
                    final Object objectToReturn = constructor.newInstance(constructorArgs);
                    FactoryProvider.this.injector.injectMembers(objectToReturn);
                    return objectToReturn;
                }
                if ("equals".equals(method.getName())) {
                    return proxy == creationArgs[0];
                }
                if ("hashCode".equals(method.getName())) {
                    return System.identityHashCode(proxy);
                }
                return method.invoke(this, creationArgs);
            }
            
            public Object[] gatherArgsForConstructor(final AssistedConstructor<?> constructor, final Object[] factoryArgs) {
                final int numParams = constructor.getAllParameters().size();
                int argPosition = 0;
                final Object[] result = new Object[numParams];
                for (int i = 0; i < numParams; ++i) {
                    final Parameter parameter = constructor.getAllParameters().get(i);
                    if (parameter.isProvidedByFactory()) {
                        result[i] = factoryArgs[argPosition];
                        ++argPosition;
                    }
                    else {
                        result[i] = parameter.getValue(FactoryProvider.this.injector);
                    }
                }
                return result;
            }
        };
        final Class<F> factoryRawType = (Class<F>)this.factoryType.getRawType();
        return factoryRawType.cast(Proxy.newProxyInstance(factoryRawType.getClassLoader(), new Class[] { factoryRawType }, invocationHandler));
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.factoryType, this.implementationType);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof FactoryProvider)) {
            return false;
        }
        final FactoryProvider<?> other = (FactoryProvider<?>)obj;
        return this.factoryType.equals(other.factoryType) && this.implementationType.equals(other.implementationType);
    }
    
    private static ConfigurationException newConfigurationException(final String format, final Object... args) {
        return new ConfigurationException(ImmutableSet.of(new Message(Errors.format(format, args))));
    }
}
