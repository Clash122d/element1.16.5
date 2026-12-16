// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddedAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSourceEmbedded;

public abstract class AbstractSingularAttributeSourceEmbeddedImpl extends AbstractHbmSourceNode implements SingularAttributeSourceEmbedded
{
    private final EmbeddedAttributeMapping jaxbEmbeddedAttributeMapping;
    private final EmbeddableSource embeddableSource;
    private NaturalIdMutability naturalIdMutability;
    
    protected AbstractSingularAttributeSourceEmbeddedImpl(final MappingDocument sourceMappingDocument, final AttributeSourceContainer container, final EmbeddedAttributeMapping embeddedAttributeMapping, final List nestedAttributeMappings, final boolean isDynamic, final NaturalIdMutability naturalIdMutability, final String logicalTableName) {
        this(sourceMappingDocument, embeddedAttributeMapping, new EmbeddableSourceImpl(sourceMappingDocument, new EmbeddableSourceContainer() {
            final AttributeRole role = container.getAttributeRoleBase().append(embeddedAttributeMapping.getName());
            final AttributePath path = container.getAttributePathBase().append(embeddedAttributeMapping.getName());
            final ToolingHintContext toolingHintContext = Helper.collectToolingHints(sourceMappingDocument.getToolingHintContext(), embeddedAttributeMapping);
            
            @Override
            public AttributeRole getAttributeRoleBase() {
                return this.role;
            }
            
            @Override
            public AttributePath getAttributePathBase() {
                return this.path;
            }
            
            @Override
            public ToolingHintContext getToolingHintContextBaselineForEmbeddable() {
                return this.toolingHintContext;
            }
        }, embeddedAttributeMapping.getEmbeddableMapping(), nestedAttributeMappings, isDynamic, embeddedAttributeMapping.isUnique(), logicalTableName, naturalIdMutability), naturalIdMutability);
    }
    
    public AbstractSingularAttributeSourceEmbeddedImpl(final MappingDocument sourceMappingDocument, final EmbeddedAttributeMapping jaxbEmbeddedAttributeMapping, final EmbeddableSource embeddableSource, final NaturalIdMutability naturalIdMutability) {
        super(sourceMappingDocument);
        this.jaxbEmbeddedAttributeMapping = jaxbEmbeddedAttributeMapping;
        this.embeddableSource = embeddableSource;
        this.naturalIdMutability = naturalIdMutability;
    }
    
    @Override
    public EmbeddableSource getEmbeddableSource() {
        return this.embeddableSource;
    }
    
    @Override
    public String getName() {
        return this.jaxbEmbeddedAttributeMapping.getName();
    }
    
    @Override
    public boolean isSingular() {
        return true;
    }
    
    @Override
    public boolean isVirtualAttribute() {
        return false;
    }
    
    @Override
    public SingularAttributeNature getSingularAttributeNature() {
        return SingularAttributeNature.COMPOSITE;
    }
    
    @Override
    public HibernateTypeSource getTypeInformation() {
        return null;
    }
    
    @Override
    public String getPropertyAccessorName() {
        return this.jaxbEmbeddedAttributeMapping.getAccess();
    }
    
    @Override
    public NaturalIdMutability getNaturalIdMutability() {
        return this.naturalIdMutability;
    }
    
    @Override
    public GenerationTiming getGenerationTiming() {
        return null;
    }
}
