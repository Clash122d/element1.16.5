// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class PojoInstantiatorImpl<J> extends AbstractPojoInstantiator
{
    private static final CoreMessageLogger LOG;
    private final Constructor<?> constructor;
    
    public PojoInstantiatorImpl(final JavaType javaType) {
        super(javaType.getJavaTypeClass());
        this.constructor = (this.isAbstract() ? null : resolveConstructor(this.getMappedPojoClass()));
    }
    
    protected static Constructor<?> resolveConstructor(final Class<?> mappedPojoClass) {
        try {
            return ReflectHelper.getDefaultConstructor(mappedPojoClass);
        }
        catch (final PropertyNotFoundException e) {
            PojoInstantiatorImpl.LOG.noDefaultConstructor(mappedPojoClass.getName());
            return null;
        }
    }
    
    protected Object applyInterception(final Object entity) {
        return entity;
    }
    
    static {
        LOG = CoreLogging.messageLogger(PojoInstantiatorImpl.class);
    }
}
