// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.PluralAttributeInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmBagCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.Orderable;

public class PluralAttributeSourceBagImpl extends AbstractPluralAttributeSourceImpl implements Orderable
{
    private final JaxbHbmBagCollectionType jaxbBagMapping;
    
    public PluralAttributeSourceBagImpl(final MappingDocument sourceMappingDocument, final JaxbHbmBagCollectionType jaxbBagMapping, final AttributeSourceContainer container) {
        super(sourceMappingDocument, jaxbBagMapping, container);
        this.jaxbBagMapping = jaxbBagMapping;
    }
    
    @Override
    public PluralAttributeNature getNature() {
        return PluralAttributeNature.BAG;
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.BAG;
    }
    
    @Override
    public String getXmlNodeName() {
        return this.jaxbBagMapping.getNode();
    }
    
    @Override
    public boolean isOrdered() {
        return StringHelper.isNotEmpty(this.getOrder());
    }
    
    @Override
    public String getOrder() {
        return this.jaxbBagMapping.getOrderBy();
    }
}
