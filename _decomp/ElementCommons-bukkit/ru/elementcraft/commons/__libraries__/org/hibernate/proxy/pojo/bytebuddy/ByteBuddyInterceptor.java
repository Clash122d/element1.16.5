// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy.pojo.bytebuddy;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.pojo.BasicLazyInitializer;

public class ByteBuddyInterceptor extends BasicLazyInitializer implements ProxyConfiguration.Interceptor
{
    private static final CoreMessageLogger LOG;
    private final Class<?>[] interfaces;
    
    public ByteBuddyInterceptor(final String entityName, final Class<?> persistentClass, final Class<?>[] interfaces, final Object id, final Method getIdentifierMethod, final Method setIdentifierMethod, final CompositeType componentIdType, final SharedSessionContractImplementor session, final boolean overridesEquals) {
        super(entityName, persistentClass, id, getIdentifierMethod, setIdentifierMethod, componentIdType, session, overridesEquals);
        this.interfaces = interfaces;
    }
    
    @Override
    public Object intercept(final Object proxy, final Method thisMethod, final Object[] args) throws Throwable {
        final Object result = this.invoke(thisMethod, args, proxy);
        if (result == ByteBuddyInterceptor.INVOKE_IMPLEMENTATION) {
            final Object target = this.getImplementation();
            try {
                Object returnValue;
                if (ReflectHelper.isPublic(this.persistentClass, thisMethod)) {
                    if (!thisMethod.getDeclaringClass().isInstance(target)) {
                        throw new ClassCastException(target.getClass().getName() + " incompatible with " + thisMethod.getDeclaringClass().getName());
                    }
                    returnValue = thisMethod.invoke(target, args);
                }
                else {
                    thisMethod.setAccessible(true);
                    returnValue = thisMethod.invoke(target, args);
                }
                if (returnValue == target) {
                    if (returnValue.getClass().isInstance(proxy)) {
                        return proxy;
                    }
                    ByteBuddyInterceptor.LOG.narrowingProxy(returnValue.getClass());
                }
                return returnValue;
            }
            catch (final InvocationTargetException ite) {
                throw ite.getTargetException();
            }
        }
        return result;
    }
    
    @Override
    protected Object serializableProxy() {
        return new SerializableProxy(this.getEntityName(), this.persistentClass, this.interfaces, this.getInternalIdentifier(), this.isReadOnlySettingAvailable() ? this.isReadOnly() : this.isReadOnlyBeforeAttachedToSession(), this.getSessionFactoryUuid(), this.getSessionFactoryName(), this.isAllowLoadOutsideTransaction(), this.getIdentifierMethod, this.setIdentifierMethod, this.componentIdType);
    }
    
    static {
        LOG = CoreLogging.messageLogger(ByteBuddyInterceptor.class);
    }
}
