// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EntitySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmGeneratorSpecificationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EntityNamingSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmPolymorphismEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmMultiTenancyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.EntityNaming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SizeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmEntityDiscriminatorType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmRootEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeIdType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSimpleIdType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import java.util.Locale;
import java.util.HashSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.InheritanceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.Caching;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.MultiTenancySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.DiscriminatorSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.VersionAttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.IdentifierSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EntityHierarchySource;

public class EntityHierarchySourceImpl implements EntityHierarchySource
{
    private final RootEntitySourceImpl rootEntitySource;
    private final MappingDocument rootEntityMappingDocument;
    private final IdentifierSource identifierSource;
    private final VersionAttributeSource versionAttributeSource;
    private final DiscriminatorSource discriminatorSource;
    private final MultiTenancySource multiTenancySource;
    private final Caching caching;
    private final Caching naturalIdCaching;
    private InheritanceType hierarchyInheritanceType;
    private Set<String> collectedEntityNames;
    
    public EntityHierarchySourceImpl(final RootEntitySourceImpl rootEntitySource, final MappingDocument rootEntityMappingDocument) {
        this.hierarchyInheritanceType = InheritanceType.NO_INHERITANCE;
        this.collectedEntityNames = new HashSet<String>();
        this.rootEntitySource = rootEntitySource;
        this.rootEntityMappingDocument = rootEntityMappingDocument;
        this.rootEntitySource.injectHierarchy(this);
        this.identifierSource = interpretIdentifierSource(rootEntitySource);
        this.versionAttributeSource = interpretVersionSource(rootEntitySource);
        this.discriminatorSource = interpretDiscriminatorSource(rootEntitySource);
        this.multiTenancySource = interpretMultiTenancySource(rootEntitySource);
        this.caching = Helper.createCaching(this.entityElement().getCache());
        this.naturalIdCaching = Helper.createNaturalIdCaching(rootEntitySource.jaxbEntityMapping().getNaturalIdCache());
        this.collectedEntityNames.add(rootEntitySource.getEntityNamingSource().getEntityName());
    }
    
    public MappingDocument getRootEntityMappingDocument() {
        return this.rootEntityMappingDocument;
    }
    
    private static IdentifierSource interpretIdentifierSource(final RootEntitySourceImpl rootEntitySource) {
        final JaxbHbmSimpleIdType simpleId = rootEntitySource.jaxbEntityMapping().getId();
        final JaxbHbmCompositeIdType compositeId = rootEntitySource.jaxbEntityMapping().getCompositeId();
        if (simpleId == null && compositeId == null) {
            throw new MappingException(String.format(Locale.ROOT, "Entity [%s] did not define an identifier", rootEntitySource.getEntityNamingSource().getEntityName()), rootEntitySource.origin());
        }
        if (simpleId != null) {
            return new IdentifierSourceSimpleImpl(rootEntitySource);
        }
        if (compositeId.isMapped() && StringHelper.isEmpty(compositeId.getClazz())) {
            throw new MappingException("mapped composite identifier must name component class to use.", rootEntitySource.origin());
        }
        if (StringHelper.isEmpty(compositeId.getName())) {
            if (compositeId.isMapped() && StringHelper.isEmpty(compositeId.getClazz())) {
                throw new MappingException("mapped composite identifier must name component class to use.", rootEntitySource.origin());
            }
            return new IdentifierSourceNonAggregatedCompositeImpl(rootEntitySource);
        }
        else {
            if (compositeId.isMapped()) {
                throw new MappingException("cannot combine mapped=\"true\" with specified name", rootEntitySource.origin());
            }
            return new IdentifierSourceAggregatedCompositeImpl(rootEntitySource);
        }
    }
    
    private static VersionAttributeSource interpretVersionSource(final RootEntitySourceImpl rootEntitySource) {
        final JaxbHbmRootEntityType entityElement = rootEntitySource.jaxbEntityMapping();
        if (entityElement.getVersion() != null) {
            return new VersionAttributeSourceImpl(rootEntitySource.sourceMappingDocument(), rootEntitySource, entityElement.getVersion());
        }
        if (entityElement.getTimestamp() != null) {
            return new TimestampAttributeSourceImpl(rootEntitySource.sourceMappingDocument(), rootEntitySource, entityElement.getTimestamp());
        }
        return null;
    }
    
