// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.LocalMetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.JavaTypeDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableSource;

public class EmbeddableSourceImpl extends AbstractHbmSourceNode implements EmbeddableSource
{
    private final EmbeddableMapping jaxbEmbeddableMapping;
    private final JavaTypeDescriptor typeDescriptor;
    private final AttributeRole attributeRoleBase;
    private final AttributePath attributePathBase;
    private final ToolingHintContext toolingHintContext;
    private final boolean isDynamic;
    private final boolean isUnique;
    private final List<AttributeSource> attributeSources;
    
    public EmbeddableSourceImpl(final MappingDocument mappingDocument, final EmbeddableSourceContainer container, final EmbeddableMapping jaxbEmbeddableMapping, final List attributeMappings, final boolean isDynamic, final boolean isUnique, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        super(mappingDocument);
        this.attributeRoleBase = container.getAttributeRoleBase();
        this.attributePathBase = container.getAttributePathBase();
        if (jaxbEmbeddableMapping instanceof ToolingHintContainer) {
            this.toolingHintContext = Helper.collectToolingHints(container.getToolingHintContextBaselineForEmbeddable(), (ToolingHintContainer)jaxbEmbeddableMapping);
        }
        else {
            this.toolingHintContext = container.getToolingHintContextBaselineForEmbeddable();
        }
        this.jaxbEmbeddableMapping = jaxbEmbeddableMapping;
        this.isDynamic = isDynamic;
        this.isUnique = isUnique;
        final String typeName = isDynamic ? jaxbEmbeddableMapping.getClazz() : mappingDocument.qualifyClassName(jaxbEmbeddableMapping.getClazz());
        this.typeDescriptor = new JavaTypeDescriptor() {
            @Override
            public String getName() {
                return typeName;
            }
        };
        this.attributeSources = new ArrayList<AttributeSource>();
        AttributesHelper.processAttributes(mappingDocument, new AttributesHelper.Callback() {
            @Override
            public AttributeSourceContainer getAttributeSourceContainer() {
                return EmbeddableSourceImpl.this;
            }
            
            @Override
            public void addAttributeSource(final AttributeSource attributeSource) {
                EmbeddableSourceImpl.this.attributeSources.add(attributeSource);
            }
        }, attributeMappings, logicalTableName, naturalIdMutability);
    }
    
    @Override
    public JavaTypeDescriptor getTypeDescriptor() {
        return this.typeDescriptor;
    }
    
    @Override
    public String getParentReferenceAttributeName() {
        return this.jaxbEmbeddableMapping.getParent();
    }
    
    @Override
    public boolean isDynamic() {
        return this.isDynamic;
    }
    
    @Override
    public boolean isUnique() {
        return this.isUnique;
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
        return this.metadataBuildingContext();
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.toolingHintContext;
    }
}
