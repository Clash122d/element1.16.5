// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

@Deprecated(since = "6", forRemoval = true)
public interface Lockable extends EntityPersister
{
    String getRootTableName();
    
    String getRootTableAlias(final String p0);
    
    String[] getRootTableIdentifierColumnNames();
    
    String getVersionColumnName();
}
