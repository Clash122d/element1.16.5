// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AssociationSource;

public abstract class AbstractPluralAssociationElementSourceImpl extends AbstractHbmSourceNode implements AssociationSource
{
    private final PluralAttributeSource pluralAttributeSource;
    
    public AbstractPluralAssociationElementSourceImpl(final MappingDocument mappingDocument, final PluralAttributeSource pluralAttributeSource) {
        super(mappingDocument);
        this.pluralAttributeSource = pluralAttributeSource;
    }
    
    @Override
    public AttributeSource getAttributeSource() {
        return this.pluralAttributeSource;
    }
    
    @Override
    public boolean isMappedBy() {
        return false;
    }
}
