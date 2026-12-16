// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeIndexSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.PluralAttributeInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeSequentialIndexSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmListType;

public class PluralAttributeSourceListImpl extends AbstractPluralAttributeSourceImpl implements IndexedPluralAttributeSource
{
    private final JaxbHbmListType jaxbListMapping;
    private final PluralAttributeSequentialIndexSource indexSource;
    
    public PluralAttributeSourceListImpl(final MappingDocument sourceMappingDocument, final JaxbHbmListType jaxbListMapping, final AttributeSourceContainer container) {
        super(sourceMappingDocument, jaxbListMapping, container);
        this.jaxbListMapping = jaxbListMapping;
        if (jaxbListMapping.getListIndex() != null) {
            this.indexSource = new PluralAttributeSequentialIndexSourceImpl(this.sourceMappingDocument(), jaxbListMapping.getListIndex());
        }
        else {
            this.indexSource = new PluralAttributeSequentialIndexSourceImpl(this.sourceMappingDocument(), jaxbListMapping.getIndex());
        }
    }
    
    @Override
    public PluralAttributeIndexSource getIndexSource() {
        return this.indexSource;
    }
    
    @Override
    public PluralAttributeNature getNature() {
        return PluralAttributeNature.LIST;
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.LIST;
    }
    
    @Override
    public String getXmlNodeName() {
        return this.jaxbListMapping.getNode();
    }
}
