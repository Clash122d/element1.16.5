// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyles;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyNotFoundException;
import java.lang.reflect.Method;
import java.util.Map;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ForeignKeys;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class AnyType extends AbstractType implements CompositeType, AssociationType
{
    private final TypeConfiguration typeConfiguration;
    private final Type identifierType;
    private final Type discriminatorType;
    private final boolean eager;
    private static final String[] PROPERTY_NAMES;
    private static final boolean[] NULLABILITY;
    
    public AnyType(final TypeConfiguration typeConfiguration, final Type discriminatorType, final Type identifierType, final boolean lazy) {
        this.typeConfiguration = typeConfiguration;
        this.discriminatorType = discriminatorType;
        this.identifierType = identifierType;
        this.eager = !lazy;
    }
    
    public Type getIdentifierType() {
        return this.identifierType;
    }
    
    public Type getDiscriminatorType() {
        return this.discriminatorType;
    }
    
    @Override
    public String getName() {
        return "object";
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return Object.class;
    }
    
    @Override
    public int[] getSqlTypeCodes(final Mapping mapping) throws MappingException {
        return ArrayHelper.join(this.discriminatorType.getSqlTypeCodes(mapping), this.identifierType.getSqlTypeCodes(mapping));
    }
    
    @Override
    public Object[] getPropertyValues(final Object component) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean isAnyType() {
        return true;
    }
    
    @Override
    public boolean isAssociationType() {
        return true;
    }
    
    @Override
    public boolean isComponentType() {
        return true;
    }
    
    @Override
    public boolean isEmbedded() {
        return false;
    }
    
    @Override
    public boolean isMutable() {
        return false;
    }
    
    @Override
    public Object deepCopy(final Object value, final SessionFactoryImplementor factory) {
        return value;
    }
    
    @Override
    public int compare(final Object x, final Object y) {
        throw new UnsupportedOperationException("compare() not implemented for AnyType");
    }
    
    @Override
    public int compare(final Object x, final Object y, final SessionFactoryImplementor factory) {
        if (x == null) {
            return (y == null) ? 0 : -1;
        }
        if (y == null) {
            return 1;
        }
        final Object xId = this.extractIdentifier(x, factory);
        final Object yId = this.extractIdentifier(y, factory);
        return this.getIdentifierType().compare(xId, yId);
    }
    
    private Object extractIdentifier(final Object entity, final SessionFactoryImplementor factory) {
        final EntityPersister concretePersister = this.guessEntityPersister(entity, factory);
        return (concretePersister == null) ? null : concretePersister.getIdentifier(entity, (SharedSessionContractImplementor)null);
    }
    
    private EntityPersister guessEntityPersister(final Object object, final SessionFactoryImplementor factory) {
        if (this.typeConfiguration == null) {
            return null;
        }
        String entityName = null;
        Object entity = object;
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(entity);
        if (lazyInitializer != null) {
            if (lazyInitializer.isUninitialized()) {
                entityName = lazyInitializer.getEntityName();
            }
            entity = lazyInitializer.getImplementation();
        }
        if (entityName == null) {
            final MappingMetamodelImplementor mappingMetamodel = factory.getRuntimeMetamodels().getMappingMetamodel();
            for (final EntityNameResolver resolver : mappingMetamodel.getEntityNameResolvers()) {
                entityName = resolver.resolveEntityName(entity);
                if (entityName != null) {
                    break;
                }
            }
        }
        if (entityName == null) {
            entityName = object.getClass().getName();
        }
        return factory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
    }
    
    @Override
    public boolean isSame(final Object x, final Object y) throws HibernateException {
        return x == y;
    }
    
    @Override
    public boolean isModified(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) throws HibernateException {
        if (current == null) {
            return old != null;
        }
        if (old == null) {
            return true;
        }
        final ObjectTypeCacheEntry holder = (ObjectTypeCacheEntry)old;
        final boolean[] idCheckable = new boolean[checkable.length - 1];
        System.arraycopy(checkable, 1, idCheckable, 0, idCheckable.length);
        return (checkable[0] && !holder.entityName.equals(session.bestGuessEntityName(current))) || this.identifierType.isModified(holder.id, this.getIdentifier(current, session), idCheckable, session);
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
    public boolean isDirty(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) throws HibernateException {
        return this.isDirty(old, current, session);
    }
    
    @Override
    public int getColumnSpan(final Mapping session) {
        return 2;
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, final int index, final SharedSessionContractImplementor session) throws HibernateException, SQLException {
        this.nullSafeSet(st, value, index, null, session);
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, final int index, final boolean[] settable, final SharedSessionContractImplementor session) throws HibernateException, SQLException {
        Object id;
        String entityName;
        if (value == null) {
            id = null;
            entityName = null;
        }
        else {
            entityName = session.bestGuessEntityName(value);
            id = ForeignKeys.getEntityIdentifierIfNotUnsaved(entityName, value, session);
        }
        if (settable == null || settable[0]) {
            this.discriminatorType.nullSafeSet(st, entityName, index, session);
        }
        if (settable == null) {
            this.identifierType.nullSafeSet(st, id, index + 1, session);
        }
        else {
            final boolean[] idSettable = new boolean[settable.length - 1];
            System.arraycopy(settable, 1, idSettable, 0, idSettable.length);
            this.identifierType.nullSafeSet(st, id, index + 1, idSettable, session);
        }
    }
    
    @Override
    public String toLoggableString(final Object value, final SessionFactoryImplementor factory) throws HibernateException {
        if (value == null) {
            return "null";
        }
        if (value == LazyPropertyInitializer.UNFETCHED_PROPERTY || !Hibernate.isInitialized(value)) {
            return "<uninitialized>";
        }
        final String entityName = factory.bestGuessEntityName(value);
        final EntityPersister descriptor = (entityName == null) ? null : factory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        return MessageHelper.infoString(descriptor, value, factory);
    }
    
    @Override
    public Object assemble(final Serializable cached, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        final ObjectTypeCacheEntry e = (ObjectTypeCacheEntry)cached;
        return (e == null) ? null : session.internalLoad(e.entityName, e.id, this.eager, false);
    }
    
    @Override
    public Serializable disassemble(final Object value, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        if (value == null) {
            return null;
        }
        return new ObjectTypeCacheEntry(session.bestGuessEntityName(value), ForeignKeys.getEntityIdentifierIfNotUnsaved(session.bestGuessEntityName(value), value, session));
    }
    
    @Override
    public Serializable disassemble(final Object value, final SessionFactoryImplementor sessionFactory) throws HibernateException {
        throw new UnsupportedOperationException("AnyType not supported as part of cache key!");
    }
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache) throws HibernateException {
        if (original == null) {
            return null;
        }
        final String entityName = session.bestGuessEntityName(original);
        final Object id = ForeignKeys.getEntityIdentifierIfNotUnsaved(entityName, original, session);
        return session.internalLoad(entityName, id, this.eager, false);
    }
    
    @Override
    public boolean isMethodOf(final Method method) {
        return false;
    }
    
    @Override
    public String[] getPropertyNames() {
        return AnyType.PROPERTY_NAMES;
    }
    
    @Override
    public int getPropertyIndex(final String name) {
        if (AnyType.PROPERTY_NAMES[0].equals(name)) {
            return 0;
        }
        if (AnyType.PROPERTY_NAMES[1].equals(name)) {
            return 1;
        }
        throw new PropertyNotFoundException("Could not resolve attribute '" + name + "' of any mapping (must be one of 'class', 'id')");
    }
    
    @Override
    public Object getPropertyValue(final Object component, final int i, final SharedSessionContractImplementor session) throws HibernateException {
        return (i == 0) ? session.bestGuessEntityName(component) : this.getIdentifier(component, session);
    }
    
    @Override
    public Object[] getPropertyValues(final Object component, final SharedSessionContractImplementor session) throws HibernateException {
        return new Object[] { session.bestGuessEntityName(component), this.getIdentifier(component, session) };
    }
    
    private Object getIdentifier(final Object value, final SharedSessionContractImplementor session) throws HibernateException {
        try {
            return ForeignKeys.getEntityIdentifierIfNotUnsaved(session.bestGuessEntityName(value), value, session);
        }
        catch (final TransientObjectException toe) {
            return null;
        }
    }
    
    @Override
    public void setPropertyValues(final Object component, final Object[] values) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean[] getPropertyNullability() {
        return AnyType.NULLABILITY;
    }
    
    @Override
    public boolean hasNotNullProperty() {
        return true;
    }
    
    @Override
    public boolean hasNullProperty() {
        return false;
    }
    
    @Override
    public Type[] getSubtypes() {
        return new Type[] { this.discriminatorType, this.identifierType };
    }
    
    @Override
    public CascadeStyle getCascadeStyle(final int i) {
        return CascadeStyles.NONE;
    }
    
    @Override
    public FetchMode getFetchMode(final int i) {
        return FetchMode.SELECT;
    }
    
    @Override
    public ForeignKeyDirection getForeignKeyDirection() {
        return ForeignKeyDirection.FROM_PARENT;
    }
    
    @Override
    public boolean useLHSPrimaryKey() {
        return false;
    }
    
    @Override
    public String getLHSPropertyName() {
        return null;
    }
    
    public boolean isReferenceToPrimaryKey() {
        return true;
    }
    
    @Override
    public String getRHSUniqueKeyPropertyName() {
        return null;
    }
    
    @Override
    public boolean isAlwaysDirtyChecked() {
        return false;
    }
    
    @Override
    public Joinable getAssociatedJoinable(final SessionFactoryImplementor factory) {
        throw new UnsupportedOperationException("any types do not have a unique referenced persister");
    }
    
    @Override
    public String getAssociatedEntityName(final SessionFactoryImplementor factory) {
        throw new UnsupportedOperationException("any types do not have a unique referenced persister");
    }
    
    static {
        PROPERTY_NAMES = new String[] { "class", "id" };
        NULLABILITY = new boolean[] { false, false };
    }
    
    public static final class ObjectTypeCacheEntry implements Serializable
    {
        final String entityName;
        final Object id;
        
        ObjectTypeCacheEntry(final String entityName, final Object id) {
            this.entityName = entityName;
            this.id = id;
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.entityName, this.id);
        }
        
        @Override
        public boolean equals(final Object object) {
            if (object instanceof ObjectTypeCacheEntry) {
                final ObjectTypeCacheEntry objectTypeCacheEntry = (ObjectTypeCacheEntry)object;
                return Objects.equals(objectTypeCacheEntry.entityName, this.entityName) && Objects.equals(objectTypeCacheEntry.id, this.id);
            }
            return false;
        }
    }
}
