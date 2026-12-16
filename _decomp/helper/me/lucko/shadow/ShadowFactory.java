// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.lang.reflect.Proxy;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.InvocationHandler;
import java.util.Objects;

public class ShadowFactory
{
    private static final ShadowFactory INSTANCE;
    private final LoadingMap<Class<? extends Shadow>, ShadowDefinition> shadows;
    private final TargetLookup targetLookup;
    
    public static ShadowFactory global() {
        return ShadowFactory.INSTANCE;
    }
    
    public ShadowFactory() {
        this.shadows = (LoadingMap<Class<? extends Shadow>, ShadowDefinition>)LoadingMap.of(this::initShadow);
        this.targetLookup = new TargetLookup();
    }
    
    public final <T extends Shadow> T shadow(final Class<T> shadowClass, final Object handle) {
        Objects.requireNonNull(shadowClass, "shadowClass");
        Objects.requireNonNull(handle, "handle");
        final ShadowDefinition shadowDefinition = this.shadows.get(shadowClass);
        final Class<?> targetClass = shadowDefinition.getTargetClass();
        if (!targetClass.isAssignableFrom(handle.getClass())) {
            throw new IllegalArgumentException("Target class " + targetClass.getName() + " is not assignable from handle class " + handle.getClass().getName());
        }
        return createProxy(shadowClass, new ShadowInvocationHandler(this, shadowDefinition, handle));
    }
    
    public final <T extends Shadow> T staticShadow(final Class<T> shadowClass) {
        Objects.requireNonNull(shadowClass, "shadowClass");
        final ShadowDefinition shadowDefinition = this.shadows.get(shadowClass);
        return createProxy(shadowClass, new ShadowInvocationHandler(this, shadowDefinition, null));
    }
    
    public final <T extends Shadow> T constructShadow(final Class<T> shadowClass, final Object... args) {
        return this.constructShadow(shadowClass, ShadowingStrategy.ForShadows.INSTANCE, args);
    }
    
    public final <T extends Shadow> T constructShadow(final Class<T> shadowClass, final ShadowingStrategy.Unwrapper unwrapper, final Object... args) {
        Objects.requireNonNull(shadowClass, "shadowClass");
        final ShadowDefinition shadowDefinition = this.shadows.get(shadowClass);
        final Class<?>[] argumentTypes = ShadowInvocationHandler.getArgumentTypes(args, null);
        Class<?>[] unwrappedParameterTypes;
        Object[] unwrappedArguments;
        try {
            unwrappedParameterTypes = unwrapper.unwrapAll(argumentTypes, this);
            unwrappedArguments = unwrapper.unwrapAll(args, unwrappedParameterTypes, this);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
        final Class<?>[] unwrappedArgumentTypes = ShadowInvocationHandler.getArgumentTypes(unwrappedArguments, unwrappedParameterTypes);
        final MethodHandle targetConstructor = shadowDefinition.findTargetConstructor(unwrappedArgumentTypes);
        Object newInstance;
        try {
            newInstance = targetConstructor.invokeWithArguments(unwrappedArguments);
        }
        catch (final Throwable e2) {
            throw new RuntimeException(e2);
        }
        return this.shadow(shadowClass, newInstance);
    }
    
    public final void registerTargetResolver(final TargetResolver targetResolver) {
        this.targetLookup.registerResolver(targetResolver);
    }
    
    private ShadowDefinition initShadow(final Class<? extends Shadow> shadowClass) {
        try {
            return new ShadowDefinition(this, shadowClass, this.targetLookup.lookupClass(shadowClass).orElseThrow(() -> {
                new IllegalStateException("Shadow class " + shadowClass.getName() + " does not have a defined target class.");
                return;
            }));
        }
        catch (final ClassNotFoundException e) {
            throw new RuntimeException("Class not found for shadow " + shadowClass.getName(), e);
        }
    }
    
    TargetLookup getTargetLookup() {
        return this.targetLookup;
    }
    
    Class<?> getTargetClass(final Class<?> shadowClass) {
        final ShadowDefinition definition = this.shadows.getIfPresent(shadowClass);
        return (definition == null) ? shadowClass : definition.getTargetClass();
    }
    
    private static <T> T createProxy(final Class<T> interfaceType, final InvocationHandler handler) {
        final ClassLoader classLoader = interfaceType.getClassLoader();
        return interfaceType.cast(Proxy.newProxyInstance(classLoader, new Class[] { interfaceType }, handler));
    }
    
    static {
        INSTANCE = new ShadowFactory();
    }
}
