// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.io.Serializable;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class OneToOneType extends EntityType
{
    private final ForeignKeyDirection foreignKeyType;
    private final String propertyName;
    private final String entityName;
    private final boolean constrained;
    
    public OneToOneType(final TypeConfiguration typeConfiguration, final String referencedEntityName, final ForeignKeyDirection foreignKeyType, final boolean referenceToPrimaryKey, final String uniqueKeyPropertyName, final boolean lazy, final boolean unwrapProxy, final String entityName, final String propertyName, final boolean constrained) {
        super(typeConfiguration, referencedEntityName, referenceToPrimaryKey, uniqueKeyPropertyName, !lazy, unwrapProxy);
        this.foreignKeyType = foreignKeyType;
        this.propertyName = propertyName;
        this.entityName = entityName;
        this.constrained = constrained;
    }
    
    public OneToOneType(final OneToOneType original, final String superTypeEntityName) {
        super(original, superTypeEntityName);
        this.foreignKeyType = original.foreignKeyType;
        this.propertyName = original.propertyName;
        this.entityName = original.entityName;
        this.constrained = original.constrained;
    }
    
    @Override
    public String getPropertyName() {
        return this.propertyName;
    }
    
    public boolean isNull(final Object owner, final SharedSessionContractImplementor session) {
        if (this.propertyName != null) {
            final EntityPersister ownerPersister = session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(this.entityName);
            final Object id = session.getContextEntityIdentifier(owner);
            final EntityKey entityKey = session.generateEntityKey(id, ownerPersister);
            return session.getPersistenceContextInternal().isPropertyNull(entityKey, this.getPropertyName());
        }
        return false;
    }
    
    @Override
    public int getColumnSpan(final Mapping session) throws MappingException {
        return 0;
    }
    
    @Override
    public int[] getSqlTypeCodes(final Mapping session) throws MappingException {
        return ArrayHelper.EMPTY_INT_ARRAY;
    }
    
    @Override
    public boolean[] toColumnNullness(final Object value, final Mapping mapping) {
        return ArrayHelper.EMPTY_BOOLEAN_ARRAY;
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, final int index, final boolean[] settable, final SharedSessionContractImplementor session) {
    }
    
    @Override
    public boolean isOneToOne() {
        return true;
    }
    
    @Override
    public boolean isDirty(final Object old, final Object current, final SharedSessionContractImplementor session) {
        return false;
    }
    
    @Override
    public boolean isDirty(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) {
        return false;
    }
    
    @Override
    public boolean isModified(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) {
        return false;
    }
    
    @Override
    public ForeignKeyDirection getForeignKeyDirection() {
        return this.foreignKeyType;
    }
    
    @Override
    public boolean isNullable() {
        return !this.constrained;
    }
    
    @Override
    public boolean useLHSPrimaryKey() {
        return true;
    }
    
    @Override
    public Serializable disassemble(final Object value, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        return null;
    }
    
    @Override
    public Serializable disassemble(final Object value, final SessionFactoryImplementor sessionFactory) throws HibernateException {
        return null;
    }
    
    @Override
    public Object assemble(final Serializable oid, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        return this.resolve(session.getContextEntityIdentifier(owner), session, owner);
    }
    
    @Override
    public boolean isAlwaysDirtyChecked() {
        return false;
    }
}
