// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.LocalMetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmPropertiesType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.JavaTypeDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableSource;

public class EmbeddableSourceVirtualImpl extends AbstractHbmSourceNode implements EmbeddableSource
{
    private final JavaTypeDescriptor typeDescriptor;
    private final AttributeRole attributeRoleBase;
    private final AttributePath attributePathBase;
    private final List<AttributeSource> attributeSources;
    private final boolean isUnique;
    private final ToolingHintContext toolingHintContext;
    
    public EmbeddableSourceVirtualImpl(final MappingDocument mappingDocument, final AttributesHelper.Callback containingCallback, final EmbeddableSourceContainer container, final List attributeJaxbMappings, final String logicalTableName, final NaturalIdMutability naturalIdMutability, final JaxbHbmPropertiesType jaxbPropertiesGroup) {
        super(mappingDocument);
        this.typeDescriptor = new JavaTypeDescriptor() {
            @Override
            public String getName() {
                return null;
            }
        };
        this.attributeRoleBase = container.getAttributeRoleBase();
        this.attributePathBase = container.getAttributePathBase();
        this.attributeSources = new ArrayList<AttributeSource>();
        AttributesHelper.processAttributes(mappingDocument, new AttributesHelper.Callback() {
            @Override
            public AttributeSourceContainer getAttributeSourceContainer() {
                return EmbeddableSourceVirtualImpl.this;
            }
            
            @Override
            public void addAttributeSource(final AttributeSource attributeSource) {
                EmbeddableSourceVirtualImpl.this.attributeSources.add(attributeSource);
            }
        }, attributeJaxbMappings, logicalTableName, naturalIdMutability);
        this.isUnique = jaxbPropertiesGroup.isUnique();
        this.toolingHintContext = container.getToolingHintContextBaselineForEmbeddable();
    }
    
    @Override
    public JavaTypeDescriptor getTypeDescriptor() {
        return this.typeDescriptor;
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
