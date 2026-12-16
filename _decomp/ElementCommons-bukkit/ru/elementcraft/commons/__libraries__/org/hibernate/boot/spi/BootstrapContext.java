// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ManagedTypeRepresentationResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.CacheRegionDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.jandex.IndexView;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.ReflectionManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.ClassmateContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.IdentifierGeneratorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.MutableJpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface BootstrapContext
{
    StandardServiceRegistry getServiceRegistry();
    
    MutableJpaCompliance getJpaCompliance();
    
    TypeConfiguration getTypeConfiguration();
    
    SqmFunctionRegistry getFunctionRegistry();
    
    BeanInstanceProducer getCustomTypeProducer();
    
    MetadataBuildingOptions getMetadataBuildingOptions();
    
    default IdentifierGeneratorFactory getIdentifierGeneratorFactory() {
        return this.getMetadataBuildingOptions().getIdentifierGeneratorFactory();
    }
    
    boolean isJpaBootstrap();
    
    void markAsJpaBootstrap();
    
    ClassLoader getJpaTempClassLoader();
    
    ClassLoaderAccess getClassLoaderAccess();
    
    ClassmateContext getClassmateContext();
    
    ArchiveDescriptorFactory getArchiveDescriptorFactory();
    
    ScanOptions getScanOptions();
    
    ScanEnvironment getScanEnvironment();
    
    Object getScanner();
    
    @Internal
    ReflectionManager getReflectionManager();
    
    IndexView getJandexView();
    
    Map<String, SqmFunctionDescriptor> getSqlFunctions();
    
    Collection<AuxiliaryDatabaseObject> getAuxiliaryDatabaseObjectList();
    
    Collection<ConverterDescriptor> getAttributeConverters();
    
    Collection<CacheRegionDefinition> getCacheRegionDefinitions();
    
    ManagedTypeRepresentationResolver getRepresentationStrategySelector();
    
    void release();
    
    void registerAdHocBasicType(final BasicType<?> p0);
    
     <T> BasicType<T> resolveAdHocBasicType(final String p0);
}
