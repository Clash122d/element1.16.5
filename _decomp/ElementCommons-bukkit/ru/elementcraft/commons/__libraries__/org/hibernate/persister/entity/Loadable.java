// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

@Deprecated(since = "6", forRemoval = true)
public interface Loadable extends EntityPersister
{
    public static final String ROWID_ALIAS = "rowid_";
    
    @Deprecated
    boolean hasSubclasses();
    
    Type getDiscriminatorType();
    
    @Deprecated
    Object getDiscriminatorValue();
    
    @Deprecated
    String getSubclassForDiscriminatorValue(final Object p0);
    
    String[] getIdentifierColumnNames();
    
    String[] getIdentifierAliases(final String p0);
    
    String[] getPropertyAliases(final String p0, final int p1);
    
    String[] getPropertyColumnNames(final int p0);
    
    String getDiscriminatorAlias(final String p0);
    
    @Deprecated
    String getDiscriminatorColumnName();
    
    boolean hasRowId();
    
    boolean isAbstract();
    
    void registerAffectingFetchProfile(final String p0);
    
    String getTableAliasForColumn(final String p0, final String p1);
}
