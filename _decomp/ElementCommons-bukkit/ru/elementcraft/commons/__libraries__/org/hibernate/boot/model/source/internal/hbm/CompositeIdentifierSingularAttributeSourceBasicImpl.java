// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SizeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.TypeContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeKeyBasicAttributeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSourceBasic;

public class CompositeIdentifierSingularAttributeSourceBasicImpl extends AbstractHbmSourceNode implements SingularAttributeSourceBasic
{
    private final JaxbHbmCompositeKeyBasicAttributeType keyPropertyElement;
    private final HibernateTypeSourceImpl typeSource;
    private final List<RelationalValueSource> valueSources;
    private final AttributePath attributePath;
    private final AttributeRole attributeRole;
    private final ToolingHintContext toolingHintContext;
    
    public CompositeIdentifierSingularAttributeSourceBasicImpl(final MappingDocument mappingDocument, final AttributeSourceContainer container, final JaxbHbmCompositeKeyBasicAttributeType keyPropertyElement) {
        super(mappingDocument);
        this.keyPropertyElement = keyPropertyElement;
        this.typeSource = new HibernateTypeSourceImpl(keyPropertyElement);
        this.valueSources = RelationalValueSourceHelper.buildValueSources(this.sourceMappingDocument(), null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.KEY_PROPERTY;
            }
            
            @Override
            public String getSourceName() {
                return keyPropertyElement.getName();
            }
            
            @Override
            public String getColumnAttribute() {
                return keyPropertyElement.getColumnAttribute();
            }
            
            @Override
            public List getColumnOrFormulaElements() {
                return keyPropertyElement.getColumn();
            }
            
            @Override
            public SizeSource getSizeSource() {
                return Helper.interpretSizeSource(keyPropertyElement.getLength(), null, (Integer)null);
            }
        });
        this.attributePath = container.getAttributePathBase().append(this.getName());
        this.attributeRole = container.getAttributeRoleBase().append(this.getName());
        this.toolingHintContext = Helper.collectToolingHints(container.getToolingHintContext(), keyPropertyElement);
    }
    
    @Override
    public SingularAttributeNature getSingularAttributeNature() {
        return SingularAttributeNature.BASIC;
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.KEY_PROPERTY;
    }
    
    @Override
    public boolean isSingular() {
        return true;
    }
    
    @Override
    public String getName() {
        return this.keyPropertyElement.getName();
    }
    
    @Override
    public String getXmlNodeName() {
        return this.keyPropertyElement.getNode();
    }
    
    @Override
    public AttributePath getAttributePath() {
        return this.attributePath;
    }
    
    @Override
    public boolean isCollectionElement() {
        return false;
    }
    
    @Override
    public AttributeRole getAttributeRole() {
        return this.attributeRole;
    }
    
    @Override
    public HibernateTypeSourceImpl getTypeInformation() {
        return this.typeSource;
    }
    
    @Override
    public String getPropertyAccessorName() {
        return this.keyPropertyElement.getAccess();
    }
    
    @Override
    public boolean isVirtualAttribute() {
        return false;
    }
    
    @Override
    public boolean isIncludedInOptimisticLocking() {
        return false;
    }
    
    @Override
    public boolean areValuesIncludedInInsertByDefault() {
        return true;
    }
    
    @Override
    public boolean areValuesIncludedInUpdateByDefault() {
        return false;
    }
    
    @Override
    public boolean areValuesNullableByDefault() {
        return false;
    }
    
    @Override
    public List<RelationalValueSource> getRelationalValueSources() {
        return this.valueSources;
    }
    
    @Override
    public GenerationTiming getGenerationTiming() {
        return GenerationTiming.NEVER;
    }
    
    @Override
    public Boolean isInsertable() {
        return true;
    }
    
    @Override
    public Boolean isUpdatable() {
        return false;
    }
    
    @Override
    public boolean isBytecodeLazy() {
        return false;
    }
    
    @Override
    public NaturalIdMutability getNaturalIdMutability() {
        return NaturalIdMutability.NOT_NATURAL_ID;
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.toolingHintContext;
    }
    
    @Override
    public MetadataBuildingContext getBuildingContext() {
        return this.sourceMappingDocument();
    }
}
