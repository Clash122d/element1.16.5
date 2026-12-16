// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.transaction;

public interface TransactionManager
{
    void begin() throws NotSupportedException, SystemException;
    
    void commit() throws RollbackException, HeuristicMixedException, HeuristicRollbackException, SecurityException, IllegalStateException, SystemException;
    
    int getStatus() throws SystemException;
    
    Transaction getTransaction() throws SystemException;
    
    void resume(final Transaction p0) throws InvalidTransactionException, IllegalStateException, SystemException;
    
    void rollback() throws IllegalStateException, SecurityException, SystemException;
    
    void setRollbackOnly() throws IllegalStateException, SystemException;
    
    void setTransactionTimeout(final int p0) throws SystemException;
    
    Transaction suspend() throws SystemException;
}
