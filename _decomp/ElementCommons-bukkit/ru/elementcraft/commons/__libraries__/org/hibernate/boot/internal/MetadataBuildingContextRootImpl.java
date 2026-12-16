// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinitionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinitionRegistryStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ObjectNameNormalizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MappingDefaults;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class MetadataBuildingContextRootImpl implements MetadataBuildingContext
{
    private final String contributor;
    private final BootstrapContext bootstrapContext;
    private final MetadataBuildingOptions options;
    private final MappingDefaults mappingDefaults;
    private final InFlightMetadataCollector metadataCollector;
    private final ObjectNameNormalizer objectNameNormalizer;
    private final TypeDefinitionRegistryStandardImpl typeDefinitionRegistry;
    
    public MetadataBuildingContextRootImpl(final String contributor, final BootstrapContext bootstrapContext, final MetadataBuildingOptions options, final InFlightMetadataCollector metadataCollector) {
        this.contributor = contributor;
        this.bootstrapContext = bootstrapContext;
        this.options = options;
        this.mappingDefaults = options.getMappingDefaults();
        this.metadataCollector = metadataCollector;
        this.objectNameNormalizer = new ObjectNameNormalizer() {
            @Override
            protected MetadataBuildingContext getBuildingContext() {
                return MetadataBuildingContextRootImpl.this;
            }
        };
        this.typeDefinitionRegistry = new TypeDefinitionRegistryStandardImpl();
    }
    
    @Override
    public BootstrapContext getBootstrapContext() {
        return this.bootstrapContext;
    }
    
    @Override
    public MetadataBuildingOptions getBuildingOptions() {
        return this.options;
    }
    
    @Override
    public MappingDefaults getMappingDefaults() {
        return this.mappingDefaults;
    }
    
    @Override
    public InFlightMetadataCollector getMetadataCollector() {
        return this.metadataCollector;
    }
    
    @Override
    public ObjectNameNormalizer getObjectNameNormalizer() {
        return this.objectNameNormalizer;
    }
    
    @Override
    public TypeDefinitionRegistryStandardImpl getTypeDefinitionRegistry() {
        return this.typeDefinitionRegistry;
    }
    
    @Override
    public String getCurrentContributorName() {
        return this.contributor;
    }
}