    private static DiscriminatorSource interpretDiscriminatorSource(final RootEntitySourceImpl rootEntitySource) {
        final JaxbHbmEntityDiscriminatorType jaxbDiscriminatorMapping = rootEntitySource.jaxbEntityMapping().getDiscriminator();
        if (jaxbDiscriminatorMapping == null) {
            return null;
        }
        final RelationalValueSource relationalValueSource = RelationalValueSourceHelper.buildValueSource(rootEntitySource.sourceMappingDocument(), null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            private List columnOrFormulas;
            
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.DISCRIMINATOR;
            }
            
            @Override
            public String getSourceName() {
                return null;
            }
            
            @Override
            public SizeSource getSizeSource() {
                return Helper.interpretSizeSource(jaxbDiscriminatorMapping.getLength(), null, (Integer)null);
            }
            
            @Override
            public String getFormulaAttribute() {
                return jaxbDiscriminatorMapping.getFormulaAttribute();
            }
            
            @Override
            public String getColumnAttribute() {
                return jaxbDiscriminatorMapping.getColumnAttribute();
            }
            
            @Override
            public List getColumnOrFormulaElements() {
                if (this.columnOrFormulas == null) {
                    if (jaxbDiscriminatorMapping.getColumn() != null) {
                        if (jaxbDiscriminatorMapping.getFormula() != null) {
                            throw new MappingException(String.format(Locale.ENGLISH, "discriminator mapping [%s] named both <column/> and <formula/>, but only one or other allowed", rootEntitySource.getEntityNamingSource().getEntityName()), rootEntitySource.sourceMappingDocument().getOrigin());
                        }
                        this.columnOrFormulas = Collections.singletonList(jaxbDiscriminatorMapping.getColumn());
                    }
                    else if (jaxbDiscriminatorMapping.getFormula() != null) {
                        this.columnOrFormulas = Collections.singletonList(jaxbDiscriminatorMapping.getFormula());
                    }
                    else {
                        this.columnOrFormulas = Collections.emptyList();
                    }
                }
                return this.columnOrFormulas;
            }
            
            @Override
            public Boolean isNullable() {
                return !jaxbDiscriminatorMapping.isNotNull();
            }
        });
        return new DiscriminatorSource() {
            @Override
            public EntityNaming getEntityNaming() {
                return rootEntitySource.getEntityNamingSource();
            }
            
            @Override
            public MetadataBuildingContext getBuildingContext() {
                return rootEntitySource.metadataBuildingContext();
            }
            
            @Override
            public RelationalValueSource getDiscriminatorRelationalValueSource() {
                return relationalValueSource;
            }
            
            @Override
            public String getExplicitHibernateTypeName() {
                return jaxbDiscriminatorMapping.getType();
            }
            
            @Override
            public boolean isForced() {
                return jaxbDiscriminatorMapping.isForce();
            }
            
            @Override
            public boolean isInserted() {
                return jaxbDiscriminatorMapping.isInsert();
            }
        };
    }
    
    private static MultiTenancySource interpretMultiTenancySource(final RootEntitySourceImpl rootEntitySource) {
        final JaxbHbmMultiTenancyType jaxbMultiTenancy = rootEntitySource.jaxbEntityMapping().getMultiTenancy();
        if (jaxbMultiTenancy == null) {
            return null;
        }
        final RelationalValueSource relationalValueSource = RelationalValueSourceHelper.buildValueSource(rootEntitySource.sourceMappingDocument(), null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            private List columnOrFormulas;
            
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.MULTI_TENANCY;
            }
            
            @Override
            public String getSourceName() {
                return null;
            }
            
            @Override
            public String getFormulaAttribute() {
                return jaxbMultiTenancy.getFormulaAttribute();
            }
            
            @Override
            public String getColumnAttribute() {
                return jaxbMultiTenancy.getColumnAttribute();
            }
            
            @Override
            public List getColumnOrFormulaElements() {
                if (this.columnOrFormulas == null) {
                    if (jaxbMultiTenancy.getColumn() != null) {
                        if (jaxbMultiTenancy.getFormula() != null) {
                            throw new MappingException(String.format(Locale.ENGLISH, "discriminator mapping [%s] named both <column/> and <formula/>, but only one or other allowed", rootEntitySource.getEntityNamingSource().getEntityName()), rootEntitySource.sourceMappingDocument().getOrigin());
                        }
                        this.columnOrFormulas = Collections.singletonList(jaxbMultiTenancy.getColumn());
                    }
                    else if (jaxbMultiTenancy.getFormula() != null) {
                        this.columnOrFormulas = Collections.singletonList(jaxbMultiTenancy.getColumn());
                    }
                    else {
                        this.columnOrFormulas = Collections.emptyList();
                    }
                }
                return this.columnOrFormulas;
            }
            
            @Override
            public Boolean isNullable() {
                return false;
            }
        });
        return new MultiTenancySource() {
            @Override
            public RelationalValueSource getRelationalValueSource() {
                return relationalValueSource;
            }
            
            @Override
            public boolean isShared() {
                return jaxbMultiTenancy.isShared();
            }
            
            @Override
            public boolean bindAsParameter() {
                return jaxbMultiTenancy.isBindAsParam();
            }
        };
    }
    
    @Override
    public InheritanceType getHierarchyInheritanceType() {
        return this.hierarchyInheritanceType;
    }
    
    @Override
    public RootEntitySourceImpl getRoot() {
        return this.rootEntitySource;
    }
    
    public void processSubclass(final SubclassEntitySourceImpl subclassEntitySource) {
        final InheritanceType inheritanceType = Helper.interpretInheritanceType(subclassEntitySource.jaxbEntityMapping());
        if (this.hierarchyInheritanceType == InheritanceType.NO_INHERITANCE) {
            this.hierarchyInheritanceType = inheritanceType;
        }
        else if (this.hierarchyInheritanceType != inheritanceType) {
            throw new MappingException("Mixed inheritance strategies not supported", subclassEntitySource.getOrigin());
        }
        this.collectedEntityNames.add(subclassEntitySource.getEntityNamingSource().getEntityName());
    }
    
    protected JaxbHbmRootEntityType entityElement() {
        return this.rootEntitySource.jaxbEntityMapping();
    }
    
    @Override
    public IdentifierSource getIdentifierSource() {
        return this.identifierSource;
    }
    
    @Override
    public VersionAttributeSource getVersionAttributeSource() {
        return this.versionAttributeSource;
    }
    
    @Override
    public boolean isMutable() {
        return this.entityElement().isMutable();
    }
    
    @Override
    public boolean isExplicitPolymorphism() {
        return JaxbHbmPolymorphismEnum.EXPLICIT == this.entityElement().getPolymorphism();
    }
    
    @Override
    public String getWhere() {
        return this.entityElement().getWhere();
    }
    
    @Override
    public String getRowId() {
        return this.entityElement().getRowid();
    }
    
    @Override
    public OptimisticLockStyle getOptimisticLockStyle() {
        return this.entityElement().getOptimisticLock();
    }
    
    @Override
    public Caching getCaching() {
        return this.caching;
    }
    
    @Override
    public Caching getNaturalIdCaching() {
        return this.naturalIdCaching;
    }
    
    @Override
    public DiscriminatorSource getDiscriminatorSource() {
        return this.discriminatorSource;
    }
    
    @Override
    public MultiTenancySource getMultiTenancySource() {
        return this.multiTenancySource;
    }
    
    static IdentifierGeneratorDefinition interpretGeneratorDefinition(final MappingDocument mappingDocument, final EntityNamingSource entityNaming, final JaxbHbmGeneratorSpecificationType jaxbGeneratorMapping) {
        if (jaxbGeneratorMapping == null) {
            return null;
        }
        final String generatorName = jaxbGeneratorMapping.getClazz();
        IdentifierGeneratorDefinition identifierGeneratorDefinition = mappingDocument.getMetadataCollector().getIdentifierGenerator(generatorName);
        if (identifierGeneratorDefinition == null) {
            identifierGeneratorDefinition = new IdentifierGeneratorDefinition(entityNaming.getEntityName() + "." + generatorName, generatorName, Helper.extractParameters(jaxbGeneratorMapping.getConfigParameters()));
        }
        return identifierGeneratorDefinition;
    }
    
    public Set<String> getContainedEntityNames() {
        return this.collectedEntityNames;
    }
}
