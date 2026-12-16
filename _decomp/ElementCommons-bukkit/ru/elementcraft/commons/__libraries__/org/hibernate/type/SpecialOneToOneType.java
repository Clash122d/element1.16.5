// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ForeignKeys;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class SpecialOneToOneType extends OneToOneType
{
    public SpecialOneToOneType(final TypeConfiguration typeConfiguration, final String referencedEntityName, final ForeignKeyDirection foreignKeyType, final boolean referenceToPrimaryKey, final String uniqueKeyPropertyName, final boolean lazy, final boolean unwrapProxy, final String entityName, final String propertyName, final boolean constrained) {
        super(typeConfiguration, referencedEntityName, foreignKeyType, referenceToPrimaryKey, uniqueKeyPropertyName, lazy, unwrapProxy, entityName, propertyName, constrained);
    }
    
    public SpecialOneToOneType(final SpecialOneToOneType original, final String superTypeEntityName) {
        super(original, superTypeEntityName);
    }
    
    @Override
    public int getColumnSpan(final Mapping mapping) throws MappingException {
        return super.getIdentifierOrUniqueKeyType(mapping).getColumnSpan(mapping);
    }
    
    @Override
    public int[] getSqlTypeCodes(final Mapping mapping) throws MappingException {
        return super.getIdentifierOrUniqueKeyType(mapping).getSqlTypeCodes(mapping);
    }
    
    @Override
    public boolean useLHSPrimaryKey() {
        return false;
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
        final Object id = this.getIdentifierType(session).assemble(oid, session, null);
        if (id == null) {
            return null;
        }
        return this.resolveIdentifier(id, session);
    }
}
