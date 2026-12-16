// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Restrictable;

@Deprecated(since = "6", forRemoval = true)
public interface Joinable extends Restrictable
{
    String getName();
    
    String getTableName();
    
    String[] getKeyColumnNames();
    
    boolean isCollection();
    
    boolean consumesEntityAlias();
    
    boolean consumesCollectionAlias();
}
