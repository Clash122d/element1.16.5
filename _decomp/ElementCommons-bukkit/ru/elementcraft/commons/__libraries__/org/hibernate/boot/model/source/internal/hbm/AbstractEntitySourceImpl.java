// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNamedNativeQueryType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNamedQueryType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.JpaCallbackSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SubclassEntitySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EntityHierarchySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSynchronizeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.CustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSecondaryTableType;
import java.util.HashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.SecondaryTableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.LocalMetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFilterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmRootEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFetchProfileType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.EntityInfo;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SecondaryTableSource;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.IdentifiableTypeSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EntityNamingSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmEntityBaseDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.FilterSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EntitySource;

public abstract class AbstractEntitySourceImpl extends AbstractHbmSourceNode implements EntitySource, Helper.InLineViewNameInferrer
{
    private static final FilterSource[] NO_FILTER_SOURCES;
    private final JaxbHbmEntityBaseDefinition jaxbEntityMapping;
    private final EntityNamingSource entityNamingSource;
    private final AttributeRole attributeRoleBase;
    private final AttributePath attributePathBase;
    private List<IdentifiableTypeSource> subclassEntitySources;
    private int inLineViewCount;
    private List<AttributeSource> attributeSources;
    private Map<String, SecondaryTableSource> secondaryTableMap;
    private final FilterSource[] filterSources;
    private final ToolingHintContext toolingHintContext;
    private EntityHierarchySourceImpl entityHierarchy;
    
    protected AbstractEntitySourceImpl(final MappingDocument sourceMappingDocument, final JaxbHbmEntityBaseDefinition jaxbEntityMapping) {
        super(sourceMappingDocument);
        this.subclassEntitySources = new ArrayList<IdentifiableTypeSource>();
        this.inLineViewCount = 0;
        this.jaxbEntityMapping = jaxbEntityMapping;
        this.entityNamingSource = extractEntityNamingSource(sourceMappingDocument, jaxbEntityMapping);
        this.attributePathBase = new AttributePath();
        this.attributeRoleBase = new AttributeRole(this.entityNamingSource.getEntityName());
        this.filterSources = this.buildFilterSources();
        for (final JaxbHbmFetchProfileType jaxbFetchProfile : jaxbEntityMapping.getFetchProfile()) {
            FetchProfileBinder.processFetchProfile(sourceMappingDocument, jaxbFetchProfile, (this.entityNamingSource.getClassName() != null) ? this.entityNamingSource.getClassName() : this.entityNamingSource.getEntityName());
        }
        this.toolingHintContext = Helper.collectToolingHints(sourceMappingDocument.getToolingHintContext(), jaxbEntityMapping);
    }
    
    public static EntityNamingSourceImpl extractEntityNamingSource(final MappingDocument sourceMappingDocument, final EntityInfo jaxbEntityMapping) {
        final String className = sourceMappingDocument.qualifyClassName(jaxbEntityMapping.getName());
        String entityName;
        String jpaEntityName;
        if (StringHelper.isNotEmpty(jaxbEntityMapping.getEntityName())) {
            entityName = jaxbEntityMapping.getEntityName();
            jpaEntityName = jaxbEntityMapping.getEntityName();
        }
        else {
            entityName = className;
            jpaEntityName = StringHelper.unqualify(className);
        }
        return new EntityNamingSourceImpl(entityName, className, jpaEntityName);
    }
    
    private FilterSource[] buildFilterSources() {
        if (!(this.jaxbEntityMapping() instanceof JaxbHbmRootEntityType)) {
            return AbstractEntitySourceImpl.NO_FILTER_SOURCES;
        }
        final JaxbHbmRootEntityType jaxbClassElement = (JaxbHbmRootEntityType)this.jaxbEntityMapping();
        final int size = jaxbClassElement.getFilter().size();
        if (size == 0) {
            return AbstractEntitySourceImpl.NO_FILTER_SOURCES;
        }
        final FilterSource[] results = new FilterSource[size];
        for (int i = 0; i < size; ++i) {
            final JaxbHbmFilterType element = jaxbClassElement.getFilter().get(i);
            results[i] = new FilterSourceImpl(this.sourceMappingDocument(), element);
        }
        return results;
    }
    
