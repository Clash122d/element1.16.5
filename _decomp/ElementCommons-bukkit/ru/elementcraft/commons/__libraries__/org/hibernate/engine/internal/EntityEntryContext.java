// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ManagedEntity;
import java.util.IdentityHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class EntityEntryContext
{
    private static final CoreMessageLogger log;
    private transient PersistenceContext persistenceContext;
    private transient IdentityHashMap<ManagedEntity, ImmutableManagedEntityHolder> immutableManagedEntityXref;
    private transient ManagedEntity head;
    private transient ManagedEntity tail;
    private transient int count;
    private transient IdentityHashMap<Object, ManagedEntity> nonEnhancedEntityXref;
    private transient Map.Entry<Object, EntityEntry>[] reentrantSafeEntries;
    private transient boolean dirty;
    
    public EntityEntryContext(final PersistenceContext persistenceContext) {
        this.reentrantSafeEntries = new Map.Entry[0];
        this.persistenceContext = persistenceContext;
    }
    
    public void addEntityEntry(final Object entity, final EntityEntry entityEntry) {
        this.dirty = true;
        assert entityEntry instanceof AbstractEntityEntry;
        assert ((AbstractEntityEntry)entityEntry).getPersistenceContext() == this.persistenceContext;
        ManagedEntity managedEntity = this.getAssociatedManagedEntity(entity);
        final boolean alreadyAssociated = managedEntity != null;
        if (!alreadyAssociated) {
            if (ManagedTypeHelper.isManagedEntity(entity)) {
                final ManagedEntity managed = ManagedTypeHelper.asManagedEntity(entity);
                if (entityEntry.getPersister().isMutable()) {
                    managedEntity = managed;
                    this.checkNotAssociatedWithOtherPersistenceContextIfMutable(managedEntity);
                }
                else {
                    managedEntity = new ImmutableManagedEntityHolder(managed);
                    if (this.immutableManagedEntityXref == null) {
                        this.immutableManagedEntityXref = new IdentityHashMap<ManagedEntity, ImmutableManagedEntityHolder>();
                    }
                    this.immutableManagedEntityXref.put(managed, (ImmutableManagedEntityHolder)managedEntity);
                }
            }
            else {
                if (this.nonEnhancedEntityXref == null) {
                    this.nonEnhancedEntityXref = new IdentityHashMap<Object, ManagedEntity>();
                }
                managedEntity = new ManagedEntityImpl(entity);
                this.nonEnhancedEntityXref.put(entity, managedEntity);
            }
        }
        managedEntity.$$_hibernate_setEntityEntry(entityEntry);
        if (alreadyAssociated) {
            return;
        }
        if (this.tail == null) {
            assert this.head == null;
            managedEntity.$$_hibernate_setPreviousManagedEntity(null);
            managedEntity.$$_hibernate_setNextManagedEntity(null);
            this.head = managedEntity;
            this.tail = this.head;
            this.count = 1;
        }
        else {
            this.tail.$$_hibernate_setNextManagedEntity(managedEntity);
            managedEntity.$$_hibernate_setPreviousManagedEntity(this.tail);
            managedEntity.$$_hibernate_setNextManagedEntity(null);
            this.tail = managedEntity;
            ++this.count;
        }
    }
    
    private ManagedEntity getAssociatedManagedEntity(final Object entity) {
        if (!ManagedTypeHelper.isManagedEntity(entity)) {
            return (this.nonEnhancedEntityXref != null) ? this.nonEnhancedEntityXref.get(entity) : null;
        }
        final ManagedEntity managedEntity = ManagedTypeHelper.asManagedEntity(entity);
        if (managedEntity.$$_hibernate_getEntityEntry() == null) {
            return null;
        }
        final AbstractEntityEntry entityEntry = (AbstractEntityEntry)managedEntity.$$_hibernate_getEntityEntry();
        if (entityEntry.getPersister().isMutable()) {
            return (entityEntry.getPersistenceContext() == this.persistenceContext) ? managedEntity : null;
        }
        return (this.immutableManagedEntityXref != null) ? ((ManagedEntity)this.immutableManagedEntityXref.get(managedEntity)) : null;
    }
    
    private void checkNotAssociatedWithOtherPersistenceContextIfMutable(final ManagedEntity managedEntity) {
        final AbstractEntityEntry entityEntry = (AbstractEntityEntry)managedEntity.$$_hibernate_getEntityEntry();
        if (entityEntry == null || !entityEntry.getPersister().isMutable() || entityEntry.getPersistenceContext() == null || entityEntry.getPersistenceContext() == this.persistenceContext) {
            return;
        }
        if (entityEntry.getPersistenceContext().getSession().isOpen()) {
            throw new HibernateException("Illegal attempt to associate a ManagedEntity with two open persistence contexts: " + entityEntry);
        }
        EntityEntryContext.log.stalePersistenceContextInEntityEntry(entityEntry.toString());
    }
    
    public boolean hasEntityEntry(final Object entity) {
        return this.getEntityEntry(entity) != null;
    }
    
    public EntityEntry getEntityEntry(final Object entity) {
        final ManagedEntity managedEntity = this.getAssociatedManagedEntity(entity);
        return (managedEntity == null) ? null : managedEntity.$$_hibernate_getEntityEntry();
    }
    
    public EntityEntry removeEntityEntry(final Object entity) {
        final ManagedEntity managedEntity = this.getAssociatedManagedEntity(entity);
        if (managedEntity == null) {
            return null;
        }
        this.dirty = true;
        if (managedEntity instanceof ImmutableManagedEntityHolder) {
            assert entity == ((ImmutableManagedEntityHolder)managedEntity).managedEntity;
            this.immutableManagedEntityXref.remove(entity);
        }
        else if (!ManagedTypeHelper.isManagedEntity(entity)) {
            this.nonEnhancedEntityXref.remove(entity);
        }
        final ManagedEntity previous = managedEntity.$$_hibernate_getPreviousManagedEntity();
        final ManagedEntity next = managedEntity.$$_hibernate_getNextManagedEntity();
        managedEntity.$$_hibernate_setPreviousManagedEntity(null);
        managedEntity.$$_hibernate_setNextManagedEntity(null);
        --this.count;
        if (this.count == 0) {
            this.head = null;
            this.tail = null;
            assert previous == null;
            assert next == null;
        }
        else {
            if (previous == null) {
                assert managedEntity == this.head;
                this.head = next;
            }
            else {
                previous.$$_hibernate_setNextManagedEntity(next);
            }
            if (next == null) {
                assert managedEntity == this.tail;
                this.tail = previous;
            }
            else {
                next.$$_hibernate_setPreviousManagedEntity(previous);
            }
        }
        final EntityEntry theEntityEntry = managedEntity.$$_hibernate_getEntityEntry();
        managedEntity.$$_hibernate_setEntityEntry(null);
        return theEntityEntry;
    }
    
    public Map.Entry<Object, EntityEntry>[] reentrantSafeEntityEntries() {
        if (this.dirty) {
            this.reentrantSafeEntries = new EntityEntryCrossRefImpl[this.count];
            int i = 0;
            for (ManagedEntity managedEntity = this.head; managedEntity != null; managedEntity = managedEntity.$$_hibernate_getNextManagedEntity()) {
                this.reentrantSafeEntries[i++] = new EntityEntryCrossRefImpl(managedEntity.$$_hibernate_getEntityInstance(), managedEntity.$$_hibernate_getEntityEntry());
            }
            this.dirty = false;
        }
        return this.reentrantSafeEntries;
    }
    
    private void processEachManagedEntity(final Consumer<ManagedEntity> action) {
        ManagedEntity next;
        for (ManagedEntity node = this.head; node != null; node = next) {
            next = node.$$_hibernate_getNextManagedEntity();
            action.accept(node);
        }
    }
    
    private void clearAllReferencesFromManagedEntities() {
        ManagedEntity nextManagedEntity = this.head;
        while (nextManagedEntity != null) {
            final ManagedEntity current = nextManagedEntity;
            nextManagedEntity = current.$$_hibernate_getNextManagedEntity();
            final Object toProcess = current.$$_hibernate_getEntityInstance();
            unsetSession(ManagedTypeHelper.asPersistentAttributeInterceptableOrNull(toProcess));
            clearManagedEntity(current);
        }
    }
    
    private static void unsetSession(final PersistentAttributeInterceptable persistentAttributeInterceptable) {
        if (persistentAttributeInterceptable != null) {
            final PersistentAttributeInterceptor interceptor = persistentAttributeInterceptable.$$_hibernate_getInterceptor();
            if (interceptor instanceof LazyAttributeLoadingInterceptor) {
                ((LazyAttributeLoadingInterceptor)interceptor).unsetSession();
            }
        }
    }
    
    public void clear() {
        this.dirty = true;
        this.clearAllReferencesFromManagedEntities();
        if (this.immutableManagedEntityXref != null) {
            this.immutableManagedEntityXref.clear();
        }
        if (this.nonEnhancedEntityXref != null) {
            this.nonEnhancedEntityXref.clear();
        }
        this.head = null;
        this.tail = null;
        this.count = 0;
        this.reentrantSafeEntries = null;
    }
    
    private static void clearManagedEntity(final ManagedEntity node) {
        node.$$_hibernate_setEntityEntry(null);
        node.$$_hibernate_setPreviousManagedEntity(null);
        node.$$_hibernate_setNextManagedEntity(null);
    }
    
    public void downgradeLocks() {
        this.processEachManagedEntity(EntityEntryContext::downgradeLockOnManagedEntity);
    }
    
    private static void downgradeLockOnManagedEntity(final ManagedEntity node) {
        final EntityEntry entityEntry = node.$$_hibernate_getEntityEntry();
        if (entityEntry != null) {
            entityEntry.setLockMode(LockMode.NONE);
        }
    }
    
    public void serialize(final ObjectOutputStream oos) throws IOException {
        EntityEntryContext.log.tracef("Starting serialization of [%s] EntityEntry entries", this.count);
        oos.writeInt(this.count);
        if (this.count == 0) {
            return;
        }
        for (ManagedEntity managedEntity = this.head; managedEntity != null; managedEntity = managedEntity.$$_hibernate_getNextManagedEntity()) {
            oos.writeBoolean(managedEntity == managedEntity.$$_hibernate_getEntityInstance());
            oos.writeObject(managedEntity.$$_hibernate_getEntityInstance());
            oos.writeInt(managedEntity.$$_hibernate_getEntityEntry().getClass().getName().length());
            oos.writeChars(managedEntity.$$_hibernate_getEntityEntry().getClass().getName());
            managedEntity.$$_hibernate_getEntityEntry().serialize(oos);
        }
    }
    
    public static EntityEntryContext deserialize(final ObjectInputStream ois, final StatefulPersistenceContext rtn) throws IOException, ClassNotFoundException {
        final int count = ois.readInt();
        EntityEntryContext.log.tracef("Starting deserialization of [%s] EntityEntry entries", count);
        final EntityEntryContext context = new EntityEntryContext(rtn);
        context.count = count;
        context.dirty = true;
        if (count == 0) {
            return context;
        }
        ManagedEntity previous = null;
        for (int i = 0; i < count; ++i) {
            final boolean isEnhanced = ois.readBoolean();
            final Object entity = ois.readObject();
            final int numChars = ois.readInt();
            final char[] entityEntryClassNameArr = new char[numChars];
            for (int j = 0; j < numChars; ++j) {
                entityEntryClassNameArr[j] = ois.readChar();
            }
            final EntityEntry entry = deserializeEntityEntry(entityEntryClassNameArr, ois, rtn);
            ManagedEntity managedEntity;
            if (isEnhanced) {
                if (entry.getPersister().isMutable()) {
                    managedEntity = ManagedTypeHelper.asManagedEntity(entity);
                }
                else {
                    final ManagedEntity castedEntity = ManagedTypeHelper.asManagedEntity(entity);
                    managedEntity = new ImmutableManagedEntityHolder(castedEntity);
                    if (context.immutableManagedEntityXref == null) {
                        context.immutableManagedEntityXref = new IdentityHashMap<ManagedEntity, ImmutableManagedEntityHolder>();
                    }
                    context.immutableManagedEntityXref.put(castedEntity, (ImmutableManagedEntityHolder)managedEntity);
                }
            }
            else {
                managedEntity = new ManagedEntityImpl(entity);
                if (context.nonEnhancedEntityXref == null) {
                    context.nonEnhancedEntityXref = new IdentityHashMap<Object, ManagedEntity>();
                }
                context.nonEnhancedEntityXref.put(entity, managedEntity);
            }
            managedEntity.$$_hibernate_setEntityEntry(entry);
            if (previous == null) {
                context.head = managedEntity;
            }
            else {
                previous.$$_hibernate_setNextManagedEntity(managedEntity);
                managedEntity.$$_hibernate_setPreviousManagedEntity(previous);
            }
            previous = managedEntity;
        }
        context.tail = previous;
        return context;
    }
    
    private static EntityEntry deserializeEntityEntry(final char[] entityEntryClassNameArr, final ObjectInputStream ois, final StatefulPersistenceContext rtn) {
        EntityEntry entry = null;
        final String entityEntryClassName = new String(entityEntryClassNameArr);
        final Class<?> entityEntryClass = rtn.getSession().getFactory().getServiceRegistry().requireService(ClassLoaderService.class).classForName(entityEntryClassName);
        try {
            final Method deserializeMethod = entityEntryClass.getDeclaredMethod("deserialize", ObjectInputStream.class, PersistenceContext.class);
            entry = (EntityEntry)deserializeMethod.invoke(null, ois, rtn);
        }
        catch (final NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            EntityEntryContext.log.errorf("Enable to deserialize [%s]", entityEntryClassName);
        }
        return entry;
    }
    
    public int getNumberOfManagedEntities() {
        return this.count;
    }
    
    static {
        log = CoreLogging.messageLogger(EntityEntryContext.class);
    }
    
    private static class ManagedEntityImpl implements ManagedEntity
    {
        private final Object entityInstance;
        private EntityEntry entityEntry;
        private ManagedEntity previous;
        private ManagedEntity next;
        private boolean useTracker;
        
        public ManagedEntityImpl(final Object entityInstance) {
            this.entityInstance = entityInstance;
            this.useTracker = false;
        }
        
        @Override
        public Object $$_hibernate_getEntityInstance() {
            return this.entityInstance;
        }
        
        @Override
        public EntityEntry $$_hibernate_getEntityEntry() {
            return this.entityEntry;
        }
        
        @Override
        public void $$_hibernate_setEntityEntry(final EntityEntry entityEntry) {
            this.entityEntry = entityEntry;
        }
        
        @Override
        public ManagedEntity $$_hibernate_getNextManagedEntity() {
            return this.next;
        }
        
        @Override
        public void $$_hibernate_setNextManagedEntity(final ManagedEntity next) {
            this.next = next;
        }
        
        @Override
        public void $$_hibernate_setUseTracker(final boolean useTracker) {
            this.useTracker = useTracker;
        }
        
        @Override
        public boolean $$_hibernate_useTracker() {
            return this.useTracker;
        }
        
        @Override
        public ManagedEntity $$_hibernate_getPreviousManagedEntity() {
            return this.previous;
        }
        
        @Override
        public void $$_hibernate_setPreviousManagedEntity(final ManagedEntity previous) {
            this.previous = previous;
        }
    }
    
    private static class ImmutableManagedEntityHolder implements ManagedEntity
    {
        private final ManagedEntity managedEntity;
        private ManagedEntity previous;
        private ManagedEntity next;
        
        public ImmutableManagedEntityHolder(final ManagedEntity immutableManagedEntity) {
            this.managedEntity = immutableManagedEntity;
        }
        
        @Override
        public Object $$_hibernate_getEntityInstance() {
            return this.managedEntity.$$_hibernate_getEntityInstance();
        }
        
        @Override
        public EntityEntry $$_hibernate_getEntityEntry() {
            return this.managedEntity.$$_hibernate_getEntityEntry();
        }
        
        @Override
        public void $$_hibernate_setEntityEntry(final EntityEntry entityEntry) {
            if (entityEntry == null) {
                if (this.canClearEntityEntryReference()) {
                    this.managedEntity.$$_hibernate_setEntityEntry(null);
                }
            }
            else {
                this.managedEntity.$$_hibernate_setEntityEntry(entityEntry);
            }
        }
        
        @Override
        public ManagedEntity $$_hibernate_getPreviousManagedEntity() {
            return this.previous;
        }
        
        @Override
        public void $$_hibernate_setPreviousManagedEntity(final ManagedEntity previous) {
            this.previous = previous;
        }
        
        @Override
        public ManagedEntity $$_hibernate_getNextManagedEntity() {
            return this.next;
        }
        
        @Override
        public void $$_hibernate_setNextManagedEntity(final ManagedEntity next) {
            this.next = next;
        }
        
        @Override
        public void $$_hibernate_setUseTracker(final boolean useTracker) {
            this.managedEntity.$$_hibernate_setUseTracker(useTracker);
        }
        
        @Override
        public boolean $$_hibernate_useTracker() {
            return this.managedEntity.$$_hibernate_useTracker();
        }
        
        private boolean canClearEntityEntryReference() {
            final EntityEntry entityEntry = this.managedEntity.$$_hibernate_getEntityEntry();
            return !(entityEntry instanceof ImmutableEntityEntry) || !entityEntry.getPersister().canUseReferenceCacheEntries();
        }
    }
    
    private static class EntityEntryCrossRefImpl implements EntityEntryCrossRef
    {
        private final Object entity;
        private EntityEntry entityEntry;
        
        private EntityEntryCrossRefImpl(final Object entity, final EntityEntry entityEntry) {
            this.entity = entity;
            this.entityEntry = entityEntry;
        }
        
        @Override
        public Object getEntity() {
            return this.entity;
        }
        
        @Override
        public EntityEntry getEntityEntry() {
            return this.entityEntry;
        }
        
        @Override
        public Object getKey() {
            return this.getEntity();
        }
        
        @Override
        public EntityEntry getValue() {
            return this.getEntityEntry();
        }
        
        @Override
        public EntityEntry setValue(final EntityEntry entityEntry) {
            final EntityEntry old = this.entityEntry;
            this.entityEntry = entityEntry;
            return old;
        }
    }
    
    public interface EntityEntryCrossRef extends Map.Entry<Object, EntityEntry>
    {
        Object getEntity();
        
        EntityEntry getEntityEntry();
    }
}
