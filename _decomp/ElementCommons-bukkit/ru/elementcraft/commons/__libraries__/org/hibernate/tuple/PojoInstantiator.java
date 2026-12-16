// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import java.io.IOException;
import java.io.ObjectInputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import java.io.Serializable;

@Deprecated(since = "6.0")
public class PojoInstantiator implements Instantiator, Serializable
{
    private static final CoreMessageLogger LOG;
    private transient Constructor<?> constructor;
    private final Class<?> mappedClass;
    private final transient ReflectionOptimizer.InstantiationOptimizer optimizer;
    private final boolean embeddedIdentifier;
    private final boolean isAbstract;
    
    @Deprecated(since = "6.0")
    public PojoInstantiator(final Class<?> mappedClass, final ReflectionOptimizer.InstantiationOptimizer optimizer, final boolean embeddedIdentifier) {
        this.mappedClass = mappedClass;
        this.optimizer = optimizer;
        this.embeddedIdentifier = embeddedIdentifier;
        this.isAbstract = ReflectHelper.isAbstractClass(mappedClass);
        try {
            this.constructor = ReflectHelper.getDefaultConstructor(mappedClass);
        }
        catch (final PropertyNotFoundException pnfe) {
            PojoInstantiator.LOG.noDefaultConstructor(mappedClass.getName());
            this.constructor = null;
        }
    }
    
    @Deprecated(since = "6.0")
    public PojoInstantiator(final Component component, final ReflectionOptimizer.InstantiationOptimizer optimizer) {
        this(component.getComponentClass(), optimizer);
    }
    
    @Deprecated(since = "6.0")
    public PojoInstantiator(final Class<?> componentClass, final ReflectionOptimizer.InstantiationOptimizer optimizer) {
        this.mappedClass = componentClass;
        this.isAbstract = ReflectHelper.isAbstractClass(this.mappedClass);
        this.optimizer = optimizer;
        this.embeddedIdentifier = false;
        try {
            this.constructor = ReflectHelper.getDefaultConstructor(this.mappedClass);
        }
        catch (final PropertyNotFoundException pnfe) {
            PojoInstantiator.LOG.noDefaultConstructor(this.mappedClass.getName());
            this.constructor = null;
        }
    }
    
    private void readObject(final ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        this.constructor = ReflectHelper.getDefaultConstructor(this.mappedClass);
    }
    
    @Override
    public Object instantiate() {
        if (this.isAbstract) {
            throw new InstantiationException("Cannot instantiate abstract class or interface", this.mappedClass);
        }
        if (this.optimizer != null) {
            return this.optimizer.newInstance();
        }
        if (this.constructor == null) {
            throw new InstantiationException("No default constructor for entity", this.mappedClass);
        }
        try {
            return this.applyInterception(this.constructor.newInstance((Object[])null));
        }
        catch (final Exception e) {
            throw new InstantiationException("Could not instantiate entity", this.mappedClass, e);
        }
    }
    
    protected Object applyInterception(final Object entity) {
        return entity;
    }
    
    @Override
    public Object instantiate(final Object id) {
        final boolean useEmbeddedIdentifierInstanceAsEntity = this.embeddedIdentifier && id != null && id.getClass().equals(this.mappedClass);
        return useEmbeddedIdentifierInstanceAsEntity ? id : this.instantiate();
    }
    
    @Override
    public boolean isInstance(final Object object) {
        return this.mappedClass.isInstance(object);
    }
    
    static {
        LOG = CoreLogging.messageLogger(PojoInstantiator.class.getName());
    }
}
