// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.PluralAttributeInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSetType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.Sortable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.Orderable;

public class PluralAttributeSourceSetImpl extends AbstractPluralAttributeSourceImpl implements Orderable, Sortable
{
    private final JaxbHbmSetType jaxbSet;
    
    public PluralAttributeSourceSetImpl(final MappingDocument sourceMappingDocument, final JaxbHbmSetType jaxbSet, final AttributeSourceContainer container) {
        super(sourceMappingDocument, jaxbSet, container);
        this.jaxbSet = jaxbSet;
    }
    
    @Override
    public PluralAttributeNature getNature() {
        return PluralAttributeNature.SET;
    }
    
    @Override
    public boolean isSorted() {
        final String comparatorName = this.getComparatorName();
        return StringHelper.isNotEmpty(comparatorName) && !comparatorName.equals("unsorted");
    }
    
    @Override
    public String getComparatorName() {
        return this.jaxbSet.getSort();
    }
    
    @Override
    public boolean isOrdered() {
        return StringHelper.isNotEmpty(this.getOrder());
    }
    
    @Override
    public String getOrder() {
        return this.jaxbSet.getOrderBy();
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.SET;
    }
    
    @Override
    public String getXmlNodeName() {
        return this.jaxbSet.getNode();
    }
}
