// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmOneToManyCollectionElementType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementSourceOneToMany;

public class PluralAttributeElementSourceOneToManyImpl extends AbstractPluralAssociationElementSourceImpl implements PluralAttributeElementSourceOneToMany
{
    private final JaxbHbmOneToManyCollectionElementType jaxbOneToManyElement;
    private final String referencedEntityName;
    private final String cascadeString;
    
    public PluralAttributeElementSourceOneToManyImpl(final MappingDocument mappingDocument, final PluralAttributeSource pluralAttributeSource, final JaxbHbmOneToManyCollectionElementType jaxbOneToManyElement, final String cascadeString) {
        super(mappingDocument, pluralAttributeSource);
        this.jaxbOneToManyElement = jaxbOneToManyElement;
        this.cascadeString = cascadeString;
        this.referencedEntityName = (StringHelper.isNotEmpty(jaxbOneToManyElement.getEntityName()) ? jaxbOneToManyElement.getEntityName() : mappingDocument.qualifyClassName(jaxbOneToManyElement.getClazz()));
    }
    
    @Override
    public PluralAttributeElementNature getNature() {
        return PluralAttributeElementNature.ONE_TO_MANY;
    }
    
    @Override
    public String getReferencedEntityName() {
        return this.referencedEntityName;
    }
    
    @Override
    public boolean isIgnoreNotFound() {
        return this.jaxbOneToManyElement.getNotFound() != null && "ignore".equalsIgnoreCase(this.jaxbOneToManyElement.getNotFound().value());
    }
    
    @Override
    public String getXmlNodeName() {
        return this.jaxbOneToManyElement.getNode();
    }
}
