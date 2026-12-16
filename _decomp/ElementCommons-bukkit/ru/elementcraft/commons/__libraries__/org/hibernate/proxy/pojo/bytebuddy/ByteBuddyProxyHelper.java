// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy.pojo.bytebuddy;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Locale;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PrimeAmongSecondarySupertypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyConfiguration;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.SuperMethodCall;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.NamingStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.TypeCache;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.bytebuddy.ByteBuddyState;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import java.io.Serializable;

public class ByteBuddyProxyHelper implements Serializable
{
    private static final CoreMessageLogger LOG;
    private static final String PROXY_NAMING_SUFFIX = "HibernateProxy";
    private static final TypeDescription OBJECT;
    private final ByteBuddyState byteBuddyState;
    
    public ByteBuddyProxyHelper(final ByteBuddyState byteBuddyState) {
        this.byteBuddyState = byteBuddyState;
    }
    
    public Class buildProxy(final Class<?> persistentClass, final Class<?>[] interfaces) {
        final Set<Class<?>> key = new HashSet<Class<?>>();
        if (interfaces.length == 1) {
            key.add(persistentClass);
        }
        Collections.addAll(key, interfaces);
        return this.byteBuddyState.loadProxy(persistentClass, new TypeCache.SimpleKey(key), this.proxyBuilder(TypeDescription.ForLoadedType.of(persistentClass), (Collection<? extends TypeDefinition>)new TypeList.Generic.ForLoadedTypes((Type[])interfaces)));
    }
    
    @Deprecated
    public DynamicType.Unloaded<?> buildUnloadedProxy(final Class<?> persistentClass, final Class<?>[] interfaces) {
        return this.byteBuddyState.make(this.proxyBuilder(TypeDescription.ForLoadedType.of(persistentClass), (Collection<? extends TypeDefinition>)new TypeList.Generic.ForLoadedTypes((Type[])interfaces)));
    }
    
    public DynamicType.Unloaded<?> buildUnloadedProxy(final TypePool typePool, final TypeDefinition persistentClass, final Collection<? extends TypeDefinition> interfaces) {
        return this.byteBuddyState.make(typePool, this.proxyBuilder(persistentClass, interfaces));
    }
    
    private Function<ByteBuddy, DynamicType.Builder<?>> proxyBuilder(final TypeDefinition persistentClass, final Collection<? extends TypeDefinition> interfaces) {
        final ByteBuddyState.ProxyDefinitionHelpers helpers = this.byteBuddyState.getProxyDefinitionHelpers();
        return (Function<ByteBuddy, DynamicType.Builder<?>>)(byteBuddy -> {
            byteBuddy.ignore(helpers.getGroovyGetMetaClassFilter());
            new NamingStrategy.SuffixingRandom("HibernateProxy", new NamingStrategy.Suffixing.BaseNameResolver.ForFixedValue(persistentClass.getTypeName()));
            final NamingStrategy.SuffixingRandom namingStrategy;
            final ByteBuddy byteBuddy3;
            return helpers.appendIgnoreAlsoAtEnd(byteBuddy3.with(namingStrategy).subclass((interfaces.size() == 1) ? persistentClass : ByteBuddyProxyHelper.OBJECT, ConstructorStrategy.Default.IMITATE_SUPER_CLASS_OPENING).implement(interfaces).method(helpers.getVirtualNotFinalizerFilter()).intercept(helpers.getDelegateToInterceptorDispatcherMethodDelegation()).method(helpers.getProxyNonInterceptedMethodFilter()).intercept(SuperMethodCall.INSTANCE).defineField("$$_hibernate_interceptor", ProxyConfiguration.Interceptor.class, Visibility.PRIVATE).implement(ProxyConfiguration.class).intercept(helpers.getInterceptorFieldAccessor()));
        });
    }
    
    public HibernateProxy deserializeProxy(final SerializableProxy serializableProxy) {
        final ByteBuddyInterceptor interceptor = new ByteBuddyInterceptor(serializableProxy.getEntityName(), serializableProxy.getPersistentClass(), serializableProxy.getInterfaces(), serializableProxy.getId(), resolveIdGetterMethod(serializableProxy), resolveIdSetterMethod(serializableProxy), serializableProxy.getComponentIdType(), null, ReflectHelper.overridesEquals(serializableProxy.getPersistentClass()));
        try {
            final Class<?> proxyClass = this.buildProxy(serializableProxy.getPersistentClass(), serializableProxy.getInterfaces());
            final PrimeAmongSecondarySupertypes instance = (PrimeAmongSecondarySupertypes)proxyClass.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            final ProxyConfiguration proxyConfiguration = instance.asProxyConfiguration();
            if (proxyConfiguration == null) {
                throw new HibernateException("Produced proxy does not correctly implement ProxyConfiguration");
            }
            proxyConfiguration.$$_hibernate_set_interceptor(interceptor);
            final HibernateProxy hibernateProxy = instance.asHibernateProxy();
            if (hibernateProxy == null) {
                throw new HibernateException("Produced proxy does not correctly implement HibernateProxy");
            }
            return hibernateProxy;
        }
        catch (final Throwable t) {
            final String message = ByteBuddyProxyHelper.LOG.bytecodeEnhancementFailed(serializableProxy.getEntityName());
            ByteBuddyProxyHelper.LOG.error(message, t);
            throw new HibernateException(message, t);
        }
    }
    
    private static Method resolveIdGetterMethod(final SerializableProxy serializableProxy) {
        if (serializableProxy.getIdentifierGetterMethodName() == null) {
            return null;
        }
        try {
            return serializableProxy.getIdentifierGetterMethodClass().getDeclaredMethod(serializableProxy.getIdentifierGetterMethodName(), (Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException e) {
            throw new HibernateException(String.format(Locale.ENGLISH, "Unable to deserialize proxy [%s, %s]; could not locate id getter method [%s] on entity class [%s]", serializableProxy.getEntityName(), serializableProxy.getId(), serializableProxy.getIdentifierGetterMethodName(), serializableProxy.getIdentifierGetterMethodClass()));
        }
    }
    
    private static Method resolveIdSetterMethod(final SerializableProxy serializableProxy) {
        if (serializableProxy.getIdentifierSetterMethodName() == null) {
            return null;
        }
        try {
            return serializableProxy.getIdentifierSetterMethodClass().getDeclaredMethod(serializableProxy.getIdentifierSetterMethodName(), serializableProxy.getIdentifierSetterMethodParams());
        }
        catch (final NoSuchMethodException e) {
            throw new HibernateException(String.format(Locale.ENGLISH, "Unable to deserialize proxy [%s, %s]; could not locate id setter method [%s] on entity class [%s]", serializableProxy.getEntityName(), serializableProxy.getId(), serializableProxy.getIdentifierSetterMethodName(), serializableProxy.getIdentifierSetterMethodClass()));
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(ByteBuddyProxyHelper.class);
        OBJECT = TypeDescription.ForLoadedType.of(Object.class);
    }
}
