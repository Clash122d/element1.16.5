// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.MetadataSourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SharedCacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ColumnOrderingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal.StandardCollectionSemanticsResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemanticsResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.ManagedTypeRepresentationResolverStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ManagedTypeRepresentationResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.WrapperArrayHandling;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.TimeZoneSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.IdentifierGeneratorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;

public interface MetadataBuildingOptions
{
    StandardServiceRegistry getServiceRegistry();
    
    MappingDefaults getMappingDefaults();
    
    IdentifierGeneratorFactory getIdentifierGeneratorFactory();
    
    TimeZoneStorageStrategy getDefaultTimeZoneStorage();
    
    TimeZoneSupport getTimeZoneSupport();
    
    WrapperArrayHandling getWrapperArrayHandling();
    
    default ManagedTypeRepresentationResolver getManagedTypeRepresentationResolver() {
        return ManagedTypeRepresentationResolverStandard.INSTANCE;
    }
    
    default CollectionSemanticsResolver getPersistentCollectionRepresentationResolver() {
        return StandardCollectionSemanticsResolver.INSTANCE;
    }
    
    List<BasicTypeRegistration> getBasicTypeRegistrations();
    
    List<CompositeUserType<?>> getCompositeUserTypes();
    
    ImplicitNamingStrategy getImplicitNamingStrategy();
    
    PhysicalNamingStrategy getPhysicalNamingStrategy();
    
    ColumnOrderingStrategy getColumnOrderingStrategy();
    
    SharedCacheMode getSharedCacheMode();
    
    AccessType getImplicitCacheAccessType();
    
    boolean isMultiTenancyEnabled();
    
    TypeConfiguration getTypeConfiguration();
    
    boolean ignoreExplicitDiscriminatorsForJoinedInheritance();
    
    boolean createImplicitDiscriminatorsForJoinedInheritance();
    
    boolean shouldImplicitlyForceDiscriminatorInSelect();
    
    boolean useNationalizedCharacterData();
    
    boolean isSpecjProprietarySyntaxEnabled();
    
    boolean isNoConstraintByDefault();
    
    List<MetadataSourceType> getSourceProcessOrdering();
    
    default String getSchemaCharset() {
        return null;
    }
    
    default boolean isXmlMappingEnabled() {
        return true;
    }
    
    boolean isAllowExtensionsInCdi();
    
    @Deprecated(forRemoval = true)
    default boolean disallowExtensionsInCdi() {
        return !this.isAllowExtensionsInCdi();
    }
}
