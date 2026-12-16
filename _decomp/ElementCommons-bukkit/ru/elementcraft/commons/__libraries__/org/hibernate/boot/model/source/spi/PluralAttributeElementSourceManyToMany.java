// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

public interface PluralAttributeElementSourceManyToMany extends PluralAttributeElementSourceAssociation, RelationalValueSourceContainer, ForeignKeyContributingSource, Orderable
{
    String getReferencedEntityName();
    
    String getReferencedEntityAttributeName();
    
    boolean isIgnoreNotFound();
    
    String getExplicitForeignKeyName();
    
    boolean isUnique();
    
    FilterSource[] getFilterSources();
    
    String getWhere();
    
    FetchCharacteristics getFetchCharacteristics();
}
