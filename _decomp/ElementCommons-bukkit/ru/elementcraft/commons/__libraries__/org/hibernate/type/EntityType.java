// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityUniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.UniqueKeyLoadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ForeignKeys;
import java.util.Map;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public abstract class EntityType extends AbstractType implements AssociationType
{
    private final TypeConfiguration typeConfiguration;
    private final String associatedEntityName;
    protected final String uniqueKeyPropertyName;
    private final boolean eager;
    private final boolean unwrapProxy;
    private final boolean referenceToPrimaryKey;
    private transient volatile Type associatedIdentifierType;
    private transient volatile EntityPersister associatedEntityPersister;
    private transient Class<?> returnedClass;
    
    protected EntityType(final TypeConfiguration typeConfiguration, final String entityName, final boolean referenceToPrimaryKey, final String uniqueKeyPropertyName, final boolean eager, final boolean unwrapProxy) {
        this.typeConfiguration = typeConfiguration;
        this.associatedEntityName = entityName;
        this.uniqueKeyPropertyName = uniqueKeyPropertyName;
        this.eager = eager;
        this.unwrapProxy = unwrapProxy;
        this.referenceToPrimaryKey = referenceToPrimaryKey;
    }
    
    protected EntityType(final EntityType original, final String superTypeEntityName) {
        this.typeConfiguration = original.typeConfiguration;
        this.associatedEntityName = superTypeEntityName;
        this.uniqueKeyPropertyName = original.uniqueKeyPropertyName;
        this.eager = original.eager;
        this.unwrapProxy = original.unwrapProxy;
        this.referenceToPrimaryKey = original.referenceToPrimaryKey;
    }
    
    protected TypeConfiguration scope() {
        return this.typeConfiguration;
    }
    
    @Override
    public boolean isAssociationType() {
        return true;
    }
    
    @Override
    public final boolean isEntityType() {
        return true;
    }
    
    @Override
    public boolean isMutable() {
        return false;
    }
    
    @Override
    public String toString() {
        return this.getClass().getName() + "(" + this.getAssociatedEntityName();
    }
    
    @Override
    public String getName() {
        return this.associatedEntityName;
    }
    
    public boolean isReferenceToPrimaryKey() {
        return this.referenceToPrimaryKey;
    }
    
    @Override
    public String getRHSUniqueKeyPropertyName() {
        return this.referenceToPrimaryKey ? null : this.uniqueKeyPropertyName;
    }
    
    @Override
    public String getLHSPropertyName() {
        return null;
    }
    
    public String getPropertyName() {
        return null;
    }
    
    public final String getAssociatedEntityName() {
        return this.associatedEntityName;
    }
    
    @Override
    public String getAssociatedEntityName(final SessionFactoryImplementor factory) {
        return this.getAssociatedEntityName();
    }
    
    @Override
    public Joinable getAssociatedJoinable(final SessionFactoryImplementor factory) throws MappingException {
        return (Joinable)this.getAssociatedEntityPersister(factory);
    }
    
    @Override
    public final Class<?> getReturnedClass() {
        if (this.returnedClass == null) {
            this.returnedClass = this.determineAssociatedEntityClass();
        }
        return this.returnedClass;
    }
    
    private Class<?> determineAssociatedEntityClass() {
        final String entityName = this.getAssociatedEntityName();
        try {
            return ReflectHelper.classForName(entityName);
        }
        catch (final ClassNotFoundException cnfe) {
            return this.typeConfiguration.entityClassForEntityName(entityName);
        }
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, final int index, final boolean[] settable, final SharedSessionContractImplementor session) throws SQLException {
        if (settable.length > 0) {
            this.requireIdentifierOrUniqueKeyType(session.getFactory()).nullSafeSet(st, this.getIdentifier(value, session), index, settable, session);
        }
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, final int index, final SharedSessionContractImplementor session) throws SQLException {
        this.requireIdentifierOrUniqueKeyType(session.getFactory()).nullSafeSet(st, this.getIdentifier(value, session), index, session);
    }
    
    @Override
    public final boolean isSame(final Object x, final Object y) {
        return x == y;
    }
    
    @Override
    public int compare(final Object x, final Object y) {
        throw new UnsupportedOperationException("compare() not implemented for EntityType");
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
        return this.getIdentifierType(factory).compare(xId, yId, factory);
    }
    
    private Object extractIdentifier(final Object entity, final SessionFactoryImplementor factory) {
        final EntityPersister concretePersister = this.getAssociatedEntityPersister(factory);
        return (concretePersister == null) ? null : concretePersister.getIdentifier(entity, (SharedSessionContractImplementor)null);
    }
    
    @Override
    public Object deepCopy(final Object value, final SessionFactoryImplementor factory) {
        return value;
    }
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache) throws HibernateException {
        if (original == null) {
            return null;
        }
        final Object cached = copyCache.get(original);
        if (cached != null) {
            return cached;
        }
        if (original == target) {
            return target;
        }
        if (session.getContextEntityIdentifier(original) == null && ForeignKeys.isTransient(this.associatedEntityName, original, Boolean.FALSE, session)) {
            if (copyCache.containsValue(original)) {
                return original;
            }
            final Object copy = session.getEntityPersister(this.associatedEntityName, original).instantiate(null, session);
            copyCache.put(original, copy);
            return copy;
        }
        else {
            Object id = this.getIdentifier(original, session);
            if (id == null) {
                throw new AssertionFailure("non-transient entity has a null id: " + original.getClass().getName());
            }
            id = this.getIdentifierOrUniqueKeyType(session.getFactory()).replace(id, null, session, owner, copyCache);
            return this.resolve(id, session, owner);
        }
    }
    
    @Override
    public int getHashCode(final Object x, final SessionFactoryImplementor factory) {
        final EntityPersister persister = this.getAssociatedEntityPersister(factory);
        if (this.isReferenceToPrimaryKey()) {
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(x);
            Object id;
            if (lazyInitializer != null) {
                id = lazyInitializer.getInternalIdentifier();
            }
            else {
                final Class<?> mappedClass = persister.getMappedClass();
                if (mappedClass.isInstance(x)) {
                    id = persister.getIdentifier(x, (SharedSessionContractImplementor)null);
                }
                else {
                    id = x;
                }
            }
            return persister.getIdentifierType().getHashCode(id, factory);
        }
        assert this.uniqueKeyPropertyName != null;
        final Type keyType = persister.getPropertyType(this.uniqueKeyPropertyName);
        Object uniqueKey;
        if (keyType.getReturnedClass().isInstance(x)) {
            uniqueKey = x;
        }
        else {
            uniqueKey = persister.getPropertyValue(x, this.uniqueKeyPropertyName);
        }
        return keyType.getHashCode(uniqueKey, factory);
    }
    
    @Override
    public boolean isEqual(final Object x, final Object y, final SessionFactoryImplementor factory) {
        if (x == null || y == null) {
            return x == y;
        }
        if (x == y) {
            return true;
        }
        final EntityPersister persister = this.getAssociatedEntityPersister(factory);
        if (this.isReferenceToPrimaryKey()) {
            final Class<?> mappedClass = persister.getMappedClass();
            final LazyInitializer lazyInitializerX = HibernateProxy.extractLazyInitializer(x);
            Object xid;
            if (lazyInitializerX != null) {
                xid = lazyInitializerX.getInternalIdentifier();
            }
            else if (mappedClass.isInstance(x)) {
                xid = persister.getIdentifier(x, (SharedSessionContractImplementor)null);
            }
            else {
                xid = x;
            }
            final LazyInitializer lazyInitializerY = HibernateProxy.extractLazyInitializer(y);
            Object yid;
            if (lazyInitializerY != null) {
                yid = lazyInitializerY.getInternalIdentifier();
            }
            else if (mappedClass.isInstance(y)) {
                yid = persister.getIdentifier(y, (SharedSessionContractImplementor)null);
            }
            else {
                yid = y;
            }
            return xid == yid || persister.getIdentifierType().isEqual(xid, yid, factory);
        }
        assert this.uniqueKeyPropertyName != null;
        final Type keyType = persister.getPropertyType(this.uniqueKeyPropertyName);
        Object xUniqueKey;
        if (keyType.getReturnedClass().isInstance(x)) {
            xUniqueKey = x;
        }
        else {
            xUniqueKey = persister.getPropertyValue(x, this.uniqueKeyPropertyName);
        }
        Object yUniqueKey;
        if (keyType.getReturnedClass().isInstance(y)) {
            yUniqueKey = y;
        }
        else {
            yUniqueKey = persister.getPropertyValue(y, this.uniqueKeyPropertyName);
        }
        return xUniqueKey == yUniqueKey || keyType.isEqual(xUniqueKey, yUniqueKey, factory);
    }
    
    protected Object resolve(final Object value, final SharedSessionContractImplementor session, final Object owner) {
        if (value != null && !this.isNull(owner, session)) {
            if (this.isReferenceToPrimaryKey()) {
                return this.resolveIdentifier(value, session, null);
            }
            if (this.uniqueKeyPropertyName != null) {
                return this.loadByUniqueKey(this.getAssociatedEntityName(), this.uniqueKeyPropertyName, value, session);
            }
        }
        return null;
    }
    
    public boolean isEager(final Boolean overridingEager) {
        return (overridingEager != null) ? overridingEager : this.eager;
    }
    
    public EntityPersister getAssociatedEntityPersister(final SessionFactoryImplementor factory) {
        final EntityPersister persister = this.associatedEntityPersister;
        if (persister == null) {
            return this.associatedEntityPersister = factory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(this.getAssociatedEntityName());
        }
        return persister;
    }
    
    protected final Object getIdentifier(Object value, final SharedSessionContractImplementor session) throws HibernateException {
        if (this.isReferenceToIdentifierProperty()) {
            return ForeignKeys.getEntityIdentifierIfNotUnsaved(this.getAssociatedEntityName(), value, session);
        }
        if (value == null) {
            return null;
        }
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(value);
        if (lazyInitializer != null) {
            value = lazyInitializer.getImplementation();
        }
        else if (ManagedTypeHelper.isPersistentAttributeInterceptable(value)) {
            final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(value).$$_hibernate_getInterceptor();
            if (interceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                ((EnhancementAsProxyLazinessInterceptor)interceptor).forceInitialize(value, null);
            }
        }
        final EntityPersister entityPersister = this.getAssociatedEntityPersister(session.getFactory());
        final Object propertyValue = entityPersister.getPropertyValue(value, this.uniqueKeyPropertyName);
        final Type type = entityPersister.getPropertyType(this.uniqueKeyPropertyName);
        if (type instanceof EntityType) {
            return ((EntityType)type).getIdentifier(propertyValue, session);
        }
        return propertyValue;
    }
    
    protected final Object getIdentifier(final Object value, final SessionFactoryImplementor sessionFactory) throws HibernateException {
        if (this.isReferenceToIdentifierProperty()) {
            return this.getAssociatedEntityPersister(sessionFactory).getIdentifierMapping().getIdentifier(value);
        }
        if (value == null) {
            return null;
        }
        final EntityPersister entityPersister = this.getAssociatedEntityPersister(sessionFactory);
        final Object propertyValue = entityPersister.getPropertyValue(value, this.uniqueKeyPropertyName);
        final Type type = entityPersister.getPropertyType(this.uniqueKeyPropertyName);
        if (type instanceof EntityType) {
            return ((EntityType)type).getIdentifier(propertyValue, sessionFactory);
        }
        return propertyValue;
    }
    
    @Override
    public String toLoggableString(final Object value, final SessionFactoryImplementor factory) {
        if (value == null) {
            return "null";
        }
        final EntityPersister persister = this.getAssociatedEntityPersister(factory);
        if (!persister.isInstance(value) && persister.getIdentifierType().getReturnedClass().isInstance(value)) {
            return this.associatedEntityName + "#" + value;
        }
        final StringBuilder result = new StringBuilder().append(this.associatedEntityName);
        if (persister.hasIdentifierProperty()) {
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(value);
            Object id;
            if (lazyInitializer != null) {
                id = lazyInitializer.getInternalIdentifier();
            }
            else {
                id = persister.getIdentifier(value, (SharedSessionContractImplementor)null);
            }
            result.append('#').append(persister.getIdentifierType().toLoggableString(id, factory));
        }
        return result.toString();
    }
    
    public abstract boolean isOneToOne();
    
    public boolean isLogicalOneToOne() {
        return this.isOneToOne();
    }
    
    Type getIdentifierType(final Mapping factory) {
        final Type type = this.associatedIdentifierType;
        if (type == null) {
            return this.associatedIdentifierType = factory.getIdentifierType(this.getAssociatedEntityName());
        }
        return type;
    }
    
    Type getIdentifierType(final SharedSessionContractImplementor session) {
        final Type type = this.associatedIdentifierType;
        if (type == null) {
            return this.associatedIdentifierType = this.getIdentifierType(session.getFactory());
        }
        return type;
    }
    
    public final Type getIdentifierOrUniqueKeyType(final Mapping factory) throws MappingException {
        if (this.isReferenceToIdentifierProperty()) {
            return this.getIdentifierType(factory);
        }
        final Type type = factory.getReferencedPropertyType(this.getAssociatedEntityName(), this.uniqueKeyPropertyName);
        if (type instanceof EntityType) {
            return ((EntityType)type).getIdentifierOrUniqueKeyType(factory);
        }
        return type;
    }
    
    public final String getIdentifierOrUniqueKeyPropertyName(final Mapping factory) throws MappingException {
        return this.isReferenceToIdentifierProperty() ? factory.getIdentifierPropertyName(this.getAssociatedEntityName()) : this.uniqueKeyPropertyName;
    }
    
    public boolean isReferenceToIdentifierProperty() {
        return this.isReferenceToPrimaryKey() || this.uniqueKeyPropertyName == null;
    }
    
    public abstract boolean isNullable();
    
    protected final Object resolveIdentifier(final Object id, final SharedSessionContractImplementor session, final Boolean overridingEager) throws HibernateException {
        final boolean isProxyUnwrapEnabled = this.unwrapProxy && this.getAssociatedEntityPersister(session.getFactory()).isInstrumented();
        final boolean isEager = this.isEager(overridingEager);
        final String entityName = isEager ? this.getAssociatedEntityName() : this.getAssociatedEntityPersister(session.getFactory()).resolveConcreteProxyTypeForId(id, session).getEntityName();
        final Object proxyOrEntity = session.internalLoad(entityName, id, isEager, this.isNullable());
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(proxyOrEntity);
        if (lazyInitializer != null) {
            lazyInitializer.setUnwrap(isProxyUnwrapEnabled);
        }
        return proxyOrEntity;
    }
    
    protected final Object resolveIdentifier(final Object id, final SharedSessionContractImplementor session) throws HibernateException {
        return this.resolveIdentifier(id, session, null);
    }
    
    protected boolean isNull(final Object owner, final SharedSessionContractImplementor session) {
        return false;
    }
    
    public Object loadByUniqueKey(final String entityName, final String uniqueKeyPropertyName, final Object key, final SharedSessionContractImplementor session) throws HibernateException {
        final SessionFactoryImplementor factory = session.getFactory();
        final UniqueKeyLoadable persister = (UniqueKeyLoadable)factory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        final EntityUniqueKey euk = new EntityUniqueKey(entityName, uniqueKeyPropertyName, key, this.getIdentifierOrUniqueKeyType(factory), session.getFactory());
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        Object result = persistenceContext.getEntity(euk);
        if (result == null) {
            result = persister.loadByUniqueKey(uniqueKeyPropertyName, key, session);
            if (result != null) {
                persistenceContext.addEntity(euk, result);
            }
        }
        return (result == null) ? null : persistenceContext.proxyFor(result);
    }
    
    protected Type requireIdentifierOrUniqueKeyType(final Mapping mapping) {
        final Type fkTargetType = this.getIdentifierOrUniqueKeyType(mapping);
        if (fkTargetType == null) {
            throw new MappingException("Unable to determine FK target Type for many-to-one or one-to-one mapping: referenced-entity-name=[" + this.getAssociatedEntityName() + "], referenced-entity-attribute-name=[" + this.getLHSPropertyName());
        }
        return fkTargetType;
    }
}
