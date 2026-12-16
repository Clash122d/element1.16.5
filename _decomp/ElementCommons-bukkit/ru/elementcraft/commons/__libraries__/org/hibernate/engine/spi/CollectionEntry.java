// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.Collection;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import java.io.Serializable;

public final class CollectionEntry implements Serializable
{
    private static final CoreMessageLogger LOG;
    private Serializable snapshot;
    private String role;
    private transient CollectionPersister loadedPersister;
    private Object loadedKey;
    private transient boolean reached;
    private transient boolean processed;
    private transient boolean doupdate;
    private transient boolean doremove;
    private transient boolean dorecreate;
    private transient boolean ignore;
    private transient CollectionPersister currentPersister;
    private transient Object currentKey;
    private boolean fromMerge;
    
    public CollectionEntry(final CollectionPersister persister, final PersistentCollection<?> collection) {
        this.ignore = false;
        collection.clearDirty();
        this.snapshot = (persister.isMutable() ? collection.getSnapshot(persister) : null);
        collection.setSnapshot(this.loadedKey, this.role, this.snapshot);
    }
    
    public CollectionEntry(final PersistentCollection<?> collection, final CollectionPersister loadedPersister, final Object loadedKey, final boolean ignore) {
        this.ignore = ignore;
        this.loadedKey = loadedKey;
        this.loadedPersister = loadedPersister;
        collection.setSnapshot(loadedKey, this.role = ((loadedPersister == null) ? null : loadedPersister.getRole()), null);
    }
    
    public CollectionEntry(final CollectionPersister loadedPersister, final Object loadedKey) {
        this.ignore = false;
        this.loadedKey = loadedKey;
        this.loadedPersister = loadedPersister;
        this.role = ((loadedPersister == null) ? null : loadedPersister.getRole());
    }
    
    public CollectionEntry(final PersistentCollection<?> collection, final SessionFactoryImplementor factory) {
        this.ignore = false;
        this.loadedKey = collection.getKey();
        this.role = collection.getRole();
        this.loadedPersister = factory.getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(NullnessUtil.castNonNull(this.role));
        this.snapshot = collection.getStoredSnapshot();
    }
    
    private CollectionEntry(final String role, final Serializable snapshot, final Object loadedKey, final SessionFactoryImplementor factory) {
        this.role = role;
        this.snapshot = snapshot;
        this.loadedKey = loadedKey;
        if (role != null) {
            this.afterDeserialize(factory);
        }
    }
    
    private void dirty(final PersistentCollection<?> collection) throws HibernateException {
        final CollectionPersister loadedPersister = this.getLoadedPersister();
        final boolean forceDirty = collection.wasInitialized() && !collection.isDirty() && loadedPersister != null && loadedPersister.isMutable() && (collection.isDirectlyAccessible() || loadedPersister.getElementType().isMutable()) && !collection.equalsSnapshot(loadedPersister);
        if (forceDirty) {
            collection.dirty();
        }
    }
    
    public void preFlush(final PersistentCollection<?> collection) throws HibernateException {
        if (this.loadedKey == null && collection.getKey() != null) {
            this.loadedKey = collection.getKey();
        }
        final CollectionPersister loadedPersister = this.getLoadedPersister();
        final boolean nonMutableChange = collection.isDirty() && loadedPersister != null && !loadedPersister.isMutable();
        if (nonMutableChange) {
            throw new HibernateException("changed an immutable collection instance: " + MessageHelper.collectionInfoString(NullnessUtil.castNonNull(loadedPersister).getRole(), this.getLoadedKey()));
        }
        this.dirty(collection);
        if (CollectionEntry.LOG.isDebugEnabled() && collection.isDirty() && loadedPersister != null) {
            CollectionEntry.LOG.debugf("Collection dirty: %s", MessageHelper.collectionInfoString(loadedPersister.getRole(), this.getLoadedKey()));
        }
        this.setReached(false);
        this.setProcessed(false);
        this.setDoupdate(false);
        this.setDoremove(false);
        this.setDorecreate(false);
    }
    
    public void postInitialize(final PersistentCollection<?> collection, final SharedSessionContractImplementor session) throws HibernateException {
        final CollectionPersister loadedPersister = this.getLoadedPersister();
        this.snapshot = ((loadedPersister != null && loadedPersister.isMutable()) ? collection.getSnapshot(loadedPersister) : null);
        collection.setSnapshot(this.loadedKey, this.role, this.snapshot);
        if (loadedPersister != null && session.getLoadQueryInfluencers().effectivelyBatchLoadable(loadedPersister)) {
            session.getPersistenceContextInternal().getBatchFetchQueue().removeBatchLoadableCollection(this);
        }
    }
    
    public void postFlush(final PersistentCollection<?> collection) throws HibernateException {
        if (this.isIgnore()) {
            this.ignore = false;
        }
        else if (!this.isProcessed()) {
            throw new HibernateException(CollectionEntry.LOG.collectionNotProcessedByFlush(collection.getRole()));
        }
        collection.setSnapshot(this.loadedKey, this.role, this.snapshot);
    }
    
