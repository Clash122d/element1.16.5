// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl;

import org.apache.xml.security.stax.config.ConfigurationProperties;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.securityEvent.AlgorithmSuiteSecurityEvent;
import org.apache.xml.security.stax.securityEvent.SecurityEventConstants;
import org.apache.xml.security.stax.securityEvent.SecurityEvent;
import java.util.HashMap;
import org.apache.xml.security.stax.securityToken.InboundSecurityToken;
import org.apache.xml.security.stax.securityToken.SecurityTokenProvider;
import java.util.Map;
import org.apache.xml.security.stax.ext.InboundSecurityContext;

public class InboundSecurityContextImpl extends AbstractSecurityContextImpl implements InboundSecurityContext
{
    private static final Boolean allowMD5Algorithm;
    private final Map<String, SecurityTokenProvider<? extends InboundSecurityToken>> securityTokenProviders;
    
    public InboundSecurityContextImpl() {
        this.securityTokenProviders = new HashMap<String, SecurityTokenProvider<? extends InboundSecurityToken>>();
    }
    
    @Override
    protected void forwardSecurityEvent(final SecurityEvent securityEvent) throws XMLSecurityException {
        if (!InboundSecurityContextImpl.allowMD5Algorithm && SecurityEventConstants.AlgorithmSuite.equals(securityEvent.getSecurityEventType())) {
            final AlgorithmSuiteSecurityEvent algorithmSuiteSecurityEvent = (AlgorithmSuiteSecurityEvent)securityEvent;
            if (algorithmSuiteSecurityEvent.getAlgorithmURI().contains("md5") || algorithmSuiteSecurityEvent.getAlgorithmURI().contains("MD5")) {
                throw new XMLSecurityException("secureProcessing.AllowMD5Algorithm");
            }
        }
        super.forwardSecurityEvent(securityEvent);
    }
    
    @Override
    public void registerSecurityTokenProvider(final String id, final SecurityTokenProvider<? extends InboundSecurityToken> securityTokenProvider) {
        if (id == null) {
            throw new IllegalArgumentException("Id must not be null");
        }
        this.securityTokenProviders.put(id, securityTokenProvider);
    }
    
    @Override
    public SecurityTokenProvider<? extends InboundSecurityToken> getSecurityTokenProvider(final String id) {
        return this.securityTokenProviders.get(id);
    }
    
    @Override
    public List<SecurityTokenProvider<? extends InboundSecurityToken>> getRegisteredSecurityTokenProviders() {
        return new ArrayList<SecurityTokenProvider<? extends InboundSecurityToken>>(this.securityTokenProviders.values());
    }
    
    static {
        allowMD5Algorithm = Boolean.valueOf(ConfigurationProperties.getProperty("AllowMD5Algorithm"));
    }
}
