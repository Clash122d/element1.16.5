// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.MetadataSourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.CacheRegionDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.Scanner;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanOptions;
import ru.elementcraft.commons.__libraries__.org.jboss.jandex.IndexView;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SharedCacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ColumnOrderingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MetadataBuilder;

public abstract class AbstractDelegatingMetadataBuilderImplementor<T extends MetadataBuilderImplementor> implements MetadataBuilderImplementor
{
    private final MetadataBuilderImplementor delegate;
    
    protected MetadataBuilderImplementor delegate() {
        return this.delegate;
    }
    
    public AbstractDelegatingMetadataBuilderImplementor(final MetadataBuilderImplementor delegate) {
        this.delegate = delegate;
    }
    
    protected abstract T getThis();
    
    @Override
    public MetadataBuilder applyImplicitSchemaName(final String implicitSchemaName) {
        this.delegate.applyImplicitSchemaName(implicitSchemaName);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyImplicitCatalogName(final String implicitCatalogName) {
        this.delegate.applyImplicitCatalogName(implicitCatalogName);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyImplicitNamingStrategy(final ImplicitNamingStrategy namingStrategy) {
        this.delegate.applyImplicitNamingStrategy(namingStrategy);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyPhysicalNamingStrategy(final PhysicalNamingStrategy namingStrategy) {
        this.delegate.applyPhysicalNamingStrategy(namingStrategy);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyColumnOrderingStrategy(final ColumnOrderingStrategy columnOrderingStrategy) {
        this.delegate.applyColumnOrderingStrategy(columnOrderingStrategy);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applySharedCacheMode(final SharedCacheMode cacheMode) {
        this.delegate.applySharedCacheMode(cacheMode);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyAccessType(final AccessType accessType) {
        this.delegate.applyAccessType(accessType);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyIndexView(final IndexView jandexView) {
        this.delegate.applyIndexView(jandexView);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyScanOptions(final ScanOptions scanOptions) {
        this.delegate.applyScanOptions(scanOptions);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyScanEnvironment(final ScanEnvironment scanEnvironment) {
        this.delegate.applyScanEnvironment(scanEnvironment);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyScanner(final Scanner scanner) {
        this.delegate.applyScanner(scanner);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyArchiveDescriptorFactory(final ArchiveDescriptorFactory factory) {
        this.delegate.applyArchiveDescriptorFactory(factory);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder enableExplicitDiscriminatorsForJoinedSubclassSupport(final boolean enabled) {
        this.delegate.enableExplicitDiscriminatorsForJoinedSubclassSupport(enabled);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder enableImplicitDiscriminatorsForJoinedSubclassSupport(final boolean enabled) {
        this.delegate.enableImplicitDiscriminatorsForJoinedSubclassSupport(enabled);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder enableImplicitForcingOfDiscriminatorsInSelect(final boolean supported) {
        this.delegate.enableImplicitForcingOfDiscriminatorsInSelect(supported);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder enableGlobalNationalizedCharacterDataSupport(final boolean enabled) {
        this.delegate.enableGlobalNationalizedCharacterDataSupport(enabled);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyBasicType(final BasicType<?> type) {
        this.delegate.applyBasicType(type);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyBasicType(final BasicType<?> type, final String... keys) {
        this.delegate.applyBasicType(type, keys);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyBasicType(final UserType<?> type, final String... keys) {
        this.delegate.applyBasicType(type, keys);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyTypes(final TypeContributor typeContributor) {
        this.delegate.applyTypes(typeContributor);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyCacheRegionDefinition(final CacheRegionDefinition cacheRegionDefinition) {
        this.delegate.applyCacheRegionDefinition(cacheRegionDefinition);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyTempClassLoader(final ClassLoader tempClassLoader) {
        this.delegate.applyTempClassLoader(tempClassLoader);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applySourceProcessOrdering(final MetadataSourceType... sourceTypes) {
        this.delegate.applySourceProcessOrdering(sourceTypes);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyFunctions(final FunctionContributor functionContributor) {
        this.delegate.applyFunctions(functionContributor);
        return this;
    }
    
    @Override
    public MetadataBuilder applySqlFunction(final String functionName, final SqmFunctionDescriptor function) {
        this.delegate.applySqlFunction(functionName, function);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyAuxiliaryDatabaseObject(final AuxiliaryDatabaseObject auxiliaryDatabaseObject) {
        this.delegate.applyAuxiliaryDatabaseObject(auxiliaryDatabaseObject);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyAttributeConverter(final ConverterDescriptor descriptor) {
        this.delegate.applyAttributeConverter(descriptor);
        return this.getThis();
    }
    
    @Override
    public <O, R> MetadataBuilder applyAttributeConverter(final Class<? extends AttributeConverter<O, R>> attributeConverterClass) {
        this.delegate.applyAttributeConverter((Class<? extends AttributeConverter<Object, Object>>)attributeConverterClass);
        return this.getThis();
    }
    
    @Override
    public <O, R> MetadataBuilder applyAttributeConverter(final Class<? extends AttributeConverter<O, R>> attributeConverterClass, final boolean autoApply) {
        this.delegate.applyAttributeConverter((Class<? extends AttributeConverter<Object, Object>>)attributeConverterClass, autoApply);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyAttributeConverter(final AttributeConverter attributeConverter) {
        this.delegate.applyAttributeConverter((AttributeConverter<Object, Object>)attributeConverter);
        return this.getThis();
    }
    
    @Override
    public MetadataBuilder applyAttributeConverter(final AttributeConverter attributeConverter, final boolean autoApply) {
        this.delegate.applyAttributeConverter(attributeConverter, autoApply);
        return this.getThis();
    }
    
    @Override
    public MetadataBuildingOptions getMetadataBuildingOptions() {
        return this.delegate.getMetadataBuildingOptions();
    }
    
    @Override
    public Metadata build() {
        return this.delegate.build();
    }
}