    @Override
    public String getXmlNodeName() {
        return this.jaxbEntityMapping.getNode();
    }
    
    @Override
    public LocalMetadataBuildingContext getLocalMetadataBuildingContext() {
        return super.metadataBuildingContext();
    }
    
    @Override
    public String getTypeName() {
        return this.entityNamingSource.getTypeName();
    }
    
    @Override
    public AttributePath getAttributePathBase() {
        return this.attributePathBase;
    }
    
    @Override
    public AttributeRole getAttributeRoleBase() {
        return this.attributeRoleBase;
    }
    
    @Override
    public Collection<IdentifiableTypeSource> getSubTypes() {
        return this.subclassEntitySources;
    }
    
    @Override
    public FilterSource[] getFilterSources() {
        return this.filterSources;
    }
    
    @Override
    public String inferInLineViewName() {
        return this.entityNamingSource.getEntityName() + "#" + ++this.inLineViewCount;
    }
    
    protected void afterInstantiation() {
        this.attributeSources = this.buildAttributeSources();
        this.secondaryTableMap = this.buildSecondaryTableMap();
    }
    
    protected List<AttributeSource> buildAttributeSources() {
        final List<AttributeSource> attributeSources = new ArrayList<AttributeSource>();
        final AttributesHelper.Callback attributeBuildingCallback = new AttributesHelper.Callback() {
            @Override
            public AttributeSourceContainer getAttributeSourceContainer() {
                return AbstractEntitySourceImpl.this;
            }
            
            @Override
            public void addAttributeSource(final AttributeSource attributeSource) {
                attributeSources.add(attributeSource);
            }
        };
        this.buildAttributeSources(attributeBuildingCallback);
        return attributeSources;
    }
    
    protected void buildAttributeSources(final AttributesHelper.Callback attributeBuildingCallback) {
        AttributesHelper.processAttributes(this.sourceMappingDocument(), attributeBuildingCallback, this.jaxbEntityMapping.getAttributes(), null, NaturalIdMutability.NOT_NATURAL_ID);
    }
    
    private Map<String, SecondaryTableSource> buildSecondaryTableMap() {
        if (!(this.jaxbEntityMapping instanceof SecondaryTableContainer)) {
            return Collections.emptyMap();
        }
        final HashMap<String, SecondaryTableSource> secondaryTableSourcesMap = new HashMap<String, SecondaryTableSource>();
        for (final JaxbHbmSecondaryTableType joinElement : ((SecondaryTableContainer)this.jaxbEntityMapping).getJoin()) {
            final SecondaryTableSourceImpl secondaryTableSource = new SecondaryTableSourceImpl(this.sourceMappingDocument(), joinElement, this.getEntityNamingSource(), this);
            final String logicalTableName = secondaryTableSource.getLogicalTableNameForContainedColumns();
            secondaryTableSourcesMap.put(logicalTableName, secondaryTableSource);
            AttributesHelper.processAttributes(this.sourceMappingDocument(), new AttributesHelper.Callback() {
                @Override
                public AttributeSourceContainer getAttributeSourceContainer() {
                    return AbstractEntitySourceImpl.this;
                }
                
                @Override
                public void addAttributeSource(final AttributeSource attributeSource) {
                    AbstractEntitySourceImpl.this.attributeSources.add(attributeSource);
                }
            }, joinElement.getAttributes(), logicalTableName, NaturalIdMutability.NOT_NATURAL_ID);
        }
        return secondaryTableSourcesMap;
    }
    
    protected JaxbHbmEntityBaseDefinition jaxbEntityMapping() {
        return this.jaxbEntityMapping;
    }
    
    @Override
    public Origin getOrigin() {
        return this.origin();
    }
    
    @Override
    public EntityNamingSource getEntityNamingSource() {
        return this.entityNamingSource;
    }
    
