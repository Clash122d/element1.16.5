// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ClassTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementContext;
import java.util.Properties;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SharedCacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ValidationMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceUnitTransactionType;
import java.net.URL;

public interface PersistenceUnitDescriptor
{
    URL getPersistenceUnitRootUrl();
    
    String getName();
    
    String getProviderClassName();
    
    boolean isUseQuotedIdentifiers();
    
    boolean isExcludeUnlistedClasses();
    
    PersistenceUnitTransactionType getTransactionType();
    
    ValidationMode getValidationMode();
    
    SharedCacheMode getSharedCacheMode();
    
    List<String> getManagedClassNames();
    
    List<String> getMappingFileNames();
    
    List<URL> getJarFileUrls();
    
    Object getNonJtaDataSource();
    
    Object getJtaDataSource();
    
    Properties getProperties();
    
    ClassLoader getClassLoader();
    
    ClassLoader getTempClassLoader();
    
    void pushClassTransformer(final EnhancementContext p0);
    
    ClassTransformer getClassTransformer();
}
