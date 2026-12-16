// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.PluralAttributeInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmMapType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeIndexSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.Sortable;

public class PluralAttributeSourceMapImpl extends AbstractPluralAttributeSourceImpl implements IndexedPluralAttributeSource, Sortable
{
    private final String sorting;
    private final PluralAttributeIndexSource indexSource;
    private final String xmlNodeName;
    
    public PluralAttributeSourceMapImpl(final MappingDocument sourceMappingDocument, final JaxbHbmMapType jaxbMap, final AttributeSourceContainer container) {
        super(sourceMappingDocument, jaxbMap, container);
        this.xmlNodeName = jaxbMap.getNode();
        this.sorting = interpretSorting(jaxbMap.getSort());
        if (jaxbMap.getMapKey() != null) {
            this.indexSource = new PluralAttributeMapKeySourceBasicImpl(sourceMappingDocument, jaxbMap.getMapKey());
        }
        else if (jaxbMap.getIndex() != null) {
            this.indexSource = new PluralAttributeMapKeySourceBasicImpl(sourceMappingDocument, jaxbMap.getIndex());
        }
        else if (jaxbMap.getCompositeMapKey() != null) {
            this.indexSource = new PluralAttributeMapKeySourceEmbeddedImpl(sourceMappingDocument, this, jaxbMap.getCompositeMapKey());
        }
        else if (jaxbMap.getCompositeIndex() != null) {
            this.indexSource = new PluralAttributeMapKeySourceEmbeddedImpl(sourceMappingDocument, this, jaxbMap.getCompositeIndex());
        }
        else if (jaxbMap.getMapKeyManyToMany() != null) {
            this.indexSource = new PluralAttributeMapKeyManyToManySourceImpl(sourceMappingDocument, this, jaxbMap.getMapKeyManyToMany());
        }
        else if (jaxbMap.getIndexManyToMany() != null) {
            this.indexSource = new PluralAttributeMapKeyManyToManySourceImpl(sourceMappingDocument, this, jaxbMap.getIndexManyToMany());
        }
        else {
            if (jaxbMap.getIndexManyToAny() == null) {
                throw new AssertionFailure("No map key found");
            }
            this.indexSource = new PluralAttributeMapKeyManyToAnySourceImpl(sourceMappingDocument, this, jaxbMap.getIndexManyToAny());
        }
    }
    
    private static String interpretSorting(final String sort) {
        if (StringHelper.isEmpty(sort)) {
            return null;
        }
        if ("unsorted".equals(sort)) {
            return null;
        }
        return sort;
    }
    
    @Override
    public PluralAttributeIndexSource getIndexSource() {
        return this.indexSource;
    }
    
    @Override
    public PluralAttributeNature getNature() {
        return PluralAttributeNature.MAP;
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.MAP;
    }
    
    @Override
    public String getXmlNodeName() {
        return this.xmlNodeName;
    }
    
    @Override
    public boolean isSorted() {
        return this.sorting != null;
    }
    
    @Override
    public String getComparatorName() {
        return this.sorting;
    }
}
