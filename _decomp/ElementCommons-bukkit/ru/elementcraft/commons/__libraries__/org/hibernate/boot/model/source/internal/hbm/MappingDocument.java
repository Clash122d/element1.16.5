// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmResultSetMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedResultSetMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.HbmResultSetMappingDescriptor;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmIdentifierGeneratorDefinitionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNamedNativeQueryType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNamedQueryType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmAuxiliaryDatabaseObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFetchProfileType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFilterDefinitionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmClassRenameType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmTypeDefinitionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinitionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ObjectNameNormalizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.EntityInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.OverriddenMappingDefaults;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinitionRegistryStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MappingDefaults;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmHibernateMapping;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.MetadataSourceProcessor;

public class MappingDocument implements HbmLocalMetadataBuildingContext, MetadataSourceProcessor
{
    private static final Logger log;
    private final JaxbHbmHibernateMapping documentRoot;
    private final Origin origin;
    private final MetadataBuildingContext rootBuildingContext;
    private final MappingDefaults mappingDefaults;
    private final ToolingHintContext toolingHintContext;
    private final TypeDefinitionRegistryStandardImpl typeDefinitionRegistry;
    private final String contributor;
    
    public MappingDocument(final String contributor, final JaxbHbmHibernateMapping documentRoot, final Origin origin, final MetadataBuildingContext rootBuildingContext) {
        this.contributor = contributor;
        this.documentRoot = documentRoot;
        this.origin = origin;
        this.rootBuildingContext = rootBuildingContext;
        this.mappingDefaults = new OverriddenMappingDefaults.Builder(rootBuildingContext.getMappingDefaults()).setImplicitSchemaName(documentRoot.getSchema()).setImplicitCatalogName(documentRoot.getCatalog()).setImplicitPackageName(documentRoot.getPackage()).setImplicitPropertyAccessorName(documentRoot.getDefaultAccess()).setImplicitCascadeStyleName(documentRoot.getDefaultCascade()).setEntitiesImplicitlyLazy(documentRoot.isDefaultLazy()).setAutoImportEnabled(documentRoot.isAutoImport()).setPluralAttributesImplicitlyLazy(documentRoot.isDefaultLazy()).build();
        this.toolingHintContext = Helper.collectToolingHints(null, documentRoot);
        this.typeDefinitionRegistry = new TypeDefinitionRegistryStandardImpl(rootBuildingContext.getTypeDefinitionRegistry());
    }
    
    public JaxbHbmHibernateMapping getDocumentRoot() {
        return this.documentRoot;
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.toolingHintContext;
    }
    
    @Override
    public String determineEntityName(final EntityInfo entityElement) {
        return this.determineEntityName(entityElement.getEntityName(), entityElement.getName());
    }
    
    private static String qualifyIfNeeded(final String name, final String implicitPackageName) {
        if (name == null) {
            return null;
        }
        if (name.indexOf(46) < 0 && implicitPackageName != null) {
            return implicitPackageName + "." + name;
        }
        return name;
    }
    
    @Override
    public String determineEntityName(final String entityName, final String clazz) {
        return (entityName != null) ? entityName : qualifyIfNeeded(clazz, this.mappingDefaults.getImplicitPackageName());
    }
    
    @Override
    public String qualifyClassName(final String name) {
        return qualifyIfNeeded(name, this.mappingDefaults.getImplicitPackageName());
    }
    
    @Override
    public PersistentClass findEntityBinding(final String entityName, final String clazz) {
        return this.getMetadataCollector().getEntityBinding(this.determineEntityName(entityName, clazz));
    }
    
    @Override
    public Origin getOrigin() {
        return this.origin;
    }
    
    @Override
    public BootstrapContext getBootstrapContext() {
        return this.rootBuildingContext.getBootstrapContext();
    }
    
    @Override
    public MetadataBuildingOptions getBuildingOptions() {
        return this.rootBuildingContext.getBuildingOptions();
    }
    
    @Override
    public MappingDefaults getMappingDefaults() {
        return this.mappingDefaults;
    }
    
    @Override
    public InFlightMetadataCollector getMetadataCollector() {
        return this.rootBuildingContext.getMetadataCollector();
    }
    
    @Override
    public ObjectNameNormalizer getObjectNameNormalizer() {
        return this.rootBuildingContext.getObjectNameNormalizer();
    }
    
    @Override
    public TypeDefinitionRegistry getTypeDefinitionRegistry() {
        return this.typeDefinitionRegistry;
    }
    
    @Override
    public String getCurrentContributorName() {
        return this.contributor;
    }
    
    @Override
    public void prepare() {
    }
    
    @Override
    public void processTypeDefinitions() {
        for (final JaxbHbmTypeDefinitionType typeDef : this.documentRoot.getTypedef()) {
            TypeDefinitionBinder.processTypeDefinition(this, typeDef);
        }
    }
    
    @Override
    public void processQueryRenames() {
        for (final JaxbHbmClassRenameType renameBinding : this.documentRoot.getImport()) {
            final String name = this.qualifyClassName(renameBinding.getClazz());
            final String rename = (renameBinding.getRename() == null) ? StringHelper.unqualify(name) : renameBinding.getRename();
            this.getMetadataCollector().addImport(rename, name);
            MappingDocument.log.debugf("Import (query rename): %s -> %s", rename, name);
        }
    }
    
    @Override
    public void processFilterDefinitions() {
        for (final JaxbHbmFilterDefinitionType filterDefinitionBinding : this.documentRoot.getFilterDef()) {
            FilterDefinitionBinder.processFilterDefinition(this, filterDefinitionBinding);
        }
    }
    
    @Override
    public void processFetchProfiles() {
        for (final JaxbHbmFetchProfileType fetchProfileBinding : this.documentRoot.getFetchProfile()) {
            FetchProfileBinder.processFetchProfile(this, fetchProfileBinding);
        }
    }
    
    @Override
    public void processAuxiliaryDatabaseObjectDefinitions() {
        for (final JaxbHbmAuxiliaryDatabaseObjectType auxDbObjectBinding : this.documentRoot.getDatabaseObject()) {
            AuxiliaryDatabaseObjectBinder.processAuxiliaryDatabaseObject(this, auxDbObjectBinding);
        }
    }
    
    @Override
    public void processNamedQueries() {
        for (final JaxbHbmNamedQueryType namedQuery : this.documentRoot.getQuery()) {
            NamedQueryBinder.processNamedQuery(this, namedQuery);
        }
        for (final JaxbHbmNamedNativeQueryType namedQuery2 : this.documentRoot.getSqlQuery()) {
            NamedQueryBinder.processNamedNativeQuery(this, namedQuery2);
        }
    }
    
    @Override
    public void processIdentifierGenerators() {
        for (final JaxbHbmIdentifierGeneratorDefinitionType identifierGenerator : this.documentRoot.getIdentifierGenerator()) {
            IdentifierGeneratorDefinitionBinder.processIdentifierGeneratorDefinition(this, identifierGenerator);
        }
    }
    
    @Override
    public void prepareForEntityHierarchyProcessing() {
    }
    
    @Override
    public void processEntityHierarchies(final Set<String> processedEntityNames) {
    }
    
    @Override
    public void postProcessEntityHierarchies() {
    }
    
    @Override
    public void processResultSetMappings() {
        this.documentRoot.getResultset().forEach(hbmResultSetMapping -> this.getMetadataCollector().addResultSetMapping(new HbmResultSetMappingDescriptor(hbmResultSetMapping, this.rootBuildingContext)));
    }
    
    @Override
    public void finishUp() {
    }
    
    static {
        log = Logger.getLogger(MappingDocument.class);
    }
}
