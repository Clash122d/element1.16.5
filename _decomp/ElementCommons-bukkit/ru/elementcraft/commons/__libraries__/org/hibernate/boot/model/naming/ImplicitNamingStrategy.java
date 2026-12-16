// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ImplicitNamingStrategy
{
    Identifier determinePrimaryTableName(final ImplicitEntityNameSource p0);
    
    Identifier determineJoinTableName(final ImplicitJoinTableNameSource p0);
    
    Identifier determineCollectionTableName(final ImplicitCollectionTableNameSource p0);
    
    Identifier determineDiscriminatorColumnName(final ImplicitDiscriminatorColumnNameSource p0);
    
    Identifier determineTenantIdColumnName(final ImplicitTenantIdColumnNameSource p0);
    
    Identifier determineIdentifierColumnName(final ImplicitIdentifierColumnNameSource p0);
    
    Identifier determineBasicColumnName(final ImplicitBasicColumnNameSource p0);
    
    Identifier determineJoinColumnName(final ImplicitJoinColumnNameSource p0);
    
    Identifier determinePrimaryKeyJoinColumnName(final ImplicitPrimaryKeyJoinColumnNameSource p0);
    
    Identifier determineAnyDiscriminatorColumnName(final ImplicitAnyDiscriminatorColumnNameSource p0);
    
    Identifier determineAnyKeyColumnName(final ImplicitAnyKeyColumnNameSource p0);
    
    Identifier determineMapKeyColumnName(final ImplicitMapKeyColumnNameSource p0);
    
    Identifier determineListIndexColumnName(final ImplicitIndexColumnNameSource p0);
    
    Identifier determineForeignKeyName(final ImplicitForeignKeyNameSource p0);
    
    Identifier determineUniqueKeyName(final ImplicitUniqueKeyNameSource p0);
    
    Identifier determineIndexName(final ImplicitIndexNameSource p0);
}
