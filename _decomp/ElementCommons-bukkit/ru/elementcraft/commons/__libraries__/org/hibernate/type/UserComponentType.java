// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.io.Serializable;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;

public class UserComponentType<T> extends ComponentType
{
    private final CompositeUserType<T> compositeUserType;
    
    public UserComponentType(final Component component, final int[] originalPropertyOrder, final CompositeUserType<T> compositeUserType) {
        super(component, originalPropertyOrder, compositeUserType.isMutable());
        this.compositeUserType = compositeUserType;
    }
    
    @Override
    public boolean isEqual(final Object x, final Object y) throws HibernateException {
        return x == y || this.compositeUserType.equals((T)x, (T)y);
    }
    
    @Override
    public boolean isEqual(final Object x, final Object y, final SessionFactoryImplementor factory) throws HibernateException {
        return this.isEqual(x, y);
    }
    
    @Override
    public int getHashCode(final Object x) {
        return this.compositeUserType.hashCode((T)x);
    }
    
    @Override
    public int getHashCode(final Object x, final SessionFactoryImplementor factory) {
        return this.getHashCode(x);
    }
    
    @Override
    public Object deepCopy(final Object component, final SessionFactoryImplementor factory) {
        return (component == null) ? null : this.compositeUserType.deepCopy((T)component);
    }
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache) {
        return (original == null || !this.isMutable()) ? original : this.compositeUserType.replace((T)original, (T)target, owner);
    }
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache, final ForeignKeyDirection foreignKeyDirection) {
        return this.replace(original, target, session, owner, copyCache);
    }
    
    @Override
    public Serializable disassemble(final Object value, final SessionFactoryImplementor sessionFactory) throws HibernateException {
        return (value == null) ? null : this.compositeUserType.disassemble((T)value);
    }
    
    @Override
    public Serializable disassemble(final Object value, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        return this.disassemble(value, session.getFactory());
    }
    
    @Override
    public Object assemble(final Serializable object, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        return (object == null) ? null : this.compositeUserType.assemble(object, owner);
    }
    
    @Override
    public Object replacePropertyValues(final Object component, final Object[] values, final SharedSessionContractImplementor session) throws HibernateException {
        return this.instantiator(component).instantiate(() -> values, session.getSessionFactory());
    }
}
