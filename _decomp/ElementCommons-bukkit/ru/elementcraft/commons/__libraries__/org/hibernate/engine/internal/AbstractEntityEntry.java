// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.io.IOException;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CachedNaturalIdValueSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.TypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.CustomEntityDirtinessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ManagedEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SelfDirtinessTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntryExtraState;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ImmutableBitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import java.io.Serializable;

public abstract class AbstractEntityEntry implements Serializable, EntityEntry
{
    protected final Object id;
    protected Object[] loadedState;
    protected Object version;
    protected final EntityPersister persister;
    protected transient EntityKey cachedEntityKey;
    protected final transient Object rowId;
    protected final transient PersistenceContext persistenceContext;
    protected transient ImmutableBitSet maybeLazySet;
    protected EntityEntryExtraState next;
    private transient int compressedState;
    
    public AbstractEntityEntry(final Status status, final Object[] loadedState, final Object rowId, final Object id, final Object version, final LockMode lockMode, final boolean existsInDatabase, final EntityPersister persister, final boolean disableVersionIncrement, final PersistenceContext persistenceContext) {
        this.setCompressedValue(EnumState.STATUS, status);
        this.setCompressedValue(EnumState.PREVIOUS_STATUS, null);
        if (status != Status.READ_ONLY) {
            this.loadedState = loadedState;
        }
        this.id = id;
        this.rowId = rowId;
        this.setCompressedValue(BooleanState.EXISTS_IN_DATABASE, existsInDatabase);
        this.version = version;
        this.setCompressedValue(EnumState.LOCK_MODE, lockMode);
        this.setCompressedValue(BooleanState.IS_BEING_REPLICATED, disableVersionIncrement);
        this.persister = persister;
        this.persistenceContext = persistenceContext;
    }
    
