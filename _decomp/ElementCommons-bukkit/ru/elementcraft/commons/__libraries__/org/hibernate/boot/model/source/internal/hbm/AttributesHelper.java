// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSourceEmbedded;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmToolingHintType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddedAttributeMapping;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmTuplizerType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNestedCompositeElementType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmIdBagCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmBagCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSetType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmPrimitiveArrayType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmArrayType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmListType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmMapType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmAnyAssociationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmOneToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmManyToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmDynamicComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeAttributeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmBasicAttributeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmPropertiesType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeKeyManyToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeKeyBasicAttributeType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBElement;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import java.util.List;

public class AttributesHelper
{
    public static void processAttributes(final MappingDocument mappingDocument, final Callback callback, final List attributeMappings, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        for (final Object rawAttributeMapping : attributeMappings) {
            processAttribute(mappingDocument, callback, rawAttributeMapping, logicalTableName, naturalIdMutability);
        }
    }
    
    private static void processAttribute(final MappingDocument mappingDocument, final Callback callback, final Object attributeJaxbMapping, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        if (attributeJaxbMapping instanceof JAXBElement) {
            processAttribute(mappingDocument, callback, ((JAXBElement)attributeJaxbMapping).getValue(), logicalTableName, naturalIdMutability);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmCompositeKeyBasicAttributeType) {
            callback.addAttributeSource(new CompositeIdentifierSingularAttributeSourceBasicImpl(mappingDocument, callback.getAttributeSourceContainer(), (JaxbHbmCompositeKeyBasicAttributeType)attributeJaxbMapping));
        }
        else if (attributeJaxbMapping instanceof JaxbHbmCompositeKeyManyToOneType) {
            callback.addAttributeSource(new CompositeIdentifierSingularAttributeSourceManyToOneImpl(mappingDocument, callback.getAttributeSourceContainer(), (JaxbHbmCompositeKeyManyToOneType)attributeJaxbMapping));
        }
        else if (attributeJaxbMapping instanceof JaxbHbmPropertiesType) {
            processPropertiesGroup(mappingDocument, callback, (JaxbHbmPropertiesType)attributeJaxbMapping, logicalTableName, naturalIdMutability);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmBasicAttributeType) {
            processBasicAttribute(mappingDocument, callback, (JaxbHbmBasicAttributeType)attributeJaxbMapping, logicalTableName, naturalIdMutability);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmCompositeAttributeType) {
            processEmbeddedAttribute(mappingDocument, callback, (JaxbHbmCompositeAttributeType)attributeJaxbMapping, logicalTableName, naturalIdMutability);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmDynamicComponentType) {
            processDynamicComponentAttribute(mappingDocument, callback, (JaxbHbmDynamicComponentType)attributeJaxbMapping, logicalTableName, naturalIdMutability);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmManyToOneType) {
            processManyToOneAttribute(mappingDocument, callback, (JaxbHbmManyToOneType)attributeJaxbMapping, logicalTableName, naturalIdMutability);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmOneToOneType) {
            processOneToOneAttribute(mappingDocument, callback, (JaxbHbmOneToOneType)attributeJaxbMapping, logicalTableName, naturalIdMutability);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmAnyAssociationType) {
            processAnyAttribute(mappingDocument, callback, (JaxbHbmAnyAssociationType)attributeJaxbMapping, logicalTableName, naturalIdMutability);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmMapType) {
            processMapAttribute(mappingDocument, callback, (JaxbHbmMapType)attributeJaxbMapping);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmListType) {
            processListAttribute(mappingDocument, callback, (JaxbHbmListType)attributeJaxbMapping);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmArrayType) {
            processArrayAttribute(mappingDocument, callback, (JaxbHbmArrayType)attributeJaxbMapping);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmPrimitiveArrayType) {
            processPrimitiveArrayAttribute(mappingDocument, callback, (JaxbHbmPrimitiveArrayType)attributeJaxbMapping);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmSetType) {
            processSetAttribute(mappingDocument, callback, (JaxbHbmSetType)attributeJaxbMapping);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmBagCollectionType) {
            processBagAttribute(mappingDocument, callback, (JaxbHbmBagCollectionType)attributeJaxbMapping);
        }
        else if (attributeJaxbMapping instanceof JaxbHbmIdBagCollectionType) {
            processIdBagAttribute(mappingDocument, callback, (JaxbHbmIdBagCollectionType)attributeJaxbMapping);
        }
        else {
            if (!(attributeJaxbMapping instanceof JaxbHbmNestedCompositeElementType)) {
                throw new MappingException("Encountered unexpected JAXB mapping type for attribute : " + attributeJaxbMapping.getClass().getName(), mappingDocument.getOrigin());
            }
            processNestedEmbeddedElement(mappingDocument, callback, (JaxbHbmNestedCompositeElementType)attributeJaxbMapping, logicalTableName, naturalIdMutability);
        }
    }
    
