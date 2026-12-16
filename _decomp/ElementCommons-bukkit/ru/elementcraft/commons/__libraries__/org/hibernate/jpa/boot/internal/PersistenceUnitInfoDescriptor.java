// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.enhance.EnhancingClassTransformerImpl;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementContext;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SharedCacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ValidationMode;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceUnitTransactionType;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ClassTransformer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceUnitInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi.PersistenceUnitDescriptor;

public class PersistenceUnitInfoDescriptor implements PersistenceUnitDescriptor
{
    private static final CoreMessageLogger LOGGER;
    private final PersistenceUnitInfo persistenceUnitInfo;
    private ClassTransformer classTransformer;
    
    public PersistenceUnitInfoDescriptor(final PersistenceUnitInfo persistenceUnitInfo) {
        this.persistenceUnitInfo = persistenceUnitInfo;
    }
    
    @Override
    public URL getPersistenceUnitRootUrl() {
        return this.persistenceUnitInfo.getPersistenceUnitRootUrl();
    }
    
    @Override
    public String getName() {
        return this.persistenceUnitInfo.getPersistenceUnitName();
    }
    
    @Override
    public Object getNonJtaDataSource() {
        return this.persistenceUnitInfo.getNonJtaDataSource();
    }
    
    @Override
    public Object getJtaDataSource() {
        return this.persistenceUnitInfo.getJtaDataSource();
    }
    
    @Override
    public String getProviderClassName() {
        return this.persistenceUnitInfo.getPersistenceProviderClassName();
    }
    
    @Override
    public PersistenceUnitTransactionType getTransactionType() {
        return this.persistenceUnitInfo.getTransactionType();
    }
    
    @Override
    public boolean isUseQuotedIdentifiers() {
        return false;
    }
    
    @Override
    public Properties getProperties() {
        return this.persistenceUnitInfo.getProperties();
    }
    
    @Override
    public ClassLoader getClassLoader() {
        return this.persistenceUnitInfo.getClassLoader();
    }
    
    @Override
    public ClassLoader getTempClassLoader() {
        return this.persistenceUnitInfo.getNewTempClassLoader();
    }
    
    @Override
    public boolean isExcludeUnlistedClasses() {
        return this.persistenceUnitInfo.excludeUnlistedClasses();
    }
    
    @Override
    public ValidationMode getValidationMode() {
        return this.persistenceUnitInfo.getValidationMode();
    }
    
    @Override
    public SharedCacheMode getSharedCacheMode() {
        return this.persistenceUnitInfo.getSharedCacheMode();
    }
    
    @Override
    public List<String> getManagedClassNames() {
        return this.persistenceUnitInfo.getManagedClassNames();
    }
    
    @Override
    public List<String> getMappingFileNames() {
        return this.persistenceUnitInfo.getMappingFileNames();
    }
    
    @Override
    public List<URL> getJarFileUrls() {
        return this.persistenceUnitInfo.getJarFileUrls();
    }
    
    @Override
    public void pushClassTransformer(final EnhancementContext enhancementContext) {
        if (this.classTransformer != null) {
            throw new PersistenceException("Persistence unit [" + this.persistenceUnitInfo.getPersistenceUnitName() + "] can only have a single class transformer.");
        }
        if (this.persistenceUnitInfo.getNewTempClassLoader() != null) {
            if (PersistenceUnitInfoDescriptor.LOGGER.isDebugEnabled()) {
                PersistenceUnitInfoDescriptor.LOGGER.debug("Pushing class transformers for PU named '" + this.getName() + "' on loading classloader " + enhancementContext.getLoadingClassLoader());
            }
            final EnhancingClassTransformerImpl classTransformer = new EnhancingClassTransformerImpl(enhancementContext);
            this.classTransformer = classTransformer;
            this.persistenceUnitInfo.addTransformer(classTransformer);
        }
    }
    
    @Override
    public ClassTransformer getClassTransformer() {
        return this.classTransformer;
    }
    
    static {
        LOGGER = CoreLogging.messageLogger(PersistenceUnitInfoDescriptor.class);
    }
}
