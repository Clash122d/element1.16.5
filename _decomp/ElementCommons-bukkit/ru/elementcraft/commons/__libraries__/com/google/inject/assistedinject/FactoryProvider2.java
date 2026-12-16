// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject;

import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.google.common.base.MoreObjects;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.UniqueAnnotations;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import ru.elementcraft.commons.__libraries__.com.google.inject.ProvisionException;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scopes;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Providers;
import ru.elementcraft.commons.__libraries__.com.google.inject.AbstractModule;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Toolable;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Sets;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.Classes;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Iterables;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderInstanceBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.UnmodifiableIterator;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import java.util.HashSet;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimap;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;
import java.util.logging.Level;
import java.util.Map;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.ErrorsException;
import java.util.List;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import ru.elementcraft.commons.__libraries__.com.google.inject.ConfigurationException;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Annotations;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.HashMultimap;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Errors;
import java.lang.invoke.MethodHandles;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableMap;
import java.util.logging.Logger;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.HasDependencies;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderWithExtensionVisitor;
import java.lang.reflect.InvocationHandler;

final class FactoryProvider2<F> implements InvocationHandler, ProviderWithExtensionVisitor<F>, HasDependencies, AssistedInjectBinding<F>
{
    static final Annotation RETURN_ANNOTATION;
    static final Logger logger;
    private static boolean allowPrivateLookupFallback;
    private static boolean allowMethodHandleWorkaround;
    static final Assisted DEFAULT_ANNOTATION;
    private final ImmutableMap<Method, AssistData> assistDataByMethod;
    private final ImmutableMap<Method, MethodHandle> methodHandleByMethod;
    private Injector injector;
    private final F factory;
    private final Key<F> factoryKey;
    private final BindingCollector collector;
    
