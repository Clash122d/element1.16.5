// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.LocalMetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmToolingHintContainer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeKeyManyToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeKeyBasicAttributeType;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.JavaTypeDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableSource;

class IdClassSource implements EmbeddableSource
{
    private final JavaTypeDescriptor idClassDescriptor;
    private final RootEntitySourceImpl rootEntitySource;
    private final MappingDocument sourceMappingDocument;
    private final AttributePath attributePathBase;
    private final AttributeRole attributeRoleBase;
    private final List<AttributeSource> attributeSources;
    
    IdClassSource(final JavaTypeDescriptor idClassDescriptor, final RootEntitySourceImpl rootEntitySource, final MappingDocument sourceMappingDocument) {
        this.idClassDescriptor = idClassDescriptor;
        this.rootEntitySource = rootEntitySource;
        this.sourceMappingDocument = sourceMappingDocument;
        this.attributePathBase = rootEntitySource.getAttributePathBase().append("<IdClass>");
        this.attributeRoleBase = rootEntitySource.getAttributeRoleBase().append("<IdClass>");
        this.attributeSources = new ArrayList<AttributeSource>();
        for (final Object attribute : rootEntitySource.jaxbEntityMapping().getCompositeId().getKeyPropertyOrKeyManyToOne()) {
            if (attribute instanceof JaxbHbmCompositeKeyBasicAttributeType) {
                this.attributeSources.add(new CompositeIdentifierSingularAttributeSourceBasicImpl(sourceMappingDocument, this, (JaxbHbmCompositeKeyBasicAttributeType)attribute));
            }
            else {
                this.attributeSources.add(new CompositeIdentifierSingularAttributeSourceManyToOneImpl(sourceMappingDocument, this, (JaxbHbmCompositeKeyManyToOneType)attribute));
            }
        }
    }
    
    @Override
    public JavaTypeDescriptor getTypeDescriptor() {
        return this.idClassDescriptor;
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
        return this.rootEntitySource.getLocalMetadataBuildingContext();
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.rootEntitySource.getToolingHintContext();
    }
}
