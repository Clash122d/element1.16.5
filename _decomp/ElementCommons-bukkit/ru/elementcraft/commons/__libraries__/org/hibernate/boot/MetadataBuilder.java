// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.MetadataSourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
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

public interface MetadataBuilder
{
    MetadataBuilder applyImplicitCatalogName(final String p0);
    
    MetadataBuilder applyImplicitSchemaName(final String p0);
    
    MetadataBuilder applyImplicitNamingStrategy(final ImplicitNamingStrategy p0);
    
    MetadataBuilder applyPhysicalNamingStrategy(final PhysicalNamingStrategy p0);
    
    MetadataBuilder applyColumnOrderingStrategy(final ColumnOrderingStrategy p0);
    
    MetadataBuilder applySharedCacheMode(final SharedCacheMode p0);
    
    MetadataBuilder applyAccessType(final AccessType p0);
    
    MetadataBuilder applyIndexView(final IndexView p0);
    
    MetadataBuilder applyScanOptions(final ScanOptions p0);
    
    MetadataBuilder applyScanEnvironment(final ScanEnvironment p0);
    
    MetadataBuilder applyScanner(final Scanner p0);
    
    MetadataBuilder applyArchiveDescriptorFactory(final ArchiveDescriptorFactory p0);
    
    MetadataBuilder applyImplicitListSemantics(final CollectionClassification p0);
    
    MetadataBuilder enableExplicitDiscriminatorsForJoinedSubclassSupport(final boolean p0);
    
    MetadataBuilder enableImplicitDiscriminatorsForJoinedSubclassSupport(final boolean p0);
    
    MetadataBuilder enableImplicitForcingOfDiscriminatorsInSelect(final boolean p0);
    
    MetadataBuilder enableGlobalNationalizedCharacterDataSupport(final boolean p0);
    
    MetadataBuilder applyBasicType(final BasicType<?> p0);
    
    MetadataBuilder applyBasicType(final BasicType<?> p0, final String... p1);
    
    MetadataBuilder applyBasicType(final UserType<?> p0, final String... p1);
    
    MetadataBuilder applyTypes(final TypeContributor p0);
    
    MetadataBuilder applyCacheRegionDefinition(final CacheRegionDefinition p0);
    
    MetadataBuilder applyTempClassLoader(final ClassLoader p0);
    
    @Deprecated(since = "6", forRemoval = true)
    MetadataBuilder applySourceProcessOrdering(final MetadataSourceType... p0);
    
    MetadataBuilder applyFunctions(final FunctionContributor p0);
    
    MetadataBuilder applySqlFunction(final String p0, final SqmFunctionDescriptor p1);
    
    MetadataBuilder applyAuxiliaryDatabaseObject(final AuxiliaryDatabaseObject p0);
    
    MetadataBuilder applyAttributeConverter(final ConverterDescriptor p0);
    
     <O, R> MetadataBuilder applyAttributeConverter(final Class<? extends AttributeConverter<O, R>> p0);
    
     <O, R> MetadataBuilder applyAttributeConverter(final Class<? extends AttributeConverter<O, R>> p0, final boolean p1);
    
     <O, R> MetadataBuilder applyAttributeConverter(final AttributeConverter<O, R> p0);
    
    MetadataBuilder applyAttributeConverter(final AttributeConverter<?, ?> p0, final boolean p1);
    
    Metadata build();
}