    FactoryProvider2(final Key<F> factoryKey, final BindingCollector collector, final MethodHandles.Lookup userLookups) {
        this.factoryKey = factoryKey;
        this.collector = collector;
        final TypeLiteral<F> factoryType = factoryKey.getTypeLiteral();
        final Errors errors = new Errors();
        final Class<F> factoryRawType = (Class<F>)factoryType.getRawType();
        try {
            if (!factoryRawType.isInterface()) {
                throw errors.addMessage("%s must be an interface.", factoryRawType).toException();
            }
            final Multimap<String, Method> defaultMethods = (Multimap<String, Method>)HashMultimap.create();
            final Multimap<String, Method> otherMethods = (Multimap<String, Method>)HashMultimap.create();
            final ImmutableMap.Builder<Method, AssistData> assistDataBuilder = ImmutableMap.builder();
            for (final Method method : factoryRawType.getMethods()) {
                Label_0670: {
                    if (!Modifier.isStatic(method.getModifiers())) {
                        if (isDefault(method) && (method.isBridge() || method.isSynthetic())) {
                            this.validateFactoryReturnType(errors, method.getReturnType(), factoryRawType);
                            defaultMethods.put(method.getName(), method);
                        }
                        else {
                            otherMethods.put(method.getName(), method);
                            final TypeLiteral<?> returnTypeLiteral = factoryType.getReturnType(method);
                            Key<?> returnType;
                            try {
                                returnType = Annotations.getKey(returnTypeLiteral, method, method.getAnnotations(), errors);
                            }
                            catch (final ConfigurationException ce) {
                                if (this.isTypeNotSpecified(returnTypeLiteral, ce)) {
                                    throw errors.keyNotFullySpecified(TypeLiteral.get(factoryRawType)).toException();
                                }
                                throw ce;
                            }
                            this.validateFactoryReturnType(errors, returnType.getTypeLiteral().getRawType(), factoryRawType);
                            final List<TypeLiteral<?>> params = factoryType.getParameterTypes(method);
                            final Annotation[][] paramAnnotations = method.getParameterAnnotations();
                            int p = 0;
                            final List<Key<?>> keys = (List<Key<?>>)Lists.newArrayList();
                            for (final TypeLiteral<?> param : params) {
                                final Key<?> paramKey = Annotations.getKey(param, method, paramAnnotations[p++], errors);
                                final Class<?> underlylingType = paramKey.getTypeLiteral().getRawType();
                                if (underlylingType.equals(Provider.class) || underlylingType.equals(ru.elementcraft.commons.__libraries__.jakarta.inject.Provider.class)) {
                                    errors.addMessage("A Provider may not be a type in a factory method of an AssistedInject.\n  Offending instance is parameter [%s] with key [%s] on method [%s]", p, paramKey, method);
                                }
                                keys.add(this.assistKey(method, paramKey, errors));
                            }
                            final ImmutableList<Key<?>> immutableParamList = ImmutableList.copyOf((Collection<? extends Key<?>>)keys);
                            TypeLiteral<?> implementation = collector.getBindings().get(returnType);
                            if (implementation == null) {
                                implementation = returnType.getTypeLiteral();
                            }
                            final Class<? extends Annotation> scope = Annotations.findScopeAnnotation(errors, implementation.getRawType());
                            if (scope != null) {
                                errors.addMessage("Found scope annotation [%s] on implementation class [%s] of AssistedInject factory [%s].\nThis is not allowed, please remove the scope annotation.", scope, implementation.getRawType(), factoryType);
                            }
                            InjectionPoint ctorInjectionPoint;
                            try {
                                ctorInjectionPoint = this.findMatchingConstructorInjectionPoint(method, returnType, implementation, immutableParamList);
                            }
                            catch (final ErrorsException ee) {
                                errors.merge(ee.getErrors());
                                break Label_0670;
                            }
                            final Constructor<?> constructor = (Constructor<?>)ctorInjectionPoint.getMember();
                            List<ThreadLocalProvider> providers = Collections.emptyList();
                            final Set<Dependency<?>> deps = this.getDependencies(ctorInjectionPoint, implementation);
                            boolean optimized = false;
                            if (this.isValidForOptimizedAssistedInject(deps, implementation.getRawType(), factoryType)) {
                                final ImmutableList.Builder<ThreadLocalProvider> providerListBuilder = ImmutableList.builder();
                                for (int i = 0; i < params.size(); ++i) {
                                    providerListBuilder.add(new ThreadLocalProvider());
                                }
                                providers = providerListBuilder.build();
                                optimized = true;
                            }
                            final AssistData data = new AssistData(constructor, returnType, immutableParamList, implementation, method, this.removeAssistedDeps(deps), optimized, providers);
                            assistDataBuilder.put(method, data);
                        }
                    }
                }
            }
            this.factory = factoryRawType.cast(Proxy.newProxyInstance(factoryRawType.getClassLoader(), new Class[] { factoryRawType }, this));
            final Map<Method, AssistData> dataSoFar = assistDataBuilder.buildOrThrow();
            final ImmutableMap.Builder<Method, MethodHandle> methodHandleBuilder = ImmutableMap.builder();
            boolean warnedAboutUserLookups = false;
            for (final Map.Entry<String, Method> entry : defaultMethods.entries()) {
                if (!warnedAboutUserLookups && userLookups == null && !Modifier.isPublic(this.factory.getClass().getModifiers())) {
                    warnedAboutUserLookups = true;
                    FactoryProvider2.logger.log(Level.WARNING, "AssistedInject factory {0} is non-public and has javac-generated default methods.  Please pass a `MethodHandles.lookup()` with FactoryModuleBuilder.withLookups when using this factory so that Guice can properly call the default methods. Guice will try to workaround this, but it does not always work (depending on the method signatures of the factory).", new Object[] { factoryType });
                }
                final Method defaultMethod = entry.getValue();
                MethodHandle handle = null;
                try {
                    handle = superMethodHandle(SuperMethodSupport.METHOD_LOOKUP, defaultMethod, this.factory, userLookups);
                }
                catch (final ReflectiveOperationException e1) {
                    if (FactoryProvider2.allowPrivateLookupFallback && SuperMethodSupport.METHOD_LOOKUP != SuperMethodLookup.PRIVATE_LOOKUP) {
                        try {
                            handle = superMethodHandle(SuperMethodLookup.PRIVATE_LOOKUP, defaultMethod, this.factory, userLookups);
                        }
                        catch (final ReflectiveOperationException ex) {}
                    }
                }
                final Supplier<String> failureMsg = () -> "Unable to use non-public factory " + factoryRawType.getName() + ". Please call FactoryModuleBuilder.withLookups(MethodHandles.lookup()) (with a lookups that has access to the factory), or make the factory public.";
                if (handle != null) {
                    methodHandleBuilder.put(defaultMethod, handle);
                }
                else if (!FactoryProvider2.allowMethodHandleWorkaround) {
                    errors.addMessage(failureMsg.get(), new Object[0]);
                }
                else {
                    boolean foundMatch = false;
                    for (final Method otherMethod : otherMethods.get(defaultMethod.getName())) {
                        if (dataSoFar.containsKey(otherMethod) && this.isCompatible(defaultMethod, otherMethod)) {
                            if (foundMatch) {
                                errors.addMessage(failureMsg.get(), new Object[0]);
                                break;
                            }
                            assistDataBuilder.put(defaultMethod, dataSoFar.get(otherMethod));
                            foundMatch = true;
                        }
                    }
                    if (!foundMatch) {
                        throw new IllegalStateException("Can't find method compatible with: " + defaultMethod);
                    }
                    continue;
                }
            }
            if (errors.hasErrors()) {
                throw errors.toException();
            }
            this.assistDataByMethod = assistDataBuilder.buildOrThrow();
            this.methodHandleByMethod = methodHandleBuilder.buildOrThrow();
        }
        catch (final ErrorsException e2) {
            throw new ConfigurationException(e2.getErrors().getMessages());
        }
    }
    