    public static void processCompositeKeySubAttributes(final MappingDocument mappingDocument, final Callback callback, final List<?> jaxbAttributeMappings) {
        for (final Object jaxbAttributeMapping : jaxbAttributeMappings) {
            if (jaxbAttributeMapping instanceof JaxbHbmCompositeKeyBasicAttributeType) {
                callback.addAttributeSource(new CompositeIdentifierSingularAttributeSourceBasicImpl(mappingDocument, callback.getAttributeSourceContainer(), (JaxbHbmCompositeKeyBasicAttributeType)jaxbAttributeMapping));
            }
            else {
                if (!(jaxbAttributeMapping instanceof JaxbHbmCompositeKeyManyToOneType)) {
                    throw new MappingException("Unexpected composite-key sub-attribute type : " + jaxbAttributeMapping.getClass().getName(), mappingDocument.getOrigin());
                }
                callback.addAttributeSource(new CompositeIdentifierSingularAttributeSourceManyToOneImpl(mappingDocument, callback.getAttributeSourceContainer(), (JaxbHbmCompositeKeyManyToOneType)jaxbAttributeMapping));
            }
        }
    }
    
    private static void processPropertiesGroup(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmPropertiesType propertiesGroupJaxbMapping, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        final String name = propertiesGroupJaxbMapping.getName();
        final AttributeRole attributeRole = callback.getAttributeSourceContainer().getAttributeRoleBase().append(name);
        final AttributePath attributePath = callback.getAttributeSourceContainer().getAttributePathBase().append(name);
        final EmbeddableSourceVirtualImpl embeddable = new EmbeddableSourceVirtualImpl(mappingDocument, callback, new EmbeddableSourceContainer() {
            @Override
            public AttributeRole getAttributeRoleBase() {
                return attributeRole;
            }
            
            @Override
            public AttributePath getAttributePathBase() {
                return attributePath;
            }
            
            @Override
            public ToolingHintContext getToolingHintContextBaselineForEmbeddable() {
                return callback.getAttributeSourceContainer().getToolingHintContext();
            }
        }, propertiesGroupJaxbMapping.getAttributes(), logicalTableName, naturalIdMutability, propertiesGroupJaxbMapping);
        final EmbeddableMapping embeddableMapping = new EmbeddableMapping() {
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
        final EmbeddedAttributeMapping attributeMapping = new EmbeddedAttributeMapping() {
            @Override
            public boolean isUnique() {
                return propertiesGroupJaxbMapping.isUnique();
            }
            
            @Override
            public EmbeddableMapping getEmbeddableMapping() {
                return embeddableMapping;
            }
            
            @Override
            public String getName() {
                return propertiesGroupJaxbMapping.getName();
            }
            
            @Override
            public String getAccess() {
                return null;
            }
            
            @Override
            public List<JaxbHbmToolingHintType> getToolingHints() {
                return Collections.emptyList();
            }
        };
        final SingularAttributeSourceEmbedded virtualAttribute = new AbstractSingularAttributeSourceEmbeddedImpl(mappingDocument, attributeMapping, embeddable, naturalIdMutability) {
            @Override
            public boolean isVirtualAttribute() {
                return true;
            }
            
            @Override
            public Boolean isInsertable() {
                return propertiesGroupJaxbMapping.isInsert();
            }
            
            @Override
            public Boolean isUpdatable() {
                return propertiesGroupJaxbMapping.isUpdate();
            }
            
            @Override
            public boolean isBytecodeLazy() {
                return false;
            }
            
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.PROPERTIES;
            }
            
            @Override
            public String getXmlNodeName() {
                return null;
            }
            
            @Override
            public AttributePath getAttributePath() {
                return attributePath;
            }
            
            @Override
            public AttributeRole getAttributeRole() {
                return attributeRole;
            }
            
            @Override
            public boolean isIncludedInOptimisticLocking() {
                return false;
            }
            
            @Override
            public ToolingHintContext getToolingHintContext() {
                return mappingDocument.getToolingHintContext();
            }
        };
        callback.addAttributeSource(virtualAttribute);
    }
    
