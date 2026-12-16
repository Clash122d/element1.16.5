// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.spi;

import java.util.Properties;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ValidationMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SharedCacheMode;
import java.net.URL;
import java.util.List;
import javax.sql.DataSource;

public interface PersistenceUnitInfo
{
    String getPersistenceUnitName();
    
    String getPersistenceProviderClassName();
    
    PersistenceUnitTransactionType getTransactionType();
    
    DataSource getJtaDataSource();
    
    DataSource getNonJtaDataSource();
    
    List<String> getMappingFileNames();
    
    List<URL> getJarFileUrls();
    
    URL getPersistenceUnitRootUrl();
    
    List<String> getManagedClassNames();
    
    boolean excludeUnlistedClasses();
    
    SharedCacheMode getSharedCacheMode();
    
    ValidationMode getValidationMode();
    
    Properties getProperties();
    
    String getPersistenceXMLSchemaVersion();
    
    ClassLoader getClassLoader();
    
    void addTransformer(final ClassTransformer p0);
    
    ClassLoader getNewTempClassLoader();
}
