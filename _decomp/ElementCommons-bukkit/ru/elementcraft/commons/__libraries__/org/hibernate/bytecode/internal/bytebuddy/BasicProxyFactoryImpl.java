// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PrimeAmongSecondarySupertypes;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.NamingStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.TypeCache;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BasicProxyFactory;

public class BasicProxyFactoryImpl implements BasicProxyFactory
{
    private static final Class[] NO_INTERFACES;
    private static final String PROXY_NAMING_SUFFIX = "HibernateBasicProxy";
    private final Class proxyClass;
    private final ProxyConfiguration.Interceptor interceptor;
    private final Constructor proxyClassConstructor;
    
    public BasicProxyFactoryImpl(final Class superClass, final Class interfaceClass, final ByteBuddyState byteBuddyState) {
        if (superClass == null && interfaceClass == null) {
            throw new AssertionFailure("attempting to build proxy without any superclass or interfaces");
        }
        if (superClass != null && interfaceClass != null) {
            throw new AssertionFailure("Ambiguous call: we assume invocation with EITHER a superClass OR an interfaceClass");
        }
        final Class<?> superClassOrMainInterface = (superClass != null) ? superClass : interfaceClass;
        final TypeCache.SimpleKey cacheKey = new TypeCache.SimpleKey(superClassOrMainInterface, (Class<?>[])new Class[0]);
        final ByteBuddyState.ProxyDefinitionHelpers helpers = byteBuddyState.getProxyDefinitionHelpers();
        this.proxyClass = byteBuddyState.loadBasicProxy(superClassOrMainInterface, cacheKey, byteBuddy -> {
            new NamingStrategy.SuffixingRandom("HibernateBasicProxy", new NamingStrategy.SuffixingRandom.BaseNameResolver.ForFixedValue(superClassOrMainInterface.getName()));
            final NamingStrategy.SuffixingRandom namingStrategy;
            byteBuddy.with(namingStrategy).subclass((superClass == null) ? Object.class : superClass, ConstructorStrategy.Default.DEFAULT_CONSTRUCTOR);
            Class[] no_INTERFACES;
            if (interfaceClass == null) {
                no_INTERFACES = BasicProxyFactoryImpl.NO_INTERFACES;
            }
            else {
                no_INTERFACES = new Class[] { interfaceClass };
            }
            final DynamicType.Builder<Object> builder;
            return helpers.appendIgnoreAlsoAtEnd(builder.implement((Type[])no_INTERFACES).defineField("$$_hibernate_interceptor", ProxyConfiguration.Interceptor.class, Visibility.PRIVATE).method(byteBuddyState.getProxyDefinitionHelpers().getVirtualNotFinalizerFilter()).intercept(byteBuddyState.getProxyDefinitionHelpers().getDelegateToInterceptorDispatcherMethodDelegation()).implement(ProxyConfiguration.class).intercept(byteBuddyState.getProxyDefinitionHelpers().getInterceptorFieldAccessor()));
        });
        this.interceptor = new PassThroughInterceptor(this.proxyClass.getName());
        try {
            this.proxyClassConstructor = this.proxyClass.getConstructor((Class[])new Class[0]);
        }
        catch (final NoSuchMethodException e) {
            throw new AssertionFailure("Could not access default constructor from newly generated basic proxy");
        }
    }
    
    @Override
    public Object getProxy() {
        PrimeAmongSecondarySupertypes instance;
        try {
            instance = this.proxyClassConstructor.newInstance(new Object[0]);
        }
        catch (final Throwable t) {
            throw new HibernateException("Unable to instantiate proxy instance", t);
        }
        final ProxyConfiguration proxyConfiguration = instance.asProxyConfiguration();
        if (proxyConfiguration == null) {
            throw new HibernateException("Produced proxy does not correctly implement ProxyConfiguration");
        }
        proxyConfiguration.$$_hibernate_set_interceptor(this.interceptor);
        return instance;
    }
    
    public boolean isInstance(final Object object) {
        return this.proxyClass.isInstance(object);
    }
    
    static {
        NO_INTERFACES = ArrayHelper.EMPTY_CLASS_ARRAY;
    }
}
