// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.MetadataSourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SharedCacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ColumnOrderingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.WrapperArrayHandling;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.TimeZoneSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.IdentifierGeneratorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;

public abstract class AbstractDelegatingMetadataBuildingOptions implements MetadataBuildingOptions, JpaOrmXmlPersistenceUnitDefaultAware
{
    private final MetadataBuildingOptions delegate;
    
    public AbstractDelegatingMetadataBuildingOptions(final MetadataBuildingOptions delegate) {
        this.delegate = delegate;
    }
    
    protected MetadataBuildingOptions delegate() {
        return this.delegate;
    }
    
    @Override
    public StandardServiceRegistry getServiceRegistry() {
        return this.delegate.getServiceRegistry();
    }
    
    @Override
    public MappingDefaults getMappingDefaults() {
        return this.delegate.getMappingDefaults();
    }
    
    @Override
    public IdentifierGeneratorFactory getIdentifierGeneratorFactory() {
        return this.delegate.getIdentifierGeneratorFactory();
    }
    
    @Override
    public TimeZoneStorageStrategy getDefaultTimeZoneStorage() {
        return this.delegate.getDefaultTimeZoneStorage();
    }
    
    @Override
    public TimeZoneSupport getTimeZoneSupport() {
        return this.delegate.getTimeZoneSupport();
    }
    
    @Override
    public WrapperArrayHandling getWrapperArrayHandling() {
        return this.delegate.getWrapperArrayHandling();
    }
    
    @Override
    public List<BasicTypeRegistration> getBasicTypeRegistrations() {
        return this.delegate.getBasicTypeRegistrations();
    }
    
    @Override
    public List<CompositeUserType<?>> getCompositeUserTypes() {
        return this.delegate.getCompositeUserTypes();
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.delegate.getTypeConfiguration();
    }
    
    @Override
    public ImplicitNamingStrategy getImplicitNamingStrategy() {
        return this.delegate.getImplicitNamingStrategy();
    }
    
    @Override
    public PhysicalNamingStrategy getPhysicalNamingStrategy() {
        return this.delegate.getPhysicalNamingStrategy();
    }
    
    @Override
    public ColumnOrderingStrategy getColumnOrderingStrategy() {
        return this.delegate.getColumnOrderingStrategy();
    }
    
    @Override
    public SharedCacheMode getSharedCacheMode() {
        return this.delegate.getSharedCacheMode();
    }
    
    @Override
    public AccessType getImplicitCacheAccessType() {
        return this.delegate.getImplicitCacheAccessType();
    }
    
    @Override
    public boolean isMultiTenancyEnabled() {
        return this.delegate.isMultiTenancyEnabled();
    }
    
    @Override
    public boolean ignoreExplicitDiscriminatorsForJoinedInheritance() {
        return this.delegate.ignoreExplicitDiscriminatorsForJoinedInheritance();
    }
    
    @Override
    public boolean createImplicitDiscriminatorsForJoinedInheritance() {
        return this.delegate.createImplicitDiscriminatorsForJoinedInheritance();
    }
    
    @Override
    public boolean shouldImplicitlyForceDiscriminatorInSelect() {
        return this.delegate.shouldImplicitlyForceDiscriminatorInSelect();
    }
    
    @Override
    public boolean useNationalizedCharacterData() {
        return this.delegate.useNationalizedCharacterData();
    }
    
    @Override
    public boolean isSpecjProprietarySyntaxEnabled() {
        return this.delegate.isSpecjProprietarySyntaxEnabled();
    }
    
    @Override
    public boolean isNoConstraintByDefault() {
        return this.delegate.isNoConstraintByDefault();
    }
    
    @Override
    public List<MetadataSourceType> getSourceProcessOrdering() {
        return this.delegate.getSourceProcessOrdering();
    }
    
    @Override
    public void apply(final JpaOrmXmlPersistenceUnitDefaults jpaOrmXmlPersistenceUnitDefaults) {
        if (this.delegate instanceof JpaOrmXmlPersistenceUnitDefaultAware) {
            ((JpaOrmXmlPersistenceUnitDefaultAware)this.delegate).apply(jpaOrmXmlPersistenceUnitDefaults);
            return;
        }
        throw new HibernateException("AbstractDelegatingMetadataBuildingOptions delegate did not implement JpaOrmXmlPersistenceUnitDefaultAware; cannot delegate JpaOrmXmlPersistenceUnitDefaultAware#apply");
    }
    
    @Override
    public String getSchemaCharset() {
        return this.delegate.getSchemaCharset();
    }
    
    @Override
    public boolean isXmlMappingEnabled() {
        return this.delegate.isXmlMappingEnabled();
    }
    
    @Override
    public boolean isAllowExtensionsInCdi() {
        return this.delegate.isAllowExtensionsInCdi();
    }
}
