// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SizeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.TypeContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSimpleIdType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSource;

class SingularIdentifierAttributeSourceImpl extends AbstractHbmSourceNode implements SingularAttributeSource, RelationalValueSourceContainer
{
    private final String name;
    private final String xmlNodeName;
    private final String accessName;
    private final HibernateTypeSourceImpl typeSource;
    private final List<RelationalValueSource> valueSources;
    private final AttributeRole attributeRole;
    private final AttributePath attributePath;
    private ToolingHintContext toolingHintContext;
    
    public SingularIdentifierAttributeSourceImpl(final MappingDocument mappingDocument, final AttributeSourceContainer container, final JaxbHbmSimpleIdType idElement) {
        super(mappingDocument);
        if (StringHelper.isEmpty(idElement.getName())) {
            DeprecationLogger.DEPRECATION_LOGGER.logDeprecationOfNonNamedIdAttribute(container.getAttributeRoleBase().getFullPath());
            this.name = "id";
        }
        else {
            this.name = idElement.getName();
        }
        this.xmlNodeName = idElement.getNode();
        this.accessName = idElement.getAccess();
        this.typeSource = new HibernateTypeSourceImpl(idElement);
        this.valueSources = RelationalValueSourceHelper.buildValueSources(this.sourceMappingDocument(), null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.ID;
            }
            
            @Override
            public String getSourceName() {
                return idElement.getName();
            }
            
            @Override
            public String getColumnAttribute() {
                return idElement.getColumnAttribute();
            }
            
            @Override
            public List getColumnOrFormulaElements() {
                return idElement.getColumn();
            }
            
            @Override
            public SizeSource getSizeSource() {
                return Helper.interpretSizeSource(idElement.getLength(), null, (Integer)null);
            }
            
            @Override
            public Boolean isNullable() {
                return false;
            }
        });
        this.attributeRole = container.getAttributeRoleBase().append(this.name);
        this.attributePath = container.getAttributePathBase().append(this.name);
        this.toolingHintContext = Helper.collectToolingHints(container.getToolingHintContext(), idElement);
    }
    
    @Override
    public String getName() {
        return this.name;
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
        return this.accessName;
    }
    
    @Override
    public GenerationTiming getGenerationTiming() {
        return null;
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
    public Boolean isInsertable() {
        return true;
    }
    
    @Override
    public Boolean isUpdatable() {
        return false;
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.ID;
    }
    
    @Override
    public String getXmlNodeName() {
        return this.xmlNodeName;
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.toolingHintContext;
    }
    
    @Override
    public List<RelationalValueSource> getRelationalValueSources() {
        return this.valueSources;
    }
    
    @Override
    public boolean isSingular() {
        return true;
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
}
