// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ClassTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementContext;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SharedCacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ValidationMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceUnitTransactionType;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi.PersistenceUnitDescriptor;

public class ParsedPersistenceXmlDescriptor implements PersistenceUnitDescriptor
{
    private final URL persistenceUnitRootUrl;
    private String name;
    private Object nonJtaDataSource;
    private Object jtaDataSource;
    private String providerClassName;
    private PersistenceUnitTransactionType transactionType;
    private boolean useQuotedIdentifiers;
    private boolean excludeUnlistedClasses;
    private ValidationMode validationMode;
    private SharedCacheMode sharedCacheMode;
    private final Properties properties;
    private final List<String> classes;
    private final List<String> mappingFiles;
    private final List<URL> jarFileUrls;
    
    public ParsedPersistenceXmlDescriptor(final URL persistenceUnitRootUrl) {
        this.properties = new Properties();
        this.classes = new ArrayList<String>();
        this.mappingFiles = new ArrayList<String>();
        this.jarFileUrls = new ArrayList<URL>();
        this.persistenceUnitRootUrl = persistenceUnitRootUrl;
    }
    
    @Override
    public URL getPersistenceUnitRootUrl() {
        return this.persistenceUnitRootUrl;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    @Override
    public Object getNonJtaDataSource() {
        return this.nonJtaDataSource;
    }
    
    public void setNonJtaDataSource(final Object nonJtaDataSource) {
        this.nonJtaDataSource = nonJtaDataSource;
    }
    
    @Override
    public Object getJtaDataSource() {
        return this.jtaDataSource;
    }
    
    public void setJtaDataSource(final Object jtaDataSource) {
        this.jtaDataSource = jtaDataSource;
    }
    
    @Override
    public String getProviderClassName() {
        return this.providerClassName;
    }
    
    public void setProviderClassName(final String providerClassName) {
        this.providerClassName = providerClassName;
    }
    
    @Override
    public PersistenceUnitTransactionType getTransactionType() {
        return this.transactionType;
    }
    
    public void setTransactionType(final PersistenceUnitTransactionType transactionType) {
        this.transactionType = transactionType;
    }
    
    @Override
    public boolean isUseQuotedIdentifiers() {
        return this.useQuotedIdentifiers;
    }
    
    public void setUseQuotedIdentifiers(final boolean useQuotedIdentifiers) {
        this.useQuotedIdentifiers = useQuotedIdentifiers;
    }
    
    @Override
    public Properties getProperties() {
        return this.properties;
    }
    
    @Override
    public boolean isExcludeUnlistedClasses() {
        return this.excludeUnlistedClasses;
    }
    
    public void setExcludeUnlistedClasses(final boolean excludeUnlistedClasses) {
        this.excludeUnlistedClasses = excludeUnlistedClasses;
    }
    
    @Override
    public ValidationMode getValidationMode() {
        return this.validationMode;
    }
    
    public void setValidationMode(final String validationMode) {
        this.validationMode = ValidationMode.valueOf(validationMode);
    }
    
    @Override
    public SharedCacheMode getSharedCacheMode() {
        return this.sharedCacheMode;
    }
    
    public void setSharedCacheMode(final String sharedCacheMode) {
        this.sharedCacheMode = SharedCacheMode.valueOf(sharedCacheMode);
    }
    
    @Override
    public List<String> getManagedClassNames() {
        return this.classes;
    }
    
    public void addClasses(final String... classes) {
        this.addClasses(Arrays.asList(classes));
    }
    
    public void addClasses(final List<String> classes) {
        this.classes.addAll(classes);
    }
    
    @Override
    public List<String> getMappingFileNames() {
        return this.mappingFiles;
    }
    
    public void addMappingFiles(final String... mappingFiles) {
        this.addMappingFiles(Arrays.asList(mappingFiles));
    }
    
    public void addMappingFiles(final List<String> mappingFiles) {
        this.mappingFiles.addAll(mappingFiles);
    }
    
    @Override
    public List<URL> getJarFileUrls() {
        return this.jarFileUrls;
    }
    
    public void addJarFileUrl(final URL jarFileUrl) {
        this.jarFileUrls.add(jarFileUrl);
    }
    
    @Override
    public ClassLoader getClassLoader() {
        return null;
    }
    
    @Override
    public ClassLoader getTempClassLoader() {
        return null;
    }
    
    @Override
    public void pushClassTransformer(final EnhancementContext enhancementContext) {
    }
    
    @Override
    public ClassTransformer getClassTransformer() {
        return null;
    }
}
