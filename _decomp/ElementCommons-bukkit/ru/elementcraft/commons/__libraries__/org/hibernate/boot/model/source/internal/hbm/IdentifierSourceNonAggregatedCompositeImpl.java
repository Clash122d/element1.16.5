// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.LocalMetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.EntityIdentifierNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.JavaTypeDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeIdType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.IdentifierSourceNonAggregatedComposite;

class IdentifierSourceNonAggregatedCompositeImpl implements IdentifierSourceNonAggregatedComposite, EmbeddableSource
{
    private final RootEntitySourceImpl rootEntitySource;
    private final AttributePath attributePathBase;
    private final AttributeRole attributeRoleBase;
    private final IdentifierGeneratorDefinition generatorDefinition;
    private final List attributeSources;
    private final EmbeddableSource idClassSource;
    private final ToolingHintContext toolingHintContext;
    
    IdentifierSourceNonAggregatedCompositeImpl(final RootEntitySourceImpl rootEntitySource) {
        this.rootEntitySource = rootEntitySource;
        this.attributePathBase = rootEntitySource.getAttributePathBase().append("<id>");
        this.attributeRoleBase = rootEntitySource.getAttributeRoleBase().append("<id>");
        this.generatorDefinition = EntityHierarchySourceImpl.interpretGeneratorDefinition(rootEntitySource.sourceMappingDocument(), rootEntitySource.getEntityNamingSource(), rootEntitySource.jaxbEntityMapping().getCompositeId().getGenerator());
        this.attributeSources = new ArrayList();
        AttributesHelper.processCompositeKeySubAttributes(rootEntitySource.sourceMappingDocument(), new AttributesHelper.Callback() {
            @Override
            public AttributeSourceContainer getAttributeSourceContainer() {
                return IdentifierSourceNonAggregatedCompositeImpl.this;
            }
            
            @Override
            public void addAttributeSource(final AttributeSource attributeSource) {
                IdentifierSourceNonAggregatedCompositeImpl.this.attributeSources.add(attributeSource);
            }
        }, rootEntitySource.jaxbEntityMapping().getCompositeId().getKeyPropertyOrKeyManyToOne());
        this.idClassSource = this.interpretIdClass(rootEntitySource.sourceMappingDocument(), rootEntitySource.jaxbEntityMapping().getCompositeId());
        this.toolingHintContext = Helper.collectToolingHints(rootEntitySource.getToolingHintContext(), rootEntitySource.jaxbEntityMapping().getCompositeId());
    }
    
    private EmbeddableSource interpretIdClass(final MappingDocument mappingDocument, final JaxbHbmCompositeIdType jaxbHbmCompositeIdMapping) {
        if (!jaxbHbmCompositeIdMapping.isMapped()) {
            return null;
        }
        final String className = jaxbHbmCompositeIdMapping.getClazz();
        if (StringHelper.isEmpty(className)) {
            return null;
        }
        final String idClassQualifiedName = mappingDocument.qualifyClassName(className);
        final JavaTypeDescriptor idClassTypeDescriptor = new JavaTypeDescriptor() {
            @Override
            public String getName() {
                return idClassQualifiedName;
            }
        };
        return new IdClassSource(idClassTypeDescriptor, this.rootEntitySource, mappingDocument);
    }
    
    @Override
    public List<SingularAttributeSource> getAttributeSourcesMakingUpIdentifier() {
        return this.attributeSources;
    }
    
    @Override
    public EmbeddableSource getIdClassSource() {
        return this.idClassSource;
    }
    
    @Override
    public IdentifierGeneratorDefinition getIndividualAttributeIdGenerator(final String identifierAttributeName) {
        return null;
    }
    
    @Override
    public IdentifierGeneratorDefinition getIdentifierGeneratorDescriptor() {
        return this.generatorDefinition;
    }
    
    @Override
    public EntityIdentifierNature getNature() {
        return EntityIdentifierNature.NON_AGGREGATED_COMPOSITE;
    }
    
    @Override
    public JavaTypeDescriptor getTypeDescriptor() {
        return null;
    }
    
    @Override
    public String getParentReferenceAttributeName() {
        return null;
    }
    
    @Override
    public boolean isDynamic() {
        return false;
    }
    
    @Override
    public boolean isUnique() {
        return false;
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
    public List<AttributeSource> attributeSources() {
        return this.attributeSources;
    }
    
    @Override
    public LocalMetadataBuildingContext getLocalMetadataBuildingContext() {
        return this.rootEntitySource.metadataBuildingContext();
    }
    
    @Override
    public EmbeddableSource getEmbeddableSource() {
        return this;
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.toolingHintContext;
    }
}