    static boolean isDefault(final Method method) {
        return (method.getModifiers() & 0x409) == 0x1;
    }
    
    private boolean isCompatible(final Method src, final Method dst) {
        if (!src.getReturnType().isAssignableFrom(dst.getReturnType())) {
            return false;
        }
        final Class<?>[] srcParams = src.getParameterTypes();
        final Class<?>[] dstParams = dst.getParameterTypes();
        if (srcParams.length != dstParams.length) {
            return false;
        }
        for (int i = 0; i < srcParams.length; ++i) {
            if (!srcParams[i].isAssignableFrom(dstParams[i])) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public F get() {
        return this.factory;
    }
    
    @Override
    public Set<Dependency<?>> getDependencies() {
        final Set<Dependency<?>> combinedDeps = new HashSet<Dependency<?>>();
        for (final AssistData data : this.assistDataByMethod.values()) {
            combinedDeps.addAll(data.dependencies);
        }
        return (Set<Dependency<?>>)ImmutableSet.copyOf((Collection<?>)combinedDeps);
    }
    
    @Override
    public Key<F> getKey() {
        return this.factoryKey;
    }
    
    @Override
    public Collection<AssistedMethod> getAssistedMethods() {
        return (Collection<AssistedMethod>)this.assistDataByMethod.values();
    }
    
    @Override
    public <T, V> V acceptExtensionVisitor(final BindingTargetVisitor<T, V> visitor, final ProviderInstanceBinding<? extends T> binding) {
        if (visitor instanceof AssistedInjectTargetVisitor) {
            return ((AssistedInjectTargetVisitor)visitor).visit(this);
        }
        return visitor.visit(binding);
    }
    
    private void validateFactoryReturnType(final Errors errors, final Class<?> returnType, final Class<?> factoryType) {
        if (Modifier.isPublic(factoryType.getModifiers()) && !Modifier.isPublic(returnType.getModifiers())) {
            errors.addMessage("%s is public, but has a method that returns a non-public type: %s. Due to limitations with java.lang.reflect.Proxy, this is not allowed. Please either make the factory non-public or the return type public.", factoryType, returnType);
        }
    }
    
    private boolean isTypeNotSpecified(final TypeLiteral<?> typeLiteral, final ConfigurationException ce) {
        final Collection<Message> messages = ce.getErrorMessages();
        if (messages.size() == 1) {
            final Message msg = Iterables.getOnlyElement(new Errors().keyNotFullySpecified(typeLiteral).getMessages());
            return msg.getMessage().equals(Iterables.getOnlyElement(messages).getMessage());
        }
        return false;
    }
    
    private <T> InjectionPoint findMatchingConstructorInjectionPoint(final Method method, final Key<?> returnType, final TypeLiteral<T> implementation, final List<Key<?>> paramList) throws ErrorsException {
        Errors errors = new Errors(method);
        if (returnType.getTypeLiteral().equals(implementation)) {
            errors = errors.withSource(implementation);
        }
        else {
            errors = errors.withSource(returnType).withSource(implementation);
        }
        final Class<?> rawType = implementation.getRawType();
        if (Modifier.isInterface(rawType.getModifiers())) {
            errors.addMessage("%s is an interface, not a concrete class.  Unable to create AssistedInject factory.", implementation);
            throw errors.toException();
        }
        if (Modifier.isAbstract(rawType.getModifiers())) {
            errors.addMessage("%s is abstract, not a concrete class.  Unable to create AssistedInject factory.", implementation);
            throw errors.toException();
        }
        if (Classes.isInnerClass(rawType)) {
            errors.cannotInjectInnerClass(rawType);
            throw errors.toException();
        }
        Constructor<?> matchingConstructor = null;
        boolean anyAssistedInjectConstructors = false;
        for (final Constructor<?> constructor : rawType.getDeclaredConstructors()) {
            if (constructor.isAnnotationPresent(AssistedInject.class)) {
                anyAssistedInjectConstructors = true;
                if (this.constructorHasMatchingParams(implementation, constructor, paramList, errors)) {
                    if (matchingConstructor != null) {
                        errors.addMessage("%s has more than one constructor annotated with @AssistedInject that matches the parameters in method %s.  Unable to create AssistedInject factory.", implementation, method);
                        throw errors.toException();
                    }
                    matchingConstructor = constructor;
                }
            }
        }
        if (!anyAssistedInjectConstructors) {
            try {
                return InjectionPoint.forConstructorOf(implementation);
            }
            catch (final ConfigurationException e) {
                errors.merge(e.getErrorMessages());
                throw errors.toException();
            }
        }
        if (matchingConstructor != null) {
            final InjectionPoint ip = InjectionPoint.forConstructor(matchingConstructor, implementation);
            return ip;
        }
        errors.addMessage("%s has @AssistedInject constructors, but none of them match the parameters in method %s.  Unable to create AssistedInject factory.", implementation, method);
        throw errors.toException();
    }
    
    private boolean constructorHasMatchingParams(final TypeLiteral<?> type, final Constructor<?> constructor, final List<Key<?>> paramList, final Errors errors) throws ErrorsException {
        final List<TypeLiteral<?>> params = type.getParameterTypes(constructor);
        final Annotation[][] paramAnnotations = constructor.getParameterAnnotations();
        int p = 0;
        final List<Key<?>> constructorKeys = (List<Key<?>>)Lists.newArrayList();
        for (final TypeLiteral<?> param : params) {
            final Key<?> paramKey = Annotations.getKey(param, constructor, paramAnnotations[p++], errors);
            constructorKeys.add(paramKey);
        }
        for (final Key<?> key : paramList) {
            if (!constructorKeys.remove(key)) {
                return false;
            }
        }
        for (final Key<?> key : constructorKeys) {
            if (key.getAnnotationType() == Assisted.class) {
                return false;
            }
        }
        return true;
    }
    
    private Set<Dependency<?>> getDependencies(final InjectionPoint ctorPoint, final TypeLiteral<?> implementation) {
        final ImmutableSet.Builder<Dependency<?>> builder = ImmutableSet.builder();
        builder.addAll(ctorPoint.getDependencies());
        if (!implementation.getRawType().isInterface()) {
            for (final InjectionPoint ip : InjectionPoint.forInstanceMethodsAndFields(implementation)) {
                builder.addAll(ip.getDependencies());
            }
        }
        return builder.build();
    }
    
    private Set<Dependency<?>> removeAssistedDeps(final Set<Dependency<?>> deps) {
        final ImmutableSet.Builder<Dependency<?>> builder = ImmutableSet.builder();
        for (final Dependency<?> dep : deps) {
            final Class<?> annotationType = dep.getKey().getAnnotationType();
            if (annotationType == null || !annotationType.equals(Assisted.class)) {
                builder.add(dep);
            }
        }
        return builder.build();
    }
    
    private boolean isValidForOptimizedAssistedInject(final Set<Dependency<?>> dependencies, final Class<?> implementation, final TypeLiteral<?> factoryType) {
        Set<Dependency<?>> badDeps = null;
        for (final Dependency<?> dep : dependencies) {
            if (this.isInjectorOrAssistedProvider(dep)) {
                if (badDeps == null) {
                    badDeps = (Set<Dependency<?>>)Sets.newHashSet();
                }
                badDeps.add(dep);
            }
        }
        if (badDeps != null && !badDeps.isEmpty()) {
            FactoryProvider2.logger.log(Level.WARNING, "AssistedInject factory {0} will be slow because {1} has assisted Provider dependencies or injects the Injector. Stop injecting @Assisted Provider<T> (instead use @Assisted T) or Injector to speed things up. (It will be a ~6500% speed bump!)  The exact offending deps are: {2}", new Object[] { factoryType, implementation, badDeps });
            return false;
        }
        return true;
    }
    
    private boolean isInjectorOrAssistedProvider(final Dependency<?> dependency) {
        final Class<?> annotationType = dependency.getKey().getAnnotationType();
        if (annotationType != null && annotationType.equals(Assisted.class)) {
            if (dependency.getKey().getTypeLiteral().getRawType().equals(Provider.class)) {
                return true;
            }
        }
        else if (dependency.getKey().getTypeLiteral().getRawType().equals(Injector.class)) {
            return true;
        }
        return false;
    }
    
    private <T> Key<T> assistKey(final Method method, final Key<T> key, final Errors errors) throws ErrorsException {
        if (key.getAnnotationType() == null) {
            return key.withAnnotation(FactoryProvider2.DEFAULT_ANNOTATION);
        }
        if (key.getAnnotationType() == Assisted.class) {
            return key;
        }
        errors.withSource(method).addMessage("Only @Assisted is allowed for factory parameters, but found @%s", key.getAnnotationType());
        throw errors.toException();
    }
    
    @Inject
    @Toolable
    void initialize(final Injector injector) {
        if (this.injector != null) {
            throw new ConfigurationException(ImmutableList.of(new Message(FactoryProvider2.class, "Factories.create() factories may only be used in one Injector!")));
        }
        this.injector = injector;
        for (final Map.Entry<Method, AssistData> entry : this.assistDataByMethod.entrySet()) {
            final Method method = entry.getKey();
            final AssistData data = entry.getValue();
            Object[] args;
            if (!data.optimized) {
                args = new Object[method.getParameterTypes().length];
                Arrays.fill(args, "dummy object for validating Factories");
            }
            else {
                args = null;
            }
            this.getBindingFromNewInjector(method, args, data);
        }
    }
    
    public Binding<?> getBindingFromNewInjector(final Method method, final Object[] args, final AssistData data) {
        Preconditions.checkState(this.injector != null, (Object)"Factories.create() factories cannot be used until they're initialized by Guice.");
        final Key<?> returnType = data.returnType;
        final Key<?> returnKey = Key.get(returnType.getTypeLiteral(), FactoryProvider2.RETURN_ANNOTATION);
        final Module assistedModule = new AbstractModule(this) {
            @Override
            protected void configure() {
                final Binder binder = this.binder().withSource(method);
                int p = 0;
                if (!data.optimized) {
                    for (final Key<?> paramKey : data.paramTypes) {
                        binder.bind(paramKey).toProvider(Providers.of(args[p++]));
                    }
                }
                else {
                    for (final Key<?> paramKey : data.paramTypes) {
                        binder.bind(paramKey).toProvider(data.providers.get(p++));
                    }
                }
                final Constructor constructor = data.constructor;
                if (constructor != null) {
                    binder.bind(returnKey).toConstructor((Constructor<Object>)constructor, data.implementationType).in(Scopes.NO_SCOPE);
                }
            }
        };
        final Injector forCreate = this.injector.createChildInjector(assistedModule);
        final Binding<?> binding = forCreate.getBinding(returnKey);
        if (data.optimized) {
            data.cachedBinding = binding;
        }
        return binding;
    }
    
    @Override
    public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
        if (this.methodHandleByMethod.containsKey(method)) {
            return this.methodHandleByMethod.get(method).invokeWithArguments(args);
        }
        if (method.getDeclaringClass().equals(Object.class)) {
            if ("equals".equals(method.getName())) {
                return proxy == args[0];
            }
            if ("hashCode".equals(method.getName())) {
                return System.identityHashCode(proxy);
            }
            return method.invoke(this, args);
        }
        else {
            final AssistData data = this.assistDataByMethod.get(method);
            Preconditions.checkState(data != null, "No data for method: %s", method);
            Provider<?> provider;
            if (data.cachedBinding != null) {
                provider = data.cachedBinding.getProvider();
            }
            else {
                provider = this.getBindingFromNewInjector(method, args, data).getProvider();
            }
            try {
                int p = 0;
                for (final ThreadLocalProvider tlp : data.providers) {
                    tlp.set(args[p++]);
                }
                return provider.get();
            }
            catch (final ProvisionException e) {
                if (e.getErrorMessages().size() == 1) {
                    final Message onlyError = Iterables.getOnlyElement(e.getErrorMessages());
                    final Throwable cause = onlyError.getCause();
                    if (cause != null && canRethrow(method, cause)) {
                        throw cause;
                    }
                }
                throw e;
            }
            finally {
                for (final ThreadLocalProvider tlp2 : data.providers) {
                    tlp2.remove();
                }
            }
        }
    }
    
    @Override
    public String toString() {
        return this.factory.getClass().getInterfaces()[0].getName();
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.factoryKey, this.collector);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof FactoryProvider2)) {
            return false;
        }
        final FactoryProvider2<?> other = (FactoryProvider2<?>)obj;
        return this.factoryKey.equals(other.factoryKey) && Objects.equal(this.collector, other.collector);
    }
    
    static boolean canRethrow(final Method invoked, final Throwable thrown) {
        if (thrown instanceof Error || thrown instanceof RuntimeException) {
            return true;
        }
        for (final Class<?> declared : invoked.getExceptionTypes()) {
            if (declared.isInstance(thrown)) {
                return true;
            }
        }
        return false;
    }
    
    private static MethodHandle superMethodHandle(final SuperMethodLookup strategy, final Method method, final Object proxy, final MethodHandles.Lookup userLookups) throws ReflectiveOperationException {
        final MethodHandles.Lookup lookup = (userLookups == null) ? MethodHandles.lookup() : userLookups;
        final MethodHandle handle = strategy.superMethodHandle(method, lookup);
        return (handle != null) ? handle.bindTo(proxy) : null;
    }
    
    static {
        RETURN_ANNOTATION = UniqueAnnotations.create();
        logger = Logger.getLogger(AssistedInject.class.getName());
        FactoryProvider2.allowPrivateLookupFallback = true;
        FactoryProvider2.allowMethodHandleWorkaround = true;
        DEFAULT_ANNOTATION = new Assisted() {
            @Override
            public String value() {
                return "";
            }
            
            @Override
            public Class<? extends Annotation> annotationType() {
                return Assisted.class;
            }
            
            @Override
            public boolean equals(final Object o) {
                return o instanceof Assisted && ((Assisted)o).value().isEmpty();
            }
            
            @Override
            public int hashCode() {
                return 127 * "value".hashCode() ^ "".hashCode();
            }
            
            @Override
            public String toString() {
                return "@" + Assisted.class.getName() + "(" + Annotations.memberValueString("value", "") + ")";
            }
        };
    }
    
    private static class AssistData implements AssistedMethod
    {
        final Constructor<?> constructor;
        final Key<?> returnType;
        final ImmutableList<Key<?>> paramTypes;
        final TypeLiteral<?> implementationType;
        final Set<Dependency<?>> dependencies;
        final Method factoryMethod;
        final boolean optimized;
        final List<ThreadLocalProvider> providers;
        volatile Binding<?> cachedBinding;
        
        AssistData(final Constructor<?> constructor, final Key<?> returnType, final ImmutableList<Key<?>> paramTypes, final TypeLiteral<?> implementationType, final Method factoryMethod, final Set<Dependency<?>> dependencies, final boolean optimized, final List<ThreadLocalProvider> providers) {
            this.constructor = constructor;
            this.returnType = returnType;
            this.paramTypes = paramTypes;
            this.implementationType = implementationType;
            this.factoryMethod = factoryMethod;
            this.dependencies = dependencies;
            this.optimized = optimized;
            this.providers = providers;
        }
        
        @Override
        public String toString() {
            return MoreObjects.toStringHelper(this.getClass()).add("ctor", this.constructor).add("return type", this.returnType).add("param type", this.paramTypes).add("implementation type", this.implementationType).add("dependencies", this.dependencies).add("factory method", this.factoryMethod).add("optimized", this.optimized).add("providers", this.providers).add("cached binding", this.cachedBinding).toString();
        }
        
        @Override
        public Set<Dependency<?>> getDependencies() {
            return this.dependencies;
        }
        
        @Override
        public Method getFactoryMethod() {
            return this.factoryMethod;
        }
        
        @Override
        public Constructor<?> getImplementationConstructor() {
            return this.constructor;
        }
        
        @Override
        public TypeLiteral<?> getImplementationType() {
            return this.implementationType;
        }
    }
    
    private static class ThreadLocalProvider extends ThreadLocal<Object> implements Provider<Object>
    {
        @Override
        protected Object initialValue() {
            throw new IllegalStateException("Cannot use optimized @Assisted provider outside the scope of the constructor. (This should never happen.  If it does, please report it.)");
        }
    }
    
    private static class SuperMethodSupport
    {
        private static final SuperMethodLookup METHOD_LOOKUP;
        
        static {
            SuperMethodLookup workingLookup = null;
            try {
                final Class<?> hidden = Class.forName("ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.internal.LookupTester$Hidden");
                final Method method = hidden.getMethod("method", (Class<?>[])new Class[0]);
                final Field lookupsField = hidden.getEnclosingClass().getDeclaredField("LOOKUP");
                lookupsField.setAccessible(true);
                final MethodHandles.Lookup lookups = (MethodHandles.Lookup)lookupsField.get(null);
                final SuperMethodLookup[] values = SuperMethodLookup.values();
                final int length = values.length;
                int i = 0;
                while (i < length) {
                    final SuperMethodLookup attempt = values[i];
                    try {
                        attempt.superMethodHandle(method, lookups);
                        workingLookup = attempt;
                    }
                    catch (final ReflectiveOperationException ex) {
                        ++i;
                        continue;
                    }
                    break;
                }
            }
            catch (final ReflectiveOperationException ex2) {}
            if (workingLookup == null) {
                workingLookup = SuperMethodLookup.PRIVATE_LOOKUP;
            }
            METHOD_LOOKUP = workingLookup;
        }
    }
    
    private enum SuperMethodLookup
    {
        UNREFLECT_SPECIAL {
            @Override
            MethodHandle superMethodHandle(final Method method, final MethodHandles.Lookup lookup) throws ReflectiveOperationException {
                return lookup.unreflectSpecial(method, method.getDeclaringClass());
            }
        }, 
        FIND_SPECIAL {
            @Override
            MethodHandle superMethodHandle(final Method method, final MethodHandles.Lookup lookup) throws ReflectiveOperationException {
                final Class<?> declaringClass = method.getDeclaringClass();
                return lookup.findSpecial(declaringClass, method.getName(), MethodType.methodType(method.getReturnType(), method.getParameterTypes()), declaringClass);
            }
        }, 
        PRIVATE_LOOKUP {
            @Override
            MethodHandle superMethodHandle(final Method method, final MethodHandles.Lookup unused) throws ReflectiveOperationException {
                return PrivateLookup.superMethodHandle(method);
            }
        };
        
        abstract MethodHandle superMethodHandle(final Method p0, final MethodHandles.Lookup p1) throws ReflectiveOperationException;
    }
    
    static class PrivateLookup
    {
        private static final int ALL_MODES = 15;
        private static final Constructor<MethodHandles.Lookup> privateLookupCxtor;
        
        private static Constructor<MethodHandles.Lookup> findPrivateLookupCxtor() {
            try {
                Constructor<MethodHandles.Lookup> cxtor;
                try {
                    cxtor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
                }
                catch (final NoSuchMethodException ignored) {
                    cxtor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Class.class, Integer.TYPE);
                }
                cxtor.setAccessible(true);
                return cxtor;
            }
            catch (final Exception e) {
                return null;
            }
        }
        
        static MethodHandle superMethodHandle(final Method method) throws ReflectiveOperationException {
            if (PrivateLookup.privateLookupCxtor == null) {
                return null;
            }
            final Class<?> declaringClass = method.getDeclaringClass();
            MethodHandles.Lookup lookup;
            if (PrivateLookup.privateLookupCxtor.getParameterCount() == 2) {
                lookup = PrivateLookup.privateLookupCxtor.newInstance(declaringClass, 15);
            }
            else {
                lookup = PrivateLookup.privateLookupCxtor.newInstance(declaringClass, null, 15);
            }
            return lookup.unreflectSpecial(method, declaringClass);
        }
        
        static {
            privateLookupCxtor = findPrivateLookupCxtor();
        }
    }
}