    public static void processBasicAttribute(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmBasicAttributeType basicAttributeJaxbMapping, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        callback.addAttributeSource(new SingularAttributeSourceBasicImpl(mappingDocument, callback.getAttributeSourceContainer(), basicAttributeJaxbMapping, logicalTableName, naturalIdMutability));
    }
    
    public static void processEmbeddedAttribute(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmCompositeAttributeType embeddedAttributeJaxbMapping, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        callback.addAttributeSource(new SingularAttributeSourceEmbeddedImpl(mappingDocument, callback.getAttributeSourceContainer(), embeddedAttributeJaxbMapping, naturalIdMutability, logicalTableName));
    }
    
    private static void processNestedEmbeddedElement(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmNestedCompositeElementType attributeJaxbMapping, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        callback.addAttributeSource(new SingularAttributeSourceEmbeddedImpl(mappingDocument, callback.getAttributeSourceContainer(), attributeJaxbMapping, naturalIdMutability, logicalTableName));
    }
    
    public static void processDynamicComponentAttribute(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmDynamicComponentType dynamicComponentJaxbMapping, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        callback.addAttributeSource(new SingularAttributeSourceEmbeddedImpl(mappingDocument, callback.getAttributeSourceContainer(), dynamicComponentJaxbMapping, naturalIdMutability, logicalTableName));
    }
    
    public static void processManyToOneAttribute(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmManyToOneType manyToOneAttributeJaxbMapping, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        callback.addAttributeSource(new SingularAttributeSourceManyToOneImpl(mappingDocument, callback.getAttributeSourceContainer(), manyToOneAttributeJaxbMapping, logicalTableName, naturalIdMutability));
    }
    
    public static void processOneToOneAttribute(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmOneToOneType oneToOneAttributeJaxbMapping, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        callback.addAttributeSource(new SingularAttributeSourceOneToOneImpl(mappingDocument, callback.getAttributeSourceContainer(), oneToOneAttributeJaxbMapping, logicalTableName, naturalIdMutability));
    }
    
    public static void processAnyAttribute(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmAnyAssociationType anyAttributeJaxbMapping, final String logicalTableName, final NaturalIdMutability naturalIdMutability) {
        callback.addAttributeSource(new SingularAttributeSourceAnyImpl(mappingDocument, callback.getAttributeSourceContainer(), anyAttributeJaxbMapping, logicalTableName, naturalIdMutability));
    }
    
    public static void processMapAttribute(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmMapType mapAttributesJaxbMapping) {
        callback.addAttributeSource(new PluralAttributeSourceMapImpl(mappingDocument, mapAttributesJaxbMapping, callback.getAttributeSourceContainer()));
    }
    
    public static void processListAttribute(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmListType listAttributeJaxbMapping) {
        callback.addAttributeSource(new PluralAttributeSourceListImpl(mappingDocument, listAttributeJaxbMapping, callback.getAttributeSourceContainer()));
    }
    
    public static void processArrayAttribute(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmArrayType arrayAttributeJaxbMapping) {
        callback.addAttributeSource(new PluralAttributeSourceArrayImpl(mappingDocument, arrayAttributeJaxbMapping, callback.getAttributeSourceContainer()));
    }
    
    public static void processPrimitiveArrayAttribute(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmPrimitiveArrayType primitiveArrayAttributeJaxbMapping) {
        callback.addAttributeSource(new PluralAttributeSourcePrimitiveArrayImpl(mappingDocument, primitiveArrayAttributeJaxbMapping, callback.getAttributeSourceContainer()));
    }
    
    public static void processSetAttribute(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmSetType setAttributeJaxbMapping) {
        callback.addAttributeSource(new PluralAttributeSourceSetImpl(mappingDocument, setAttributeJaxbMapping, callback.getAttributeSourceContainer()));
    }
    
    public static void processBagAttribute(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmBagCollectionType bagAttributeJaxbMapping) {
        callback.addAttributeSource(new PluralAttributeSourceBagImpl(mappingDocument, bagAttributeJaxbMapping, callback.getAttributeSourceContainer()));
    }
    
    public static void processIdBagAttribute(final MappingDocument mappingDocument, final Callback callback, final JaxbHbmIdBagCollectionType idBagAttributeJaxbMapping) {
        callback.addAttributeSource(new PluralAttributeSourceIdBagImpl(mappingDocument, idBagAttributeJaxbMapping, callback.getAttributeSourceContainer()));
    }
    
    public interface Callback
    {
        AttributeSourceContainer getAttributeSourceContainer();
        
        void addAttributeSource(final AttributeSource p0);
    }
}
