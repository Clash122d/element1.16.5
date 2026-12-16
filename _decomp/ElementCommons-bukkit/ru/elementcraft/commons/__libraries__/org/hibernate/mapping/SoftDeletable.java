// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

public interface SoftDeletable
{
    void enableSoftDelete(final Column p0);
    
    Column getSoftDeleteColumn();
}
