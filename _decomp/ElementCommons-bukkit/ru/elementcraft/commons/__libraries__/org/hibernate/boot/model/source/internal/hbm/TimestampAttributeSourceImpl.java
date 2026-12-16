// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmTimestampAttributeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.VersionAttributeSource;

class TimestampAttributeSourceImpl extends AbstractHbmSourceNode implements VersionAttributeSource
{
    private final JaxbHbmTimestampAttributeType timestampElement;
    private final HibernateTypeSourceImpl typeSource;
    private final List<RelationalValueSource> relationalValueSources;
    private final AttributePath attributePath;
    private final AttributeRole attributeRole;
    private final ToolingHintContext toolingHintContext;
    
    TimestampAttributeSourceImpl(final MappingDocument mappingDocument, final RootEntitySourceImpl rootEntitySource, final JaxbHbmTimestampAttributeType timestampElement) {
        super(mappingDocument);
        this.timestampElement = timestampElement;
        this.typeSource = new HibernateTypeSourceImpl("timestamp");
        final RelationalValueSource columnSource = RelationalValueSourceHelper.buildColumnSource(mappingDocument, null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.TIMESTAMP;
            }
            
            @Override
            public String getSourceName() {
                return TimestampAttributeSourceImpl.this.getName();
            }
            
            @Override
            public String getColumnAttribute() {
                return TimestampAttributeSourceImpl.this.timestampElement.getColumnAttribute();
            }
            
            @Override
            public Boolean isNullable() {
                return false;
            }
        });
        this.relationalValueSources = Collections.singletonList(columnSource);
        this.attributePath = rootEntitySource.getAttributePathBase().append(this.getName());
        this.attributeRole = rootEntitySource.getAttributeRoleBase().append(this.getName());
        this.toolingHintContext = Helper.collectToolingHints(rootEntitySource.getToolingHintContext(), timestampElement);
    }
    
    @Override
    public String getName() {
        return this.timestampElement.getName();
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.TIMESTAMP;
    }
    
    @Override
    public String getXmlNodeName() {
        return this.timestampElement.getNode();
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
    public List<RelationalValueSource> getRelationalValueSources() {
        return this.relationalValueSources;
    }
    
    @Override
    public boolean areValuesIncludedInInsertByDefault() {
        return true;
    }
    
    @Override
    public boolean areValuesIncludedInUpdateByDefault() {
        return true;
    }
    
    @Override
    public boolean areValuesNullableByDefault() {
        return false;
    }
    
    @Override
    public String getPropertyAccessorName() {
        return this.timestampElement.getAccess();
    }
    
    @Override
    public GenerationTiming getGenerationTiming() {
        return this.timestampElement.getGenerated();
    }
    
    @Override
    public String getSource() {
        return this.timestampElement.getSource().value();
    }
    
    @Override
    public Boolean isInsertable() {
        return true;
    }
    
    @Override
    public Boolean isUpdatable() {
        return true;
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
    public boolean isIncludedInOptimisticLocking() {
        return false;
    }
    
    @Override
    public SingularAttributeNature getSingularAttributeNature() {
        return SingularAttributeNature.BASIC;
    }
    
    @Override
    public boolean isVirtualAttribute() {
        return false;
    }
    
    @Override
    public boolean isSingular() {
        return true;
    }
    
    @Override
    public String getUnsavedValue() {
        return this.timestampElement.getUnsavedValue().value();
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
