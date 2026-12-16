// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityToken;

import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;
import org.apache.xml.security.binding.xmldsig.KeyInfoType;
import org.apache.xml.security.utils.ClassLoaderUtils;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.config.ConfigurationProperties;

public abstract class SecurityTokenFactory
{
    private static SecurityTokenFactory instance;
    
    public static synchronized SecurityTokenFactory getInstance() throws XMLSecurityException {
        if (SecurityTokenFactory.instance == null) {
            final String stf = ConfigurationProperties.getProperty("securityTokenFactory");
            if (stf == null) {
                throw new XMLSecurityException("algorithm.ClassDoesNotExist", new Object[] { "null" });
            }
            Class<?> callingClass = ConfigurationProperties.getCallingClass();
            if (callingClass == null) {
                callingClass = SecurityTokenFactory.class;
            }
            try {
                final Class<SecurityTokenFactory> securityTokenFactoryClass = (Class<SecurityTokenFactory>)ClassLoaderUtils.loadClass(stf, callingClass);
                SecurityTokenFactory.instance = securityTokenFactoryClass.newInstance();
            }
            catch (final ClassNotFoundException | InstantiationException | IllegalAccessException e) {
                throw new XMLSecurityException(e, "algorithm.ClassDoesNotExist", new Object[] { stf });
            }
        }
        return SecurityTokenFactory.instance;
    }
    
    public abstract InboundSecurityToken getSecurityToken(final KeyInfoType p0, final SecurityTokenConstants.KeyUsage p1, final XMLSecurityProperties p2, final InboundSecurityContext p3) throws XMLSecurityException;
}