    public void afterAction(final PersistentCollection<?> collection) {
        this.loadedKey = this.getCurrentKey();
        this.setLoadedPersister(this.getCurrentPersister());
        final boolean resnapshot = collection.wasInitialized() && (this.isDoremove() || this.isDorecreate() || this.isDoupdate());
        if (resnapshot) {
            this.snapshot = ((this.loadedPersister == null || !this.loadedPersister.isMutable()) ? null : collection.getSnapshot(NullnessUtil.castNonNull(this.loadedPersister)));
        }
        collection.postAction();
    }
    
    public Object getKey() {
        return this.getLoadedKey();
    }
    
    public String getRole() {
        return this.role;
    }
    
    public Serializable getSnapshot() {
        return this.snapshot;
    }
    
    public void resetStoredSnapshot(final PersistentCollection<?> collection, final Serializable storedSnapshot) {
        CollectionEntry.LOG.debugf("Reset storedSnapshot to %s for %s", storedSnapshot, this);
        if (this.fromMerge) {
            return;
        }
        this.snapshot = storedSnapshot;
        collection.setSnapshot(this.loadedKey, this.role, this.snapshot);
        this.fromMerge = true;
    }
    
    private void setLoadedPersister(final CollectionPersister persister) {
        this.loadedPersister = persister;
        this.setRole((persister == null) ? null : persister.getRole());
    }
    
    void afterDeserialize(final SessionFactoryImplementor factory) {
        if (factory == null) {
            this.loadedPersister = null;
        }
        else {
            this.loadedPersister = factory.getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(NullnessUtil.castNonNull(this.role));
        }
    }
    
    public boolean wasDereferenced() {
        return this.getLoadedKey() == null;
    }
    
    public boolean isReached() {
        return this.reached;
    }
    
    public void setReached(final boolean reached) {
        this.reached = reached;
    }
    
    public boolean isProcessed() {
        return this.processed;
    }
    
    public void setProcessed(final boolean processed) {
        this.processed = processed;
    }
    
    public boolean isDoupdate() {
        return this.doupdate;
    }
    
    public void setDoupdate(final boolean doupdate) {
        this.doupdate = doupdate;
    }
    
    public boolean isDoremove() {
        return this.doremove;
    }
    
    public void setDoremove(final boolean doremove) {
        this.doremove = doremove;
    }
    
    public boolean isDorecreate() {
        return this.dorecreate;
    }
    
    public void setDorecreate(final boolean dorecreate) {
        this.dorecreate = dorecreate;
    }
    
    public boolean isIgnore() {
        return this.ignore;
    }
    
    public CollectionPersister getCurrentPersister() {
        return this.currentPersister;
    }
    
    public void setCurrentPersister(final CollectionPersister currentPersister) {
        this.currentPersister = currentPersister;
    }
    
    public Object getCurrentKey() {
        return this.currentKey;
    }
    
    public void setCurrentKey(final Object currentKey) {
        this.currentKey = currentKey;
    }
    
    public CollectionPersister getLoadedPersister() {
        return this.loadedPersister;
    }
    
    public Object getLoadedKey() {
        return this.loadedKey;
    }
    
    public void setRole(final String role) {
        this.role = role;
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        String result = "CollectionEntry" + MessageHelper.collectionInfoString(this.role, this.loadedKey);
        if (this.currentPersister != null) {
            result = result + "->" + MessageHelper.collectionInfoString(this.currentPersister.getRole(), this.currentKey);
        }
        return result;
    }
    
    public Collection<?> getOrphans(final String entityName, final PersistentCollection<?> collection) throws HibernateException {
        if (this.snapshot == null) {
            throw new AssertionFailure("no collection snapshot for orphan delete");
        }
        return collection.getOrphans(this.snapshot, entityName);
    }
    
    public boolean isSnapshotEmpty(final PersistentCollection<?> collection) {
        final CollectionPersister loadedPersister = this.getLoadedPersister();
        final Serializable snapshot = this.getSnapshot();
        return collection.wasInitialized() && (loadedPersister == null || loadedPersister.isMutable()) && (snapshot == null || collection.isSnapshotEmpty(snapshot));
    }
    
    public void serialize(final ObjectOutputStream oos) throws IOException {
        oos.writeObject(this.role);
        oos.writeObject(this.snapshot);
        oos.writeObject(this.loadedKey);
    }
    
    public static CollectionEntry deserialize(final ObjectInputStream ois, final SessionImplementor session) throws IOException, ClassNotFoundException {
        return new CollectionEntry((String)ois.readObject(), (Serializable)ois.readObject(), ois.readObject(), (session == null) ? null : session.getFactory());
    }
    
    static {
        LOG = CoreLogging.messageLogger(CollectionEntry.class);
    }
}
