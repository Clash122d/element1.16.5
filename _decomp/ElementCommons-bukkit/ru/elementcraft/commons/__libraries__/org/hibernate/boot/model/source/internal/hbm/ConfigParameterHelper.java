// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import java.util.Iterator;
import java.util.HashMap;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmConfigParameterType;
import java.util.List;
import java.util.Properties;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ConfigParameterContainer;

public class ConfigParameterHelper
{
    public static Map<String, String> extractConfigParameters(final ConfigParameterContainer container) {
        return extractConfigParameters(container.getConfigParameters());
    }
    
    public static Properties extractConfigParametersAsProperties(final ConfigParameterContainer container) {
        final Properties properties = new Properties();
        properties.putAll(extractConfigParameters(container.getConfigParameters()));
        return properties;
    }
    
    private static Map<String, String> extractConfigParameters(final List<JaxbHbmConfigParameterType> paramElementList) {
        if (CollectionHelper.isEmpty(paramElementList)) {
            return Collections.emptyMap();
        }
        final Map<String, String> params = new HashMap<String, String>();
        for (final JaxbHbmConfigParameterType paramElement : paramElementList) {
            params.put(paramElement.getName(), paramElement.getValue());
        }
        return params;
    }
    
    private ConfigParameterHelper() {
    }
}
