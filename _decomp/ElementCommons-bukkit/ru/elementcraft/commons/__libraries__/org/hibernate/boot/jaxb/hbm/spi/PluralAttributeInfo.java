// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.List;

public interface PluralAttributeInfo extends AttributeMapping, TableInformationContainer, ToolingHintContainer
{
    JaxbHbmKeyType getKey();
    
    JaxbHbmBasicCollectionElementType getElement();
    
    JaxbHbmCompositeCollectionElementType getCompositeElement();
    
    JaxbHbmOneToManyCollectionElementType getOneToMany();
    
    JaxbHbmManyToManyCollectionElementType getManyToMany();
    
    JaxbHbmManyToAnyCollectionElementType getManyToAny();
    
    String getComment();
    
    String getCheck();
    
    String getWhere();
    
    JaxbHbmLoaderType getLoader();
    
    JaxbHbmCustomSqlDmlType getSqlInsert();
    
    JaxbHbmCustomSqlDmlType getSqlUpdate();
    
    JaxbHbmCustomSqlDmlType getSqlDelete();
    
    JaxbHbmCustomSqlDmlType getSqlDeleteAll();
    
    List<JaxbHbmSynchronizeType> getSynchronize();
    
    JaxbHbmCacheType getCache();
    
    List<JaxbHbmFilterType> getFilter();
    
    String getCascade();
    
    JaxbHbmFetchStyleWithSubselectEnum getFetch();
    
    JaxbHbmLazyWithExtraEnum getLazy();
    
    JaxbHbmOuterJoinEnum getOuterJoin();
    
    int getBatchSize();
    
    boolean isInverse();
    
    boolean isMutable();
    
    boolean isOptimisticLock();
    
    String getCollectionType();
    
    String getPersister();
}
