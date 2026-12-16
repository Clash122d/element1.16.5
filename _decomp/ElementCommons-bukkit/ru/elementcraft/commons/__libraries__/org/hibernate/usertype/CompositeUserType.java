// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;

@Incubating
public interface CompositeUserType<J> extends EmbeddableInstantiator
{
    Object getPropertyValue(final J p0, final int p1) throws HibernateException;
    
    J instantiate(final ValueAccess p0, final SessionFactoryImplementor p1);
    
    Class<?> embeddable();
    
    Class<J> returnedClass();
    
    boolean equals(final J p0, final J p1);
    
    int hashCode(final J p0);
    
    J deepCopy(final J p0);
    
    boolean isMutable();
    
    Serializable disassemble(final J p0);
    
    J assemble(final Serializable p0, final Object p1);
    
    J replace(final J p0, final J p1, final Object p2);
    
    default boolean isInstance(final Object object, final SessionFactoryImplementor sessionFactory) {
        return this.returnedClass().isInstance(object);
    }
    
    default boolean isSameClass(final Object object, final SessionFactoryImplementor sessionFactory) {
        return object.getClass().equals(this.returnedClass());
    }
}
