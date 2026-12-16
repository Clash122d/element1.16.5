// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFilterParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFilterDefinitionType;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

class FilterDefinitionBinder
{
    private static final Logger log;
    
    static void processFilterDefinition(final HbmLocalMetadataBuildingContext context, final JaxbHbmFilterDefinitionType jaxbFilterDefinitionMapping) {
        Map<String, JdbcMapping> parameterMap = null;
        final String condition = jaxbFilterDefinitionMapping.getCondition();
        for (final Serializable content : jaxbFilterDefinitionMapping.getContent()) {
            if (content instanceof String) {
                final String contentString = content.toString().trim();
                if (!StringHelper.isNotEmpty(contentString) || condition == null || !FilterDefinitionBinder.log.isDebugEnabled()) {
                    continue;
                }
                FilterDefinitionBinder.log.debugf("filter-def [name=%s, origin=%s] defined multiple conditions, accepting arbitrary one", jaxbFilterDefinitionMapping.getName(), context.getOrigin().toString());
            }
            else {
                JaxbHbmFilterParameterType jaxbParameterMapping;
                if (content instanceof JaxbHbmFilterParameterType) {
                    jaxbParameterMapping = (JaxbHbmFilterParameterType)content;
                }
                else {
                    if (!(content instanceof JAXBElement)) {
                        throw new MappingException("Unable to decipher filter-def content type [" + content.getClass().getName(), context.getOrigin());
                    }
                    final JAXBElement<JaxbHbmFilterParameterType> jaxbElement = (JAXBElement<JaxbHbmFilterParameterType>)content;
                    jaxbParameterMapping = jaxbElement.getValue();
                }
                if (parameterMap == null) {
                    parameterMap = new HashMap<String, JdbcMapping>();
                }
                parameterMap.put(jaxbParameterMapping.getParameterName(), context.getMetadataCollector().getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(jaxbParameterMapping.getParameterValueTypeName()));
            }
        }
        context.getMetadataCollector().addFilterDefinition(new FilterDefinition(jaxbFilterDefinitionMapping.getName(), condition, parameterMap));
        FilterDefinitionBinder.log.debugf("Processed filter definition : %s", jaxbFilterDefinitionMapping.getName());
    }
    
    static {
        log = Logger.getLogger(FilterDefinitionBinder.class);
    }
}
