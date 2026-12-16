// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmTimestampSourceEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmVersionAttributeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.VersionAttributeSource;

class VersionAttributeSourceImpl extends AbstractHbmSourceNode implements VersionAttributeSource
{
    private final JaxbHbmVersionAttributeType versionElement;
    private final HibernateTypeSourceImpl typeSource;
    private final List<RelationalValueSource> relationalValueSources;
    private final AttributePath attributePath;
    private final AttributeRole attributeRole;
    private final ToolingHintContext toolingHints;
    
    VersionAttributeSourceImpl(final MappingDocument mappingDocument, final RootEntitySourceImpl rootEntitySource, final JaxbHbmVersionAttributeType versionElement) {
        super(mappingDocument);
        this.versionElement = versionElement;
        this.relationalValueSources = RelationalValueSourceHelper.buildValueSources(mappingDocument, null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            @Override
            public XmlElementMetadata getSourceType() {
                return VersionAttributeSourceImpl.this.getSourceType();
            }
            
            @Override
            public String getSourceName() {
                return VersionAttributeSourceImpl.this.versionElement.getName();
            }
            
            @Override
            public String getColumnAttribute() {
                return VersionAttributeSourceImpl.this.versionElement.getColumnAttribute();
            }
            
            @Override
            public List getColumnOrFormulaElements() {
                return VersionAttributeSourceImpl.this.versionElement.getColumn();
            }
            
            @Override
            public Boolean isNullable() {
                return false;
            }
        });
        this.typeSource = new HibernateTypeSourceImpl((versionElement.getType() == null) ? "integer" : versionElement.getType());
        this.attributePath = rootEntitySource.getAttributePathBase().append(this.getName());
        this.attributeRole = rootEntitySource.getAttributeRoleBase().append(this.getName());
        this.toolingHints = Helper.collectToolingHints(rootEntitySource.getToolingHintContext(), versionElement);
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.VERSION;
    }
    
    @Override
    public String getName() {
        return this.versionElement.getName();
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
        return this.versionElement.getAccess();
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
    public String getUnsavedValue() {
        return this.versionElement.getUnsavedValue().value();
    }
    
    @Override
    public GenerationTiming getGenerationTiming() {
        return this.versionElement.getGenerated();
    }
    
    @Override
    public String getSource() {
        return JaxbHbmTimestampSourceEnum.VM.value();
    }
    
    @Override
    public Boolean isInsertable() {
        return (this.versionElement.isInsert() == null) ? Boolean.TRUE : this.versionElement.isInsert();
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
    public String getXmlNodeName() {
        return this.versionElement.getNode();
    }
    
    @Override
    public MetadataBuildingContext getBuildingContext() {
        return this.metadataBuildingContext();
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.toolingHints;
    }
}
