// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeIndexSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.PluralAttributeInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmPrimitiveArrayType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeSequentialIndexSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeSourceArray;

public class PluralAttributeSourcePrimitiveArrayImpl extends AbstractPluralAttributeSourceImpl implements PluralAttributeSourceArray
{
    private final PluralAttributeSequentialIndexSource indexSource;
    private final JaxbHbmPrimitiveArrayType jaxbArrayMapping;
    
    public PluralAttributeSourcePrimitiveArrayImpl(final MappingDocument sourceMappingDocument, final JaxbHbmPrimitiveArrayType jaxbArrayMapping, final AttributeSourceContainer container) {
        super(sourceMappingDocument, jaxbArrayMapping, container);
        this.jaxbArrayMapping = jaxbArrayMapping;
        if (jaxbArrayMapping.getListIndex() != null) {
            this.indexSource = new PluralAttributeSequentialIndexSourceImpl(this.sourceMappingDocument(), jaxbArrayMapping.getListIndex());
        }
        else {
            this.indexSource = new PluralAttributeSequentialIndexSourceImpl(this.sourceMappingDocument(), jaxbArrayMapping.getIndex());
        }
    }
    
    @Override
    public PluralAttributeIndexSource getIndexSource() {
        return this.indexSource;
    }
    
    @Override
    public PluralAttributeNature getNature() {
        return PluralAttributeNature.ARRAY;
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.PRIMITIVE_ARRAY;
    }
    
    @Override
    public String getXmlNodeName() {
        return this.jaxbArrayMapping.getNode();
    }
    
    @Override
    public String getElementClass() {
        return null;
    }
}
