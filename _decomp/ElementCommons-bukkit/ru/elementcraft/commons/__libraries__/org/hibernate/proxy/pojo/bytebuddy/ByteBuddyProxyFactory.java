// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy.pojo.bytebuddy;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.security.AccessController;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.securitymanager.SystemSecurityManager;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PrimeAmongSecondarySupertypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyFactory;

public class ByteBuddyProxyFactory implements ProxyFactory, Serializable
{
    private static final CoreMessageLogger LOG;
    private final ByteBuddyProxyHelper byteBuddyProxyHelper;
    private Class<?> persistentClass;
    private String entityName;
    private Class<?>[] interfaces;
    private Method getIdentifierMethod;
    private Method setIdentifierMethod;
    private CompositeType componentIdType;
    private boolean overridesEquals;
    private Class<?> proxyClass;
    
    public ByteBuddyProxyFactory(final ByteBuddyProxyHelper byteBuddyProxyHelper) {
        this.byteBuddyProxyHelper = byteBuddyProxyHelper;
    }
    
    @Override
    public void postInstantiate(final String entityName, final Class<?> persistentClass, final Set<Class<?>> interfaces, final Method getIdentifierMethod, final Method setIdentifierMethod, final CompositeType componentIdType) throws HibernateException {
        this.entityName = entityName;
        this.persistentClass = persistentClass;
        this.interfaces = this.toArray(interfaces);
        this.getIdentifierMethod = getIdentifierMethod;
        this.setIdentifierMethod = setIdentifierMethod;
        this.componentIdType = componentIdType;
        this.overridesEquals = ReflectHelper.overridesEquals(persistentClass);
        this.proxyClass = this.byteBuddyProxyHelper.buildProxy(persistentClass, this.interfaces);
    }
    
    private Class<?>[] toArray(final Set<Class<?>> interfaces) {
        if (interfaces == null) {
            return ArrayHelper.EMPTY_CLASS_ARRAY;
        }
        return interfaces.toArray(new Class[interfaces.size()]);
    }
    
    @Override
    public HibernateProxy getProxy(final Object id, final SharedSessionContractImplementor session) throws HibernateException {
        final ByteBuddyInterceptor interceptor = new ByteBuddyInterceptor(this.entityName, this.persistentClass, this.interfaces, id, this.getIdentifierMethod, this.setIdentifierMethod, this.componentIdType, session, this.overridesEquals);
        final HibernateProxy instance = this.getHibernateProxy();
        final ProxyConfiguration proxyConfiguration = instance.asProxyConfiguration();
        if (proxyConfiguration == null) {
            throw new HibernateException("Produced proxy does not correctly implement ProxyConfiguration");
        }
        proxyConfiguration.$$_hibernate_set_interceptor(interceptor);
        return instance;
    }
    
    private HibernateProxy getHibernateProxy() {
        final PrimeAmongSecondarySupertypes internal = this.getHibernateProxyInternal();
        final HibernateProxy hibernateProxy = internal.asHibernateProxy();
        if (hibernateProxy == null) {
            throw new HibernateException("Produced proxy does not correctly implement HibernateProxy");
        }
        return hibernateProxy;
    }
    
    private PrimeAmongSecondarySupertypes getHibernateProxyInternal() throws HibernateException {
        final PrivilegedAction<PrimeAmongSecondarySupertypes> action = new PrivilegedAction<PrimeAmongSecondarySupertypes>() {
            @Override
            public PrimeAmongSecondarySupertypes run() {
                try {
                    return (PrimeAmongSecondarySupertypes)ByteBuddyProxyFactory.this.proxyClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                }
                catch (final NoSuchMethodException e) {
                    final String logMessage = ByteBuddyProxyFactory.LOG.bytecodeEnhancementFailedBecauseOfDefaultConstructor(ByteBuddyProxyFactory.this.entityName);
                    ByteBuddyProxyFactory.LOG.error(logMessage, e);
                    throw new HibernateException(logMessage, e);
                }
                catch (final Throwable t) {
                    final String logMessage = ByteBuddyProxyFactory.LOG.bytecodeEnhancementFailed(ByteBuddyProxyFactory.this.entityName);
                    ByteBuddyProxyFactory.LOG.error(logMessage, t);
                    throw new HibernateException(logMessage, t);
                }
            }
        };
        return SystemSecurityManager.isSecurityManagerEnabled() ? AccessController.doPrivileged(action) : action.run();
    }
    
    static {
        LOG = CoreLogging.messageLogger(ByteBuddyProxyFactory.class);
    }
}
