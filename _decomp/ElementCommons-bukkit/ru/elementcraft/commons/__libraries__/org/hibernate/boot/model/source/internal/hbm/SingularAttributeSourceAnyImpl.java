// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmAnyValueMappingType;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import java.util.Locale;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AnyKeySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AnyDiscriminatorSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmAnyAssociationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSourceAny;

public class SingularAttributeSourceAnyImpl extends AbstractHbmSourceNode implements SingularAttributeSourceAny
{
    private final JaxbHbmAnyAssociationType jaxbAnyMapping;
    private final NaturalIdMutability naturalIdMutability;
    private final AttributePath attributePath;
    private final AttributeRole attributeRole;
    private final HibernateTypeSource attributeTypeSource;
    private final AnyDiscriminatorSource discriminatorSource;
    private final AnyKeySource keySource;
    private final ToolingHintContext toolingHintContext;
    
    public SingularAttributeSourceAnyImpl(final MappingDocument sourceMappingDocument, final AttributeSourceContainer container, final JaxbHbmAnyAssociationType jaxbAnyMapping, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        super(sourceMappingDocument);
        this.attributeTypeSource = new HibernateTypeSourceImpl((String)null);
        this.jaxbAnyMapping = jaxbAnyMapping;
        this.naturalIdMutability = naturalIdMutability;
        this.attributePath = container.getAttributePathBase().append(jaxbAnyMapping.getName());
        this.attributeRole = container.getAttributeRoleBase().append(jaxbAnyMapping.getName());
        final List<RelationalValueSource> relationalValueSources = RelationalValueSourceHelper.buildValueSources(sourceMappingDocument, logicalTableName, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.ANY;
            }
            
            @Override
            public String getSourceName() {
                return jaxbAnyMapping.getName();
            }
            
            @Override
            public List getColumnOrFormulaElements() {
                return jaxbAnyMapping.getColumn();
            }
        });
        if (relationalValueSources.size() < 2) {
            throw new MappingException(String.format(Locale.ENGLISH, "<any name=\"%s\" /> mapping needs to specify 2 or more columns", jaxbAnyMapping.getName()), this.origin());
        }
        this.discriminatorSource = new AnyDiscriminatorSource() {
            private final HibernateTypeSource typeSource = new HibernateTypeSourceImpl(jaxbAnyMapping.getMetaType());
            private final RelationalValueSource relationalValueSource = relationalValueSources.get(0);
            private final Map<String, String> valueMappings = new HashMap<String, String>();
            
            {
                for (final JaxbHbmAnyValueMappingType valueMapping : jaxbAnyMapping.getMetaValue()) {
                    this.valueMappings.put(valueMapping.getValue(), sourceMappingDocument.qualifyClassName(valueMapping.getClazz()));
                }
            }
            
            @Override
            public HibernateTypeSource getTypeSource() {
                return this.typeSource;
            }
            
            @Override
            public RelationalValueSource getRelationalValueSource() {
                return this.relationalValueSource;
            }
            
            @Override
            public Map<String, String> getValueMappings() {
                return this.valueMappings;
            }
            
            @Override
            public AttributePath getAttributePath() {
                return SingularAttributeSourceAnyImpl.this.attributePath;
            }
            
            @Override
            public MetadataBuildingContext getBuildingContext() {
                return sourceMappingDocument;
            }
        };
        this.keySource = new AnyKeySource() {
            private final HibernateTypeSource fkTypeSource = new HibernateTypeSourceImpl(jaxbAnyMapping.getIdType());
            private final List<RelationalValueSource> fkRelationalValueSources = relationalValueSources.subList(1, relationalValueSources.size());
            
            @Override
            public HibernateTypeSource getTypeSource() {
                return this.fkTypeSource;
            }
            
            @Override
            public List<RelationalValueSource> getRelationalValueSources() {
                return this.fkRelationalValueSources;
            }
            
            @Override
            public AttributePath getAttributePath() {
                return SingularAttributeSourceAnyImpl.this.attributePath;
            }
            
            @Override
            public MetadataBuildingContext getBuildingContext() {
                return sourceMappingDocument;
            }
        };
        this.toolingHintContext = Helper.collectToolingHints(sourceMappingDocument.getToolingHintContext(), jaxbAnyMapping);
    }
    
    @Override
    public SingularAttributeNature getSingularAttributeNature() {
        return SingularAttributeNature.ANY;
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.ANY;
    }
    
    @Override
    public boolean isSingular() {
        return true;
    }
    
    @Override
    public String getName() {
        return this.jaxbAnyMapping.getName();
    }
    
    @Override
    public String getXmlNodeName() {
        return this.jaxbAnyMapping.getNode();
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
    public boolean isVirtualAttribute() {
        return false;
    }
    
    @Override
    public GenerationTiming getGenerationTiming() {
        return GenerationTiming.NEVER;
    }
    
    @Override
    public Boolean isInsertable() {
        return this.jaxbAnyMapping.isInsert();
    }
    
    @Override
    public Boolean isUpdatable() {
        return this.jaxbAnyMapping.isUpdate();
    }
    
    @Override
    public boolean isBytecodeLazy() {
        return this.jaxbAnyMapping.isLazy();
    }
    
    @Override
    public NaturalIdMutability getNaturalIdMutability() {
        return this.naturalIdMutability;
    }
    
    @Override
    public HibernateTypeSource getTypeInformation() {
        return this.attributeTypeSource;
    }
    
    @Override
    public String getPropertyAccessorName() {
        return this.jaxbAnyMapping.getAccess();
    }
    
    @Override
    public boolean isIncludedInOptimisticLocking() {
        return this.jaxbAnyMapping.isOptimisticLock();
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.toolingHintContext;
    }
    
    @Override
    public AnyDiscriminatorSource getDiscriminatorSource() {
        return this.discriminatorSource;
    }
    
    @Override
    public AnyKeySource getKeySource() {
        return this.keySource;
    }
    
    @Override
    public String getCascadeStyleName() {
        return this.jaxbAnyMapping.getCascade();
    }
    
    @Override
    public boolean isLazy() {
        return this.isBytecodeLazy();
    }
}
