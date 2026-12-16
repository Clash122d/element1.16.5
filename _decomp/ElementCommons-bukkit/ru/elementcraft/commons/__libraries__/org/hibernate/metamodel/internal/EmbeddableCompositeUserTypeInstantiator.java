// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;

public class EmbeddableCompositeUserTypeInstantiator implements EmbeddableInstantiator
{
    private final CompositeUserType<Object> userType;
    
    public EmbeddableCompositeUserTypeInstantiator(final CompositeUserType<Object> userType) {
        this.userType = userType;
    }
    
    @Override
    public Object instantiate(final ValueAccess valuesAccess, final SessionFactoryImplementor sessionFactory) {
        return this.userType.instantiate(valuesAccess, sessionFactory);
    }
    
    @Override
    public boolean isInstance(final Object object, final SessionFactoryImplementor sessionFactory) {
        return this.userType.returnedClass().isInstance(object);
    }
    
    @Override
    public boolean isSameClass(final Object object, final SessionFactoryImplementor sessionFactory) {
        return object.getClass().equals(this.userType.returnedClass());
    }
}
