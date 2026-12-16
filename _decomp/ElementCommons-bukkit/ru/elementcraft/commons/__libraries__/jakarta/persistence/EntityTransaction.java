// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public interface EntityTransaction
{
    void begin();
    
    void commit();
    
    void rollback();
    
    void setRollbackOnly();
    
    boolean getRollbackOnly();
    
    boolean isActive();
}
