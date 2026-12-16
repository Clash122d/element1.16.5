// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.Map;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;

public abstract class AbstractType implements Type
{
    @Deprecated(forRemoval = true)
    protected static final Size LEGACY_DICTATED_SIZE;
    @Deprecated(forRemoval = true)
    protected static final Size LEGACY_DEFAULT_SIZE;
    
    @Override
    public boolean isAssociationType() {
        return false;
    }
    
    @Override
    public boolean isCollectionType() {
        return false;
    }
    
    @Override
    public boolean isComponentType() {
        return false;
    }
    
    @Override
    public boolean isEntityType() {
        return false;
    }
    
    @Override
    public int compare(final Object x, final Object y) {
        return ((Comparable)x).compareTo(y);
    }
    
    @Override
    public Serializable disassemble(final Object value, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        return (value == null) ? null : ((Serializable)this.deepCopy(value, session.getFactory()));
    }
    
    @Override
    public Serializable disassemble(final Object value, final SessionFactoryImplementor sessionFactory) throws HibernateException {
        return (value == null) ? null : ((Serializable)this.deepCopy(value, sessionFactory));
    }
    
    @Override
    public Object assemble(final Serializable cached, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        return (cached == null) ? null : this.deepCopy(cached, session.getFactory());
    }
    
    @Override
    public boolean isDirty(final Object old, final Object current, final SharedSessionContractImplementor session) throws HibernateException {
        return !this.isSame(old, current);
    }
    
    @Override
    public boolean isAnyType() {
        return false;
    }
    
    @Override
    public boolean isModified(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) throws HibernateException {
        return this.isDirty(old, current, session);
    }
    
    @Override
    public boolean isSame(final Object x, final Object y) throws HibernateException {
        return this.isEqual(x, y);
    }
    
    @Override
    public boolean isEqual(final Object x, final Object y) {
        return Objects.equals(x, y);
    }
    
    @Override
    public int getHashCode(final Object x) {
        return x.hashCode();
    }
    
    @Override
    public boolean isEqual(final Object x, final Object y, final SessionFactoryImplementor factory) {
        return this.isEqual(x, y);
    }
    
    @Override
    public int getHashCode(final Object x, final SessionFactoryImplementor factory) {
        return this.getHashCode(x);
    }
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache, final ForeignKeyDirection foreignKeyDirection) throws HibernateException {
        return this.needsReplacement(foreignKeyDirection) ? this.replace(original, target, session, owner, copyCache) : target;
    }
    
    private boolean needsReplacement(final ForeignKeyDirection foreignKeyDirection) {
        if (this instanceof CollectionType || this instanceof OneToOneType) {
            final AssociationType associationType = (AssociationType)this;
            return associationType.getForeignKeyDirection() == foreignKeyDirection;
        }
        return ForeignKeyDirection.FROM_PARENT == foreignKeyDirection;
    }
    
    @Override
    public void beforeAssemble(final Serializable cached, final SharedSessionContractImplementor session) {
    }
    
    static {
        LEGACY_DICTATED_SIZE = new Size();
        LEGACY_DEFAULT_SIZE = new Size(19, 2, 255L);
    }
}