    @Override
    public Boolean isAbstract() {
        return this.jaxbEntityMapping().isAbstract();
    }
    
    @Override
    public boolean isLazy() {
        if (this.jaxbEntityMapping.isLazy() == null) {
            return this.metadataBuildingContext().getMappingDefaults().areEntitiesImplicitlyLazy();
        }
        return this.jaxbEntityMapping().isLazy();
    }
    
    @Override
    public String getProxy() {
        return this.jaxbEntityMapping.getProxy();
    }
    
    @Override
    public int getBatchSize() {
        return this.jaxbEntityMapping.getBatchSize();
    }
    
    @Override
    public boolean isDynamicInsert() {
        return this.jaxbEntityMapping.isDynamicInsert();
    }
    
    @Override
    public boolean isDynamicUpdate() {
        return this.jaxbEntityMapping.isDynamicUpdate();
    }
    
    @Override
    public boolean isSelectBeforeUpdate() {
        return this.jaxbEntityMapping.isSelectBeforeUpdate();
    }
    
    @Override
    public String getCustomPersisterClassName() {
        return this.metadataBuildingContext().qualifyClassName(this.jaxbEntityMapping.getPersister());
    }
    
    @Override
    public String getCustomLoaderName() {
        return (this.jaxbEntityMapping.getLoader() != null) ? this.jaxbEntityMapping.getLoader().getQueryRef() : null;
    }
    
    @Override
    public CustomSql getCustomSqlInsert() {
        return Helper.buildCustomSql(this.jaxbEntityMapping.getSqlInsert());
    }
    
    @Override
    public CustomSql getCustomSqlUpdate() {
        return Helper.buildCustomSql(this.jaxbEntityMapping.getSqlUpdate());
    }
    
    @Override
    public CustomSql getCustomSqlDelete() {
        return Helper.buildCustomSql(this.jaxbEntityMapping.getSqlDelete());
    }
    
    @Override
    public String[] getSynchronizedTableNames() {
        if (CollectionHelper.isEmpty(this.jaxbEntityMapping.getSynchronize())) {
            return StringHelper.EMPTY_STRINGS;
        }
        final int size = this.jaxbEntityMapping.getSynchronize().size();
        final String[] synchronizedTableNames = new String[size];
        for (int i = 0; i < size; ++i) {
            synchronizedTableNames[i] = this.jaxbEntityMapping.getSynchronize().get(i).getTable();
        }
        return synchronizedTableNames;
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.toolingHintContext;
    }
    
    @Override
    public List<AttributeSource> attributeSources() {
        return this.attributeSources;
    }
    
    public void injectHierarchy(final EntityHierarchySourceImpl entityHierarchy) {
        this.entityHierarchy = entityHierarchy;
    }
    
    @Override
    public EntityHierarchySource getHierarchy() {
        return this.entityHierarchy;
    }
    
    void add(final SubclassEntitySource subclassEntitySource) {
        this.add((SubclassEntitySourceImpl)subclassEntitySource);
    }
    
    void add(final SubclassEntitySourceImpl subclassEntitySource) {
        subclassEntitySource.injectHierarchy(this.entityHierarchy);
        this.entityHierarchy.processSubclass(subclassEntitySource);
        this.subclassEntitySources.add(subclassEntitySource);
    }
    
    @Override
    public Map<String, SecondaryTableSource> getSecondaryTableMap() {
        return this.secondaryTableMap;
    }
    
    @Override
    public List<JpaCallbackSource> getJpaCallbackClasses() {
        return Collections.emptyList();
    }
    
    @Override
    public List<JaxbHbmNamedQueryType> getNamedQueries() {
        return this.jaxbEntityMapping.getQuery();
    }
    
    @Override
    public List<JaxbHbmNamedNativeQueryType> getNamedNativeQueries() {
        return this.jaxbEntityMapping.getSqlQuery();
    }
    
    @Override
    public TruthValue quoteIdentifiersLocalToEntity() {
        return TruthValue.UNKNOWN;
    }
    
    static {
        NO_FILTER_SOURCES = new FilterSource[0];
    }
}
