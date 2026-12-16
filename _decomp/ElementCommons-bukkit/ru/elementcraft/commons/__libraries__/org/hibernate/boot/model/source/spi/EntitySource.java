// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNamedNativeQueryType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNamedQueryType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.CustomSql;
import java.util.Map;

public interface EntitySource extends IdentifiableTypeSource, ToolingHintContextContainer, EntityNamingSourceContributor
{
    TableSpecificationSource getPrimaryTable();
    
    Map<String, SecondaryTableSource> getSecondaryTableMap();
    
    String getXmlNodeName();
    
    String getCustomPersisterClassName();
    
    boolean isLazy();
    
    String getProxy();
    
    int getBatchSize();
    
    Boolean isAbstract();
    
    boolean isDynamicInsert();
    
    boolean isDynamicUpdate();
    
    boolean isSelectBeforeUpdate();
    
    String getCustomLoaderName();
    
    CustomSql getCustomSqlInsert();
    
    CustomSql getCustomSqlUpdate();
    
    CustomSql getCustomSqlDelete();
    
    String[] getSynchronizedTableNames();
    
    String getDiscriminatorMatchValue();
    
    FilterSource[] getFilterSources();
    
    List<JaxbHbmNamedQueryType> getNamedQueries();
    
    List<JaxbHbmNamedNativeQueryType> getNamedNativeQueries();
    
    TruthValue quoteIdentifiersLocalToEntity();
}
