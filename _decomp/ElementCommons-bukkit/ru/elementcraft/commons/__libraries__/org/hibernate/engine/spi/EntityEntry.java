// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.io.IOException;
import java.io.ObjectOutputStream;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ImmutableBitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;

public interface EntityEntry
{
    LockMode getLockMode();
    
    void setLockMode(final LockMode p0);
    
    Status getStatus();
    
    void setStatus(final Status p0);
    
    Object getId();
    
    Object[] getLoadedState();
    
    Object getLoadedValue(final String p0);
    
    void overwriteLoadedStateCollectionValue(final String p0, final PersistentCollection<?> p1);
    
    Object[] getDeletedState();
    
    void setDeletedState(final Object[] p0);
    
    boolean isExistsInDatabase();
    
    Object getVersion();
    
    void postInsert(final Object p0);
    
    EntityPersister getPersister();
    
    EntityKey getEntityKey();
    
    String getEntityName();
    
    boolean isBeingReplicated();
    
    Object getRowId();
    
    void postUpdate(final Object p0, final Object[] p1, final Object p2);
    
    void postDelete();
    
    void postInsert(final Object[] p0);
    
    boolean isNullifiable(final boolean p0, final SharedSessionContractImplementor p1);
    
    boolean requiresDirtyCheck(final Object p0);
    
    boolean isModifiableEntity();
    
    void forceLocked(final Object p0, final Object p1);
    
    boolean isReadOnly();
    
    void setReadOnly(final boolean p0, final Object p1);
    
    @Internal
    ImmutableBitSet getMaybeLazySet();
    
    @Internal
    void setMaybeLazySet(final ImmutableBitSet p0);
    
    @SideEffectFree
    String toString();
    
    void serialize(final ObjectOutputStream p0) throws IOException;
    
    void addExtraState(final EntityEntryExtraState p0);
    
     <T extends EntityEntryExtraState> T getExtraState(final Class<T> p0);
}
