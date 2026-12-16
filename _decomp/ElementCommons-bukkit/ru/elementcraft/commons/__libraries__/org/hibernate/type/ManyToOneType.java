// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ForeignKeys;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class ManyToOneType extends EntityType
{
    private final String propertyName;
    private final boolean ignoreNotFound;
    private final boolean isLogicalOneToOne;
    
    public ManyToOneType(final TypeConfiguration typeConfiguration, final String referencedEntityName) {
        this(typeConfiguration, referencedEntityName, false);
    }
    
    public ManyToOneType(final TypeConfiguration typeConfiguration, final String referencedEntityName, final boolean lazy) {
        this(typeConfiguration, referencedEntityName, true, null, null, lazy, true, false, false);
    }
    
    public ManyToOneType(final TypeConfiguration typeConfiguration, final String referencedEntityName, final boolean referenceToPrimaryKey, final String uniqueKeyPropertyName, final String propertyName, final boolean lazy, final boolean unwrapProxy, final boolean ignoreNotFound, final boolean isLogicalOneToOne) {
        super(typeConfiguration, referencedEntityName, referenceToPrimaryKey, uniqueKeyPropertyName, !lazy, unwrapProxy);
        this.propertyName = propertyName;
        this.ignoreNotFound = ignoreNotFound;
        this.isLogicalOneToOne = isLogicalOneToOne;
    }
    
    public ManyToOneType(final ManyToOneType original, final String superTypeEntityName) {
        super(original, superTypeEntityName);
        this.propertyName = original.propertyName;
        this.ignoreNotFound = original.ignoreNotFound;
        this.isLogicalOneToOne = original.isLogicalOneToOne;
    }
    
    public ManyToOneType(final String name, final TypeConfiguration typeConfiguration) {
        this(typeConfiguration, name);
    }
    
    @Override
    public boolean isNullable() {
        return this.ignoreNotFound;
    }
    
    @Override
    public String getPropertyName() {
        return this.propertyName;
    }
    
    @Override
    public boolean isAlwaysDirtyChecked() {
        return true;
    }
    
    @Override
    public boolean isOneToOne() {
        return false;
    }
    
    @Override
    public boolean isLogicalOneToOne() {
        return this.isLogicalOneToOne;
    }
    
    @Override
    public int getColumnSpan(final Mapping mapping) throws MappingException {
        return this.requireIdentifierOrUniqueKeyType(mapping).getColumnSpan(mapping);
    }
    
    @Override
    public int[] getSqlTypeCodes(final Mapping mapping) throws MappingException {
        return this.requireIdentifierOrUniqueKeyType(mapping).getSqlTypeCodes(mapping);
    }
    
    @Override
    public ForeignKeyDirection getForeignKeyDirection() {
        return ForeignKeyDirection.FROM_PARENT;
    }
    
    private void scheduleBatchLoadIfNeeded(final Object id, final SharedSessionContractImplementor session) throws MappingException {
        if (this.uniqueKeyPropertyName == null && id != null) {
            final EntityPersister persister = this.getAssociatedEntityPersister(session.getFactory());
            if (session.getLoadQueryInfluencers().effectivelyBatchLoadable(persister)) {
                final EntityKey entityKey = session.generateEntityKey(id, persister);
                final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
                if (!persistenceContext.containsEntity(entityKey)) {
                    persistenceContext.getBatchFetchQueue().addBatchLoadableEntityKey(entityKey);
                }
            }
        }
    }
    
    @Override
    public boolean useLHSPrimaryKey() {
        return false;
    }
    
    @Override
    public boolean isModified(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) throws HibernateException {
        if (current == null) {
            return old != null;
        }
        return old == null || this.getIdentifierOrUniqueKeyType(session.getFactory()).isDirty(old, this.getIdentifier(current, session), session);
    }
    
    @Override
    public Serializable disassemble(final Object value, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        if (value == null) {
            return null;
        }
        final Object id = ForeignKeys.getEntityIdentifierIfNotUnsaved(this.getAssociatedEntityName(), value, session);
        if (id == null) {
            throw new AssertionFailure("cannot cache a reference to an object with a null id: " + this.getAssociatedEntityName());
        }
        return this.getIdentifierType(session).disassemble(id, session, owner);
    }
    
    @Override
    public Serializable disassemble(final Object value, final SessionFactoryImplementor sessionFactory) throws HibernateException {
        if (value == null) {
            return null;
        }
        final Object id = this.getIdentifier(value, sessionFactory);
        if (id == null) {
            throw new AssertionFailure("cannot cache a reference to an object with a null id: " + this.getAssociatedEntityName());
        }
        return this.getIdentifierType(sessionFactory).disassemble(id, sessionFactory);
    }
    
    @Override
    public Object assemble(final Serializable oid, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        final Object id = this.assembleId(oid, session);
        if (id == null) {
            return null;
        }
        return this.resolveIdentifier(id, session);
    }
    
    private Object assembleId(final Serializable oid, final SharedSessionContractImplementor session) {
        return this.getIdentifierType(session).assemble(oid, session, null);
    }
    
    @Override
    public void beforeAssemble(final Serializable oid, final SharedSessionContractImplementor session) {
        this.scheduleBatchLoadIfNeeded(this.assembleId(oid, session), session);
    }
    
    @Override
    public boolean[] toColumnNullness(final Object value, final Mapping mapping) {
        final boolean[] result = new boolean[this.getColumnSpan(mapping)];
        if (value != null) {
            Arrays.fill(result, true);
        }
        return result;
    }
    
    @Override
    public boolean isDirty(final Object old, final Object current, final SharedSessionContractImplementor session) throws HibernateException {
        if (this.isSame(old, current)) {
            return false;
        }
        final Object oldid = this.getIdentifier(old, session);
        final Object newid = this.getIdentifier(current, session);
        return this.getIdentifierOrUniqueKeyType(session.getFactory()).isDirty(oldid, newid, session);
    }
    
    @Override
    public boolean isDirty(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) throws HibernateException {
        if (this.isAlwaysDirtyChecked()) {
            return this.isDirty(old, current, session);
        }
        if (this.isSame(old, current)) {
            return false;
        }
        final Object oldid = this.getIdentifier(old, session);
        final Object newid = this.getIdentifier(current, session);
        return this.getIdentifierOrUniqueKeyType(session.getFactory()).isDirty(oldid, newid, checkable, session);
    }
}
