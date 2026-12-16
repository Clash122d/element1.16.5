// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmTuplizerType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeCollectionElementType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementSourceEmbedded;

public class PluralAttributeElementSourceEmbeddedImpl extends AbstractHbmSourceNode implements PluralAttributeElementSourceEmbedded
{
    private final EmbeddableSourceImpl embeddableSource;
    private final ToolingHintContext toolingHintContext;
    
    public PluralAttributeElementSourceEmbeddedImpl(final MappingDocument mappingDocument, final AbstractPluralAttributeSourceImpl pluralAttributeSource, final JaxbHbmCompositeCollectionElementType jaxbCompositeElement) {
        super(mappingDocument);
        this.toolingHintContext = Helper.collectToolingHints(pluralAttributeSource.getToolingHintContext(), jaxbCompositeElement);
        this.embeddableSource = new EmbeddableSourceImpl(mappingDocument, new EmbeddableSourceContainer() {
            @Override
            public AttributeRole getAttributeRoleBase() {
                return pluralAttributeSource.getAttributeRole().append("element");
            }
            
            @Override
            public AttributePath getAttributePathBase() {
                return pluralAttributeSource.getAttributePath().append("element");
            }
            
            @Override
            public ToolingHintContext getToolingHintContextBaselineForEmbeddable() {
                return PluralAttributeElementSourceEmbeddedImpl.this.toolingHintContext;
            }
        }, new EmbeddableMapping() {
            @Override
            public String getClazz() {
                return jaxbCompositeElement.getClazz();
            }
            
            @Override
            public List<JaxbHbmTuplizerType> getTuplizer() {
                return jaxbCompositeElement.getTuplizer();
            }
            
            @Override
            public String getParent() {
                return (jaxbCompositeElement.getParent() == null) ? null : jaxbCompositeElement.getParent().getName();
            }
        }, jaxbCompositeElement.getAttributes(), false, false, null, NaturalIdMutability.NOT_NATURAL_ID);
    }
    
    @Override
    public PluralAttributeElementNature getNature() {
        return PluralAttributeElementNature.AGGREGATE;
    }
    
    @Override
    public EmbeddableSource getEmbeddableSource() {
        return this.embeddableSource;
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.toolingHintContext;
    }
}
