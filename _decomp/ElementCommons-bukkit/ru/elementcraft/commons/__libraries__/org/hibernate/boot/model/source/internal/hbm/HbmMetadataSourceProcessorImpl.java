// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import java.util.Set;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmHibernateMapping;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.BindableMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.spi.ManagedResources;
import java.util.List;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.MetadataSourceProcessor;

public class HbmMetadataSourceProcessorImpl implements MetadataSourceProcessor
{
    private static final Logger log;
    private final MetadataBuildingContext rootBuildingContext;
    private Collection<MappingDocument> mappingDocuments;
    private final ModelBinder modelBinder;
    private List<EntityHierarchySourceImpl> entityHierarchies;
    
    public HbmMetadataSourceProcessorImpl(final ManagedResources managedResources, final MetadataBuildingContext rootBuildingContext) {
        this(managedResources.getXmlMappingBindings(), rootBuildingContext);
    }
    
    public HbmMetadataSourceProcessorImpl(final Collection<Binding<BindableMappingDescriptor>> xmlBindings, final MetadataBuildingContext rootBuildingContext) {
        this.rootBuildingContext = rootBuildingContext;
        final EntityHierarchyBuilder hierarchyBuilder = new EntityHierarchyBuilder();
        this.mappingDocuments = new ArrayList<MappingDocument>();
        for (final Binding<BindableMappingDescriptor> xmlBinding : xmlBindings) {
            if (!(xmlBinding.getRoot() instanceof JaxbHbmHibernateMapping)) {
                continue;
            }
            final MappingDocument mappingDocument = new MappingDocument("orm", xmlBinding.getRoot(), xmlBinding.getOrigin(), rootBuildingContext);
            this.mappingDocuments.add(mappingDocument);
            hierarchyBuilder.indexMappingDocument(mappingDocument);
        }
        this.entityHierarchies = hierarchyBuilder.buildHierarchies();
        this.modelBinder = ModelBinder.prepare(rootBuildingContext);
    }
    
    @Override
    public void prepare() {
        for (final MappingDocument mappingDocument : this.mappingDocuments) {
            mappingDocument.prepare();
        }
    }
    
    @Override
    public void processTypeDefinitions() {
        for (final MappingDocument mappingDocument : this.mappingDocuments) {
            mappingDocument.processTypeDefinitions();
        }
    }
    
    @Override
    public void processQueryRenames() {
        for (final MappingDocument mappingDocument : this.mappingDocuments) {
            mappingDocument.processQueryRenames();
        }
    }
    
    @Override
    public void processNamedQueries() {
        for (final MappingDocument mappingDocument : this.mappingDocuments) {
            mappingDocument.processNamedQueries();
        }
    }
    
    @Override
    public void processAuxiliaryDatabaseObjectDefinitions() {
        for (final MappingDocument mappingDocument : this.mappingDocuments) {
            mappingDocument.processAuxiliaryDatabaseObjectDefinitions();
        }
    }
    
    @Override
    public void processFilterDefinitions() {
        for (final MappingDocument mappingDocument : this.mappingDocuments) {
            mappingDocument.processFilterDefinitions();
        }
    }
    
    @Override
    public void processFetchProfiles() {
        for (final MappingDocument mappingDocument : this.mappingDocuments) {
            mappingDocument.processFetchProfiles();
        }
    }
    
    @Override
    public void processIdentifierGenerators() {
        for (final MappingDocument mappingDocument : this.mappingDocuments) {
            mappingDocument.processIdentifierGenerators();
        }
    }
    
    @Override
    public void prepareForEntityHierarchyProcessing() {
    }
    
    @Override
    public void processEntityHierarchies(final Set<String> processedEntityNames) {
    Label_0010:
        for (final EntityHierarchySourceImpl entityHierarchy : this.entityHierarchies) {
            for (final String entityName : entityHierarchy.getContainedEntityNames()) {
                if (processedEntityNames.contains(entityName)) {
                    if (HbmMetadataSourceProcessorImpl.log.isDebugEnabled()) {
                        HbmMetadataSourceProcessorImpl.log.debugf("Skipping HBM processing of entity hierarchy [%s], as at least one entity [%s] has been processed", entityHierarchy.getRoot().getEntityNamingSource().getEntityName(), entityName);
                        continue Label_0010;
                    }
                    continue Label_0010;
                }
            }
            this.modelBinder.bindEntityHierarchy(entityHierarchy);
            processedEntityNames.addAll(entityHierarchy.getContainedEntityNames());
        }
    }
    
    @Override
    public void postProcessEntityHierarchies() {
    }
    
    @Override
    public void processResultSetMappings() {
        for (final MappingDocument mappingDocument : this.mappingDocuments) {
            mappingDocument.processResultSetMappings();
        }
    }
    
    @Override
    public void finishUp() {
        for (final MappingDocument mappingDocument : this.mappingDocuments) {
            mappingDocument.finishUp();
        }
    }
    
    static {
        log = Logger.getLogger(HbmMetadataSourceProcessorImpl.class);
    }
}
