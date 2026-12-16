// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

public enum Status
{
    MANAGED, 
    READ_ONLY, 
    DELETED, 
    GONE, 
    LOADING, 
    SAVING;
    
    public boolean isDeletedOrGone() {
        return this == Status.DELETED || this == Status.GONE;
    }
}
