// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.List;

public interface EntityInfo extends ToolingHintContainer, ResultSetMappingContainer
{
    String getName();
    
    String getEntityName();
    
    String getProxy();
    
    Boolean isAbstract();
    
    Boolean isLazy();
    
    int getBatchSize();
    
    boolean isDynamicInsert();
    
    boolean isDynamicUpdate();
    
    boolean isSelectBeforeUpdate();
    
    List<JaxbHbmTuplizerType> getTuplizer();
    
    String getPersister();
    
    JaxbHbmLoaderType getLoader();
    
    JaxbHbmCustomSqlDmlType getSqlInsert();
    
    JaxbHbmCustomSqlDmlType getSqlUpdate();
    
    JaxbHbmCustomSqlDmlType getSqlDelete();
    
    List<JaxbHbmSynchronizeType> getSynchronize();
    
    List<JaxbHbmFetchProfileType> getFetchProfile();
    
    List<JaxbHbmResultSetMappingType> getResultset();
    
    List<JaxbHbmNamedNativeQueryType> getSqlQuery();
    
    List<JaxbHbmNamedQueryType> getQuery();
    
    List getAttributes();
}
