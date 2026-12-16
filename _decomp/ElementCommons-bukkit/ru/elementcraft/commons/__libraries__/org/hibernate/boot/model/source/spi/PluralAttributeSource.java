// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.CustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.Caching;

public interface PluralAttributeSource extends AttributeSource, FetchableAttributeSource, CascadeStyleSource
{
    PluralAttributeNature getNature();
    
    CollectionIdSource getCollectionIdSource();
    
    PluralAttributeKeySource getKeySource();
    
    PluralAttributeElementSource getElementSource();
    
    FilterSource[] getFilterSources();
    
    TableSpecificationSource getCollectionTableSpecificationSource();
    
    String getCollectionTableComment();
    
    String getCollectionTableCheck();
    
    String[] getSynchronizedTableNames();
    
    Caching getCaching();
    
    String getCustomPersisterClassName();
    
    String getWhere();
    
    boolean isInverse();
    
    boolean isMutable();
    
    String getCustomLoaderName();
    
    CustomSql getCustomSqlInsert();
    
    CustomSql getCustomSqlUpdate();
    
    CustomSql getCustomSqlDelete();
    
    CustomSql getCustomSqlDeleteAll();
    
    String getMappedBy();
    
    boolean usesJoinTable();
    
    FetchCharacteristicsPluralAttribute getFetchCharacteristics();
}
