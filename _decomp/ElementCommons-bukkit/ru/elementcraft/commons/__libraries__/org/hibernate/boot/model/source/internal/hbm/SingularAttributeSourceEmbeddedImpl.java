// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmDynamicComponentType;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNestedCompositeElementType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmToolingHintType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmTuplizerType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddedAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeAttributeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;

class SingularAttributeSourceEmbeddedImpl extends AbstractSingularAttributeSourceEmbeddedImpl
{
    private final String xmlNodeName;
    private final boolean insert;
    private final boolean update;
    private final boolean lazy;
    private final boolean optimisticLock;
    
    public SingularAttributeSourceEmbeddedImpl(final MappingDocument sourceMappingDocument, final AttributeSourceContainer parentContainer, final JaxbHbmCompositeAttributeType jaxbComponentElement, final NaturalIdMutability naturalIdMutability, final String logicalTableName) {
        super(sourceMappingDocument, parentContainer, new EmbeddedAttributeMapping() {
            private final EmbeddableMapping embeddableMapping = new EmbeddableMapping() {
                @Override
                public String getClazz() {
                    return jaxbComponentElement.getClazz();
                }
                
                @Override
                public List<JaxbHbmTuplizerType> getTuplizer() {
                    return jaxbComponentElement.getTuplizer();
                }
                
                @Override
                public String getParent() {
                    return (jaxbComponentElement.getParent() == null) ? null : jaxbComponentElement.getParent().getName();
                }
            };
            
            @Override
            public List<JaxbHbmToolingHintType> getToolingHints() {
                return jaxbComponentElement.getToolingHints();
            }
            
            @Override
            public String getName() {
                return jaxbComponentElement.getName();
            }
            
            @Override
            public String getAccess() {
                return jaxbComponentElement.getAccess();
            }
            
            @Override
            public boolean isUnique() {
                return jaxbComponentElement.isUnique();
            }
            
            @Override
            public EmbeddableMapping getEmbeddableMapping() {
                return this.embeddableMapping;
            }
        }, jaxbComponentElement.getAttributes(), false, naturalIdMutability, logicalTableName);
        this.xmlNodeName = jaxbComponentElement.getNode();
        this.insert = jaxbComponentElement.isInsert();
        this.update = jaxbComponentElement.isUpdate();
        this.lazy = jaxbComponentElement.isLazy();
        this.optimisticLock = jaxbComponentElement.isOptimisticLock();
    }
    
    public SingularAttributeSourceEmbeddedImpl(final MappingDocument mappingDocument, final AttributeSourceContainer parentContainer, final JaxbHbmNestedCompositeElementType attributeJaxbMapping, final NaturalIdMutability naturalIdMutability, final String logicalTableName) {
        super(mappingDocument, parentContainer, new EmbeddedAttributeMapping() {
            private final EmbeddableMapping embeddableMapping = new EmbeddableMapping() {
                @Override
                public String getClazz() {
                    return attributeJaxbMapping.getClazz();
                }
                
                @Override
                public List<JaxbHbmTuplizerType> getTuplizer() {
                    return attributeJaxbMapping.getTuplizer();
                }
                
                @Override
                public String getParent() {
                    return (attributeJaxbMapping.getParent() == null) ? null : attributeJaxbMapping.getParent().getName();
                }
            };
            
            @Override
            public List<JaxbHbmToolingHintType> getToolingHints() {
                return Collections.emptyList();
            }
            
            @Override
            public String getName() {
                return attributeJaxbMapping.getName();
            }
            
            @Override
            public String getAccess() {
                return attributeJaxbMapping.getAccess();
            }
            
            @Override
            public boolean isUnique() {
                return false;
            }
            
            @Override
            public EmbeddableMapping getEmbeddableMapping() {
                return this.embeddableMapping;
            }
        }, attributeJaxbMapping.getAttributes(), false, naturalIdMutability, logicalTableName);
        this.xmlNodeName = attributeJaxbMapping.getNode();
        this.insert = true;
        this.update = true;
        this.lazy = false;
        this.optimisticLock = true;
    }
    
    public SingularAttributeSourceEmbeddedImpl(final MappingDocument sourceMappingDocument, final AttributeSourceContainer parentContainer, final JaxbHbmDynamicComponentType jaxbDynamicEmbeddedMapping, final NaturalIdMutability naturalIdMutability, final String logicalTableName) {
        super(sourceMappingDocument, parentContainer, new EmbeddedAttributeMapping() {
            private final EmbeddableMapping embeddableMapping = new EmbeddableMapping() {
                @Override
                public String getClazz() {
                    return null;
                }
                
                @Override
                public List<JaxbHbmTuplizerType> getTuplizer() {
                    return Collections.emptyList();
                }
                
                @Override
                public String getParent() {
                    return null;
                }
            };
            
            @Override
            public boolean isUnique() {
                return jaxbDynamicEmbeddedMapping.isUnique();
            }
            
            @Override
            public String getName() {
                return jaxbDynamicEmbeddedMapping.getName();
            }
            
            @Override
            public String getAccess() {
                return jaxbDynamicEmbeddedMapping.getAccess();
            }
            
            @Override
            public EmbeddableMapping getEmbeddableMapping() {
                return this.embeddableMapping;
            }
            
            @Override
            public List<JaxbHbmToolingHintType> getToolingHints() {
                return null;
            }
        }, jaxbDynamicEmbeddedMapping.getAttributes(), true, naturalIdMutability, logicalTableName);
        this.xmlNodeName = jaxbDynamicEmbeddedMapping.getNode();
        this.insert = jaxbDynamicEmbeddedMapping.isInsert();
        this.update = jaxbDynamicEmbeddedMapping.isUpdate();
        this.lazy = false;
        this.optimisticLock = jaxbDynamicEmbeddedMapping.isOptimisticLock();
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.COMPONENT;
    }
    
    @Override
    public String getXmlNodeName() {
        return this.xmlNodeName;
    }
    
    @Override
    public Boolean isInsertable() {
        return this.insert;
    }
    
    @Override
    public Boolean isUpdatable() {
        return this.update;
    }
    
    @Override
    public boolean isBytecodeLazy() {
        return this.lazy;
    }
    
    @Override
    public AttributePath getAttributePath() {
        return this.getEmbeddableSource().getAttributePathBase();
    }
    
    @Override
    public AttributeRole getAttributeRole() {
        return this.getEmbeddableSource().getAttributeRoleBase();
    }
    
    @Override
    public boolean isIncludedInOptimisticLocking() {
        return this.optimisticLock;
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.getEmbeddableSource().getToolingHintContext();
    }
}
