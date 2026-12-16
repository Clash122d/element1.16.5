// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.TypeContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmBasicAttributeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSourceBasic;

class SingularAttributeSourceBasicImpl extends AbstractHbmSourceNode implements SingularAttributeSourceBasic
{
    private final JaxbHbmBasicAttributeType propertyElement;
    private final HibernateTypeSourceImpl typeSource;
    private final NaturalIdMutability naturalIdMutability;
    private final List<RelationalValueSource> relationalValueSources;
    private final AttributeRole attributeRole;
    private final AttributePath attributePath;
    private ToolingHintContext toolingHintContext;
    
    SingularAttributeSourceBasicImpl(final MappingDocument sourceMappingDocument, final AttributeSourceContainer container, final JaxbHbmBasicAttributeType propertyElement, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        super(sourceMappingDocument);
        this.propertyElement = propertyElement;
        this.typeSource = new HibernateTypeSourceImpl(propertyElement);
        this.naturalIdMutability = naturalIdMutability;
        this.relationalValueSources = RelationalValueSourceHelper.buildValueSources(sourceMappingDocument, logicalTableName, new BasicAttributeColumnsAndFormulasSource(propertyElement));
        this.attributeRole = container.getAttributeRoleBase().append(this.getName());
        this.attributePath = container.getAttributePathBase().append(this.getName());
        this.toolingHintContext = Helper.collectToolingHints(container.getToolingHintContext(), propertyElement);
    }
    
    @Override
    public boolean isSingular() {
        return true;
    }
    
    @Override
    public SingularAttributeNature getSingularAttributeNature() {
        return SingularAttributeNature.BASIC;
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.PROPERTY;
    }
    
    @Override
    public String getName() {
        return this.propertyElement.getName();
    }
    
    @Override
    public String getXmlNodeName() {
        return this.propertyElement.getNode();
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
        return this.propertyElement.getAccess();
    }
    
    @Override
    public GenerationTiming getGenerationTiming() {
        return this.propertyElement.getGenerated();
    }
    
    @Override
    public Boolean isInsertable() {
        return (this.propertyElement.isInsert() == null) ? Boolean.TRUE : this.propertyElement.isInsert();
    }
    
    @Override
    public Boolean isUpdatable() {
        return (this.propertyElement.isUpdate() == null) ? Boolean.TRUE : this.propertyElement.isUpdate();
    }
    
    @Override
    public boolean isBytecodeLazy() {
        return Helper.getValue(this.propertyElement.isLazy(), false);
    }
    
    @Override
    public NaturalIdMutability getNaturalIdMutability() {
        return this.naturalIdMutability;
    }
    
    @Override
    public boolean isIncludedInOptimisticLocking() {
        return Helper.getValue(this.propertyElement.isOptimisticLock(), true);
    }
    
    @Override
    public boolean isVirtualAttribute() {
        return false;
    }
    
    @Override
    public List<RelationalValueSource> getRelationalValueSources() {
        return this.relationalValueSources;
    }
    
    @Override
    public boolean areValuesIncludedInInsertByDefault() {
        return Helper.getValue(this.propertyElement.isInsert(), true);
    }
    
    @Override
    public boolean areValuesIncludedInUpdateByDefault() {
        return Helper.getValue(this.propertyElement.isUpdate(), true);
    }
    
    @Override
    public boolean areValuesNullableByDefault() {
        return !Helper.getValue(this.propertyElement.isNotNull(), this.naturalIdMutability != NaturalIdMutability.NOT_NATURAL_ID);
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
