// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.transaction;

import javax.transaction.xa.XAResource;

public interface Transaction
{
    void commit() throws RollbackException, HeuristicMixedException, HeuristicRollbackException, SecurityException, IllegalStateException, SystemException;
    
    boolean delistResource(final XAResource p0, final int p1) throws IllegalStateException, SystemException;
    
    boolean enlistResource(final XAResource p0) throws RollbackException, IllegalStateException, SystemException;
    
    int getStatus() throws SystemException;
    
    void registerSynchronization(final Synchronization p0) throws RollbackException, IllegalStateException, SystemException;
    
    void rollback() throws IllegalStateException, SystemException;
    
    void setRollbackOnly() throws IllegalStateException, SystemException;
}
