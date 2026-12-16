// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeIndexNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmMapKeyCompositeType;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmTuplizerType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeIndexType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeMapKeySourceEmbedded;

public class PluralAttributeMapKeySourceEmbeddedImpl extends AbstractHbmSourceNode implements PluralAttributeMapKeySourceEmbedded
{
    private final EmbeddableSourceImpl embeddableSource;
    
    public PluralAttributeMapKeySourceEmbeddedImpl(final MappingDocument mappingDocument, final AbstractPluralAttributeSourceImpl pluralAttributeSource, final JaxbHbmCompositeIndexType jaxbCompositeIndexElement) {
        this(mappingDocument, pluralAttributeSource, new EmbeddableMapping() {
            @Override
            public String getClazz() {
                return jaxbCompositeIndexElement.getClazz();
            }
            
            @Override
            public List<JaxbHbmTuplizerType> getTuplizer() {
                return Collections.emptyList();
            }
            
            @Override
            public String getParent() {
                return null;
            }
        }, jaxbCompositeIndexElement.getAttributes());
    }
    
    public PluralAttributeMapKeySourceEmbeddedImpl(final MappingDocument mappingDocument, final AbstractPluralAttributeSourceImpl pluralAttributeSource, final JaxbHbmMapKeyCompositeType jaxbCompositeMapKey) {
        this(mappingDocument, pluralAttributeSource, new EmbeddableMapping() {
            @Override
            public String getClazz() {
                return jaxbCompositeMapKey.getClazz();
            }
            
            @Override
            public List<JaxbHbmTuplizerType> getTuplizer() {
                return Collections.emptyList();
            }
            
            @Override
            public String getParent() {
                return null;
            }
        }, jaxbCompositeMapKey.getAttributes());
    }
    
    private PluralAttributeMapKeySourceEmbeddedImpl(final MappingDocument mappingDocument, final AbstractPluralAttributeSourceImpl pluralAttributeSource, final EmbeddableMapping jaxbEmbeddable, final List attributeMappings) {
        super(mappingDocument);
        this.embeddableSource = new EmbeddableSourceImpl(mappingDocument, new EmbeddableSourceContainer() {
            @Override
            public AttributeRole getAttributeRoleBase() {
                return pluralAttributeSource.getAttributeRole().append("key");
            }
            
            @Override
            public AttributePath getAttributePathBase() {
                return pluralAttributeSource.getAttributePath().append("key");
            }
            
            @Override
            public ToolingHintContext getToolingHintContextBaselineForEmbeddable() {
                return pluralAttributeSource.getToolingHintContext();
            }
        }, jaxbEmbeddable, attributeMappings, false, false, null, NaturalIdMutability.NOT_NATURAL_ID);
    }
    
    @Override
    public PluralAttributeIndexNature getNature() {
        return PluralAttributeIndexNature.AGGREGATE;
    }
    
    @Override
    public EmbeddableSource getEmbeddableSource() {
        return this.embeddableSource;
    }
    
    @Override
    public HibernateTypeSource getTypeInformation() {
        return null;
    }
    
    @Override
    public String getXmlNodeName() {
        return null;
    }
}
