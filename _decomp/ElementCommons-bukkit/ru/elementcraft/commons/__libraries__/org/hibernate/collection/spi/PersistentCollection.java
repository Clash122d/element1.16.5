// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface PersistentCollection<E> extends LazyInitializable
{
    Object getOwner();
    
    void setOwner(final Object p0);
    
    boolean empty();
    
    void setSnapshot(final Object p0, final String p1, final Serializable p2);
    
    void postAction();
    
    Object getValue();
    
    boolean isDirectlyAccessible();
    
    boolean unsetSession(final SharedSessionContractImplementor p0);
    
    boolean setCurrentSession(final SharedSessionContractImplementor p0) throws HibernateException;
    
    Iterator<?> entries(final CollectionPersister p0);
    
    Object getIdentifier(final Object p0, final int p1);
    
    Object getIndex(final Object p0, final int p1, final CollectionPersister p2);
    
    Object getElement(final Object p0);
    
    Object getSnapshotElement(final Object p0, final int p1);
    
    boolean equalsSnapshot(final CollectionPersister p0);
    
    boolean isSnapshotEmpty(final Serializable p0);
    
    boolean needsRecreate(final CollectionPersister p0);
    
    Serializable getSnapshot(final CollectionPersister p0);
    
    boolean entryExists(final Object p0, final int p1);
    
    default boolean includeInRecreate(final Object entry, final int i, final PersistentCollection<?> collection, final PluralAttributeMapping attributeDescriptor) {
        assert collection == this;
        assert attributeDescriptor != null;
        return this.entryExists(entry, i);
    }
    
    boolean needsInserting(final Object p0, final int p1, final Type p2);
    
    default boolean includeInInsert(final Object entry, final int entryPosition, final PersistentCollection<?> collection, final PluralAttributeMapping attributeDescriptor) {
        assert collection == this;
        assert attributeDescriptor != null;
        return this.needsInserting(entry, entryPosition, attributeDescriptor.getCollectionDescriptor().getElementType());
    }
    
    default boolean needsUpdating(final Object entry, final int entryPosition, final PluralAttributeMapping attributeDescriptor) {
        assert attributeDescriptor != null;
        return this.needsUpdating(entry, entryPosition, attributeDescriptor.getCollectionDescriptor().getElementType());
    }
    
    boolean needsUpdating(final Object p0, final int p1, final Type p2);
    
    boolean isRowUpdatePossible();
    
    Iterator<?> getDeletes(final CollectionPersister p0, final boolean p1);
    
    boolean isWrapper(final Object p0);
    
    boolean isInitializing();
    
    void beforeInitialize(final CollectionPersister p0, final int p1);
    
    void initializeFromCache(final CollectionPersister p0, final Object p1, final Object p2);
    
    void beginRead();
    
    void injectLoadedState(final PluralAttributeMapping p0, final List<?> p1);
    
    boolean endRead();
    
    boolean afterInitialize();
    
    Object disassemble(final CollectionPersister p0);
    
    boolean hasQueuedOperations();
    
    Iterator<E> queuedAdditionIterator();
    
    Collection<E> getQueuedOrphans(final String p0);
    
    Object getKey();
    
    String getRole();
    
    boolean isUnreferenced();
    
    boolean isDirty();
    
    default boolean isElementRemoved() {
        return false;
    }
    
    default boolean isDirectlyProvidedCollection(final Object collection) {
        return this.isDirectlyAccessible() && this.isWrapper(collection);
    }
    
    void clearDirty();
    
    Serializable getStoredSnapshot();
    
    void dirty();
    
    void preInsert(final CollectionPersister p0);
    
    void afterRowInsert(final CollectionPersister p0, final Object p1, final int p2);
    
    Collection<E> getOrphans(final Serializable p0, final String p1);
    
    int getSize();
    
    boolean elementExists(final Object p0);
    
    Object elementByIndex(final Object p0);
    
    void initializeEmptyCollection(final CollectionPersister p0);
    
    default boolean isNewlyInstantiated() {
        return this.getKey() == null && !this.isDirty();
    }
    
    default String render() {
        return this.getRole() + "#" + this.getKey() + "(initialized: " + this.wasInitialized();
    }
    
    default static {
        if (PersistentCollection$1.$assertionsDisabled) {}
    }
}
