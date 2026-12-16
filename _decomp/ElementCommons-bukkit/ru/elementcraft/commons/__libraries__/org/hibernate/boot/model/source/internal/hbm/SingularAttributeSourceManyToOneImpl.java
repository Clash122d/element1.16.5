// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.FetchCharacteristics;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.FetchCharacteristicsSingularAssociation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ForeignKeyDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmOnDeleteEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.JavaTypeDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmManyToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSourceManyToOne;

class SingularAttributeSourceManyToOneImpl extends AbstractToOneAttributeSourceImpl implements SingularAttributeSourceManyToOne, RelationalValueSourceContainer
{
    private final JaxbHbmManyToOneType manyToOneElement;
    private final HibernateTypeSourceImpl typeSource;
    private final String referencedTypeName;
    private final List<RelationalValueSource> relationalValueSources;
    private final AttributeRole attributeRole;
    private final AttributePath attributePath;
    private final ToolingHintContext toolingHintContext;
    private final FetchCharacteristicsSingularAssociationImpl fetchCharacteristics;
    
    SingularAttributeSourceManyToOneImpl(final MappingDocument mappingDocument, final AttributeSourceContainer container, final JaxbHbmManyToOneType manyToOneElement, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        super(mappingDocument, naturalIdMutability);
        this.manyToOneElement = manyToOneElement;
        this.referencedTypeName = ((manyToOneElement.getClazz() != null) ? mappingDocument.qualifyClassName(manyToOneElement.getClazz()) : manyToOneElement.getEntityName());
        final JavaTypeDescriptor referencedTypeDescriptor = new JavaTypeDescriptor() {
            @Override
            public String getName() {
                return SingularAttributeSourceManyToOneImpl.this.referencedTypeName;
            }
        };
        this.typeSource = new HibernateTypeSourceImpl(referencedTypeDescriptor);
        this.relationalValueSources = RelationalValueSourceHelper.buildValueSources(mappingDocument, logicalTableName, new ManyToOneAttributeColumnsAndFormulasSource(manyToOneElement));
        this.attributeRole = container.getAttributeRoleBase().append(manyToOneElement.getName());
        this.attributePath = container.getAttributePathBase().append(manyToOneElement.getName());
        this.fetchCharacteristics = FetchCharacteristicsSingularAssociationImpl.interpretManyToOne(mappingDocument.getMappingDefaults(), manyToOneElement.getFetch(), manyToOneElement.getOuterJoin(), manyToOneElement.getLazy());
        this.toolingHintContext = Helper.collectToolingHints(container.getToolingHintContext(), manyToOneElement);
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.MANY_TO_ONE;
    }
    
    @Override
    public String getName() {
        return this.manyToOneElement.getName();
    }
    
    @Override
    public String getXmlNodeName() {
        return this.manyToOneElement.getNode();
    }
    
    @Override
    public AttributePath getAttributePath() {
        return this.attributePath;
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
        return this.manyToOneElement.getAccess();
    }
    
    @Override
    public FetchCharacteristicsSingularAssociationImpl getFetchCharacteristics() {
        return this.fetchCharacteristics;
    }
    
    @Override
    public boolean isIgnoreNotFound() {
        return this.manyToOneElement.getNotFound() != null && "ignore".equalsIgnoreCase(this.manyToOneElement.getNotFound().value());
    }
    
    @Override
    public boolean isIncludedInOptimisticLocking() {
        return this.manyToOneElement.isOptimisticLock();
    }
    
    @Override
    public String getCascadeStyleName() {
        return (this.manyToOneElement.getCascade() == null) ? "" : this.manyToOneElement.getCascade();
    }
    
    @Override
    public SingularAttributeNature getSingularAttributeNature() {
        return SingularAttributeNature.MANY_TO_ONE;
    }
    
    @Override
    public Boolean isInsertable() {
        return this.manyToOneElement.isInsert();
    }
    
    @Override
    public Boolean isUpdatable() {
        return this.manyToOneElement.isUpdate();
    }
    
    @Override
    public boolean isBytecodeLazy() {
        return false;
    }
    
    @Override
    public String getReferencedEntityAttributeName() {
        return this.manyToOneElement.getPropertyRef();
    }
    
    @Override
    public String getReferencedEntityName() {
        return this.referencedTypeName;
    }
    
    @Override
    public Boolean isEmbedXml() {
        return this.manyToOneElement.isEmbedXml();
    }
    
    @Override
    public boolean isUnique() {
        return this.manyToOneElement.isUnique();
    }
    
    @Override
    public String getExplicitForeignKeyName() {
        return this.manyToOneElement.getForeignKey();
    }
    
    @Override
    public boolean isCascadeDeleteEnabled() {
        return JaxbHbmOnDeleteEnum.CASCADE.equals(this.manyToOneElement.getOnDelete());
    }
    
    @Override
    public ForeignKeyDirection getForeignKeyDirection() {
        return ForeignKeyDirection.TO_PARENT;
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
        return this.getNaturalIdMutability() == NaturalIdMutability.NOT_NATURAL_ID;
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.toolingHintContext;
    }
}