    protected AbstractEntityEntry(final SessionFactoryImplementor factory, final String entityName, final Object id, final Status status, final Status previousStatus, final Object[] loadedState, final Object[] deletedState, final Object version, final LockMode lockMode, final boolean existsInDatabase, final boolean isBeingReplicated, final PersistenceContext persistenceContext) {
        this.persister = ((factory == null) ? null : factory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName));
        this.id = id;
        this.setCompressedValue(EnumState.STATUS, status);
        this.setCompressedValue(EnumState.PREVIOUS_STATUS, previousStatus);
        this.loadedState = loadedState;
        this.setDeletedState(deletedState);
        this.version = version;
        this.setCompressedValue(EnumState.LOCK_MODE, lockMode);
        this.setCompressedValue(BooleanState.EXISTS_IN_DATABASE, existsInDatabase);
        this.setCompressedValue(BooleanState.IS_BEING_REPLICATED, isBeingReplicated);
        this.rowId = null;
        this.persistenceContext = persistenceContext;
    }
    
    @Override
    public LockMode getLockMode() {
        return this.getCompressedValue(EnumState.LOCK_MODE);
    }
    
    @Override
    public void setLockMode(final LockMode lockMode) {
        this.setCompressedValue(EnumState.LOCK_MODE, lockMode);
    }
    
    @Override
    public Status getStatus() {
        return this.getCompressedValue(EnumState.STATUS);
    }
    
    private Status getPreviousStatus() {
        return this.getCompressedValue(EnumState.PREVIOUS_STATUS);
    }
    
    @Override
    public void setStatus(final Status status) {
        if (status == Status.READ_ONLY) {
            this.loadedState = null;
        }
        final Status currentStatus = this.getStatus();
        if (currentStatus != status) {
            this.setCompressedValue(EnumState.PREVIOUS_STATUS, currentStatus);
            this.setCompressedValue(EnumState.STATUS, status);
        }
    }
    
    @Override
    public final Object getId() {
        return this.id;
    }
    
    @Override
    public final Object[] getLoadedState() {
        return this.loadedState;
    }
    
    @Override
    public Object[] getDeletedState() {
        final EntityEntryExtraStateHolder extra = this.getExtraState(EntityEntryExtraStateHolder.class);
        return (Object[])((extra == null) ? null : extra.getDeletedState());
    }
    
    @Override
    public void setDeletedState(final Object[] deletedState) {
        final EntityEntryExtraStateHolder existingExtra = this.getExtraState(EntityEntryExtraStateHolder.class);
        if (existingExtra != null) {
            existingExtra.setDeletedState(deletedState);
        }
        else if (deletedState != null) {
            final EntityEntryExtraStateHolder newExtra = new EntityEntryExtraStateHolder();
            newExtra.setDeletedState(deletedState);
            this.addExtraState(newExtra);
        }
    }
    
    @Override
    public boolean isExistsInDatabase() {
        return this.getCompressedValue(BooleanState.EXISTS_IN_DATABASE);
    }
    
    @Override
    public final Object getVersion() {
        return this.version;
    }
    
    @Override
    public void postInsert(final Object version) {
        this.version = version;
    }
    
    @Override
    public final EntityPersister getPersister() {
        return this.persister;
    }
    
    @Override
    public EntityKey getEntityKey() {
        if (this.cachedEntityKey == null) {
            if (this.getId() == null) {
                throw new IllegalStateException("cannot generate an EntityKey when id is null.");
            }
            this.cachedEntityKey = new EntityKey(this.getId(), this.getPersister());
        }
        return this.cachedEntityKey;
    }
    
    @Override
    public String getEntityName() {
        return (this.persister == null) ? null : this.persister.getEntityName();
    }
    
    @Override
    public boolean isBeingReplicated() {
        return this.getCompressedValue(BooleanState.IS_BEING_REPLICATED);
    }
    
    @Override
    public Object getRowId() {
        return this.rowId;
    }
    
    @Override
    public void postUpdate(final Object entity, final Object[] updatedState, final Object nextVersion) {
        this.loadedState = updatedState;
        this.setLockMode(LockMode.WRITE);
        if (this.persister.isVersioned()) {
            this.version = nextVersion;
            this.persister.setValue(entity, this.persister.getVersionProperty(), nextVersion);
        }
        ManagedTypeHelper.processIfSelfDirtinessTracker(entity, AbstractEntityEntry::clearDirtyAttributes);
        ManagedTypeHelper.processIfManagedEntity(entity, AbstractEntityEntry::useTracker);
        final SharedSessionContractImplementor session = this.getPersistenceContext().getSession();
        session.getFactory().getCustomEntityDirtinessStrategy().resetDirty(entity, this.persister, session.asSessionImplementor());
    }
    
    private static void clearDirtyAttributes(final SelfDirtinessTracker entity) {
        entity.$$_hibernate_clearDirtyAttributes();
    }
    
    private static void useTracker(final ManagedEntity entity) {
        entity.$$_hibernate_setUseTracker(true);
    }
    
    @Override
    public void postDelete() {
        this.setCompressedValue(EnumState.PREVIOUS_STATUS, this.getStatus());
        this.setCompressedValue(EnumState.STATUS, Status.GONE);
        this.setCompressedValue(BooleanState.EXISTS_IN_DATABASE, false);
    }
    
    @Override
    public void postInsert(final Object[] insertedState) {
        this.setCompressedValue(BooleanState.EXISTS_IN_DATABASE, true);
    }
    
    @Override
    public boolean isNullifiable(final boolean earlyInsert, final SharedSessionContractImplementor session) {
        if (this.getStatus() == Status.SAVING) {
            return true;
        }
        if (earlyInsert) {
            return !this.isExistsInDatabase();
        }
        return session.getPersistenceContextInternal().containsNullifiableEntityKey(this::getEntityKey);
    }
    
    @Override
    public Object getLoadedValue(final String propertyName) {
        if (this.loadedState == null || propertyName == null) {
            return null;
        }
        final int index = this.propertyIndex(propertyName);
        return (index < 0) ? null : this.loadedState[index];
    }
    
    private int propertyIndex(final String propertyName) {
        final AttributeMapping attributeMapping = this.persister.findAttributeMapping(propertyName);
        return (attributeMapping != null) ? attributeMapping.getStateArrayPosition() : -1;
    }
    
    @Override
    public void overwriteLoadedStateCollectionValue(final String propertyName, final PersistentCollection<?> collection) {
        if (this.getStatus() != Status.READ_ONLY) {
            assert propertyName != null;
            assert this.loadedState != null;
            this.loadedState[this.propertyIndex(propertyName)] = collection;
        }
    }
    
    @Override
    public boolean requiresDirtyCheck(final Object entity) {
        return this.isModifiableEntity() && !this.isUnequivocallyNonDirty(entity);
    }
    
    private boolean isUnequivocallyNonDirty(final Object entity) {
        if (ManagedTypeHelper.isSelfDirtinessTracker(entity)) {
            boolean uninitializedProxy;
            if (ManagedTypeHelper.isPersistentAttributeInterceptable(entity)) {
                final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(entity).$$_hibernate_getInterceptor();
                if (interceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                    final EnhancementAsProxyLazinessInterceptor enhancementAsProxyLazinessInterceptor = (EnhancementAsProxyLazinessInterceptor)interceptor;
                    return !enhancementAsProxyLazinessInterceptor.hasWrittenFieldNames();
                }
                uninitializedProxy = false;
            }
            else {
                uninitializedProxy = (ManagedTypeHelper.isHibernateProxy(entity) && HibernateProxy.extractLazyInitializer(entity).isUninitialized());
            }
            return uninitializedProxy || (!this.persister.hasCollections() && !this.persister.hasMutableProperties() && !ManagedTypeHelper.asSelfDirtinessTracker(entity).$$_hibernate_hasDirtyAttributes() && ManagedTypeHelper.asManagedEntity(entity).$$_hibernate_useTracker());
        }
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(entity)) {
            final PersistentAttributeInterceptor interceptor2 = ManagedTypeHelper.asPersistentAttributeInterceptable(entity).$$_hibernate_getInterceptor();
            if (interceptor2 instanceof EnhancementAsProxyLazinessInterceptor) {
                return true;
            }
        }
        final SessionImplementor session = this.getPersistenceContext().getSession().asSessionImplementor();
        final CustomEntityDirtinessStrategy customEntityDirtinessStrategy = session.getFactory().getCustomEntityDirtinessStrategy();
        return customEntityDirtinessStrategy.canDirtyCheck(entity, this.getPersister(), session) && !customEntityDirtinessStrategy.isDirty(entity, this.getPersister(), session);
    }
    
    @Override
    public boolean isModifiableEntity() {
        final Status status = this.getStatus();
        final Status previousStatus = this.getPreviousStatus();
        return this.persister.isMutable() && status != Status.READ_ONLY && (status != Status.DELETED || previousStatus != Status.READ_ONLY);
    }
    
    @Override
    public void forceLocked(final Object entity, final Object nextVersion) {
        this.version = nextVersion;
        this.loadedState[this.persister.getVersionProperty()] = this.version;
        this.setLockMode(LockMode.PESSIMISTIC_FORCE_INCREMENT);
        this.persister.setValue(entity, this.getPersister().getVersionProperty(), nextVersion);
    }
    
    @Override
    public boolean isReadOnly() {
        final Status status = this.getStatus();
        if (status != Status.MANAGED && status != Status.READ_ONLY) {
            throw new HibernateException("instance was not in a valid state");
        }
        return status == Status.READ_ONLY;
    }
    
    @Override
    public void setReadOnly(final boolean readOnly, final Object entity) {
        if (readOnly != this.isReadOnly()) {
            if (readOnly) {
                this.setStatus(Status.READ_ONLY);
                this.loadedState = null;
            }
            else {
                if (!this.persister.isMutable()) {
                    throw new IllegalStateException("Cannot make an entity of immutable type '" + this.persister.getEntityName() + "' modifiable");
                }
                this.setStatus(Status.MANAGED);
                TypeHelper.deepCopy(this.loadedState = this.persister.getValues(entity), this.persister.getPropertyTypes(), this.persister.getPropertyCheckability(), this.loadedState, this.getPersistenceContext().getSession());
                if (this.persister.hasNaturalIdentifier()) {
                    this.getPersistenceContext().getNaturalIdResolutions().manageLocalResolution(this.id, this.persister.getNaturalIdMapping().extractNaturalIdFromEntityState(this.loadedState), this.persister, CachedNaturalIdValueSource.LOAD);
                }
            }
        }
    }
    
    @Override
    public ImmutableBitSet getMaybeLazySet() {
        return this.maybeLazySet;
    }
    
    @Override
    public void setMaybeLazySet(final ImmutableBitSet maybeLazySet) {
        this.maybeLazySet = maybeLazySet;
    }
    
    @Override
    public String toString() {
        return "EntityEntry" + MessageHelper.infoString(this.getPersister().getEntityName(), this.id) + "(" + this.getStatus();
    }
    
    @Override
    public void serialize(final ObjectOutputStream oos) throws IOException {
        final Status previousStatus = this.getPreviousStatus();
        oos.writeObject(this.getEntityName());
        oos.writeObject(this.id);
        oos.writeObject(this.getStatus().name());
        oos.writeObject((previousStatus == null) ? "" : previousStatus.name());
        oos.writeObject(this.loadedState);
        oos.writeObject(this.getDeletedState());
        oos.writeObject(this.version);
        oos.writeObject(this.getLockMode().toString());
        oos.writeBoolean(this.isExistsInDatabase());
        oos.writeBoolean(this.isBeingReplicated());
    }
    
    @Override
    public void addExtraState(final EntityEntryExtraState extraState) {
        if (this.next == null) {
            this.next = extraState;
        }
        else {
            this.next.addExtraState(extraState);
        }
    }
    
    @Override
    public <T extends EntityEntryExtraState> T getExtraState(final Class<T> extraStateType) {
        if (this.next == null) {
            return null;
        }
        if (extraStateType.isAssignableFrom(this.next.getClass())) {
            return (T)this.next;
        }
        return this.next.getExtraState(extraStateType);
    }
    
    public PersistenceContext getPersistenceContext() {
        return this.persistenceContext;
    }
    
    protected <E extends Enum<E>> void setCompressedValue(final EnumState<E> state, final E value) {
        this.compressedState &= state.getUnsetMask();
        this.compressedState |= state.getValue(value) << state.getOffset();
    }
    
    protected <E extends Enum<E>> E getCompressedValue(final EnumState<E> state) {
        final int index = ((this.compressedState & state.getMask()) >> state.getOffset()) - 1;
        return (E)((index == -1) ? null : state.getEnumConstants()[index]);
    }
    
    protected void setCompressedValue(final BooleanState state, final boolean value) {
        this.compressedState &= state.getUnsetMask();
        this.compressedState |= state.getValue(value) << state.getOffset();
    }
    
    protected boolean getCompressedValue(final BooleanState state) {
        return (this.compressedState & state.getMask()) >> state.getOffset() == 1;
    }
    
    protected static class EnumState<E extends Enum<E>>
    {
        protected static final EnumState<LockMode> LOCK_MODE;
        protected static final EnumState<Status> STATUS;
        protected static final EnumState<Status> PREVIOUS_STATUS;
        protected final int offset;
        protected final E[] enumConstants;
        protected final int mask;
        protected final int unsetMask;
        
        private EnumState(final int offset, final Class<E> enumType) {
            final E[] enumConstants = enumType.getEnumConstants();
            if (enumConstants.length > 15) {
                throw new AssertionFailure("Cannot store enum type " + enumType.getName() + " in compressed state as it has too many values.");
            }
            this.offset = offset;
            this.enumConstants = enumConstants;
            this.mask = 15 << offset;
            this.unsetMask = (0xFFFF & ~this.mask);
        }
        
        private int getValue(final E value) {
            return (value != null) ? (value.ordinal() + 1) : 0;
        }
        
        private int getOffset() {
            return this.offset;
        }
        
        private int getMask() {
            return this.mask;
        }
        
        private int getUnsetMask() {
            return this.unsetMask;
        }
        
        private E[] getEnumConstants() {
            return this.enumConstants;
        }
        
        static {
            LOCK_MODE = new EnumState<LockMode>(0, LockMode.class);
            STATUS = new EnumState<Status>(4, Status.class);
            PREVIOUS_STATUS = new EnumState<Status>(8, Status.class);
        }
    }
    
    protected enum BooleanState
    {
        EXISTS_IN_DATABASE(13), 
        IS_BEING_REPLICATED(14);
        
        private final int offset;
        private final int mask;
        private final int unsetMask;
        
        private BooleanState(final int offset) {
            this.offset = offset;
            this.mask = 1 << offset;
            this.unsetMask = (0xFFFF & ~this.mask);
        }
        
        private int getValue(final boolean value) {
            return value ? 1 : 0;
        }
        
        private int getOffset() {
            return this.offset;
        }
        
        private int getMask() {
            return this.mask;
        }
        
        private int getUnsetMask() {
            return this.unsetMask;
        }
    }
}
