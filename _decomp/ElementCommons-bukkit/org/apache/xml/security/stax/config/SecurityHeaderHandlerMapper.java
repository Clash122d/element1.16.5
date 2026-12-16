// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.config;

import java.util.List;
import org.apache.xml.security.utils.ClassLoaderUtils;
import org.apache.xml.security.configuration.HandlerType;
import java.util.HashMap;
import org.apache.xml.security.configuration.SecurityHeaderHandlersType;
import javax.xml.namespace.QName;
import java.util.Map;

public final class SecurityHeaderHandlerMapper
{
    private static Map<QName, Class<?>> handlerClassMap;
    
    private SecurityHeaderHandlerMapper() {
    }
    
    protected static synchronized void init(final SecurityHeaderHandlersType securityHeaderHandlersType, final Class<?> callingClass) throws Exception {
        final List<HandlerType> handlerList = securityHeaderHandlersType.getHandler();
        SecurityHeaderHandlerMapper.handlerClassMap = new HashMap<QName, Class<?>>(handlerList.size() + 1);
        for (int i = 0; i < handlerList.size(); ++i) {
            final HandlerType handlerType = handlerList.get(i);
            final QName qName = new QName(handlerType.getURI(), handlerType.getNAME());
            SecurityHeaderHandlerMapper.handlerClassMap.put(qName, ClassLoaderUtils.loadClass(handlerType.getJAVACLASS(), callingClass));
        }
    }
    
    public static Class<?> getSecurityHeaderHandler(final QName name) {
        return SecurityHeaderHandlerMapper.handlerClassMap.get(name);
    }
}
