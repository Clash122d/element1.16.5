// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import org.apache.xml.security.stax.securityToken.OutboundSecurityToken;
import org.apache.xml.security.stax.securityToken.SecurityTokenProvider;
import java.util.Map;
import org.apache.xml.security.stax.ext.OutboundSecurityContext;

public class OutboundSecurityContextImpl extends AbstractSecurityContextImpl implements OutboundSecurityContext
{
    private final Map<String, SecurityTokenProvider<OutboundSecurityToken>> securityTokenProviders;
    
    public OutboundSecurityContextImpl() {
        this.securityTokenProviders = new HashMap<String, SecurityTokenProvider<OutboundSecurityToken>>();
    }
    
    @Override
    public void registerSecurityTokenProvider(final String id, final SecurityTokenProvider<OutboundSecurityToken> securityTokenProvider) {
        if (id == null) {
            throw new IllegalArgumentException("Id must not be null");
        }
        this.securityTokenProviders.put(id, securityTokenProvider);
    }
    
    @Override
    public SecurityTokenProvider<OutboundSecurityToken> getSecurityTokenProvider(final String id) {
        return this.securityTokenProviders.get(id);
    }
    
    @Override
    public List<SecurityTokenProvider<OutboundSecurityToken>> getRegisteredSecurityTokenProviders() {
        return new ArrayList<SecurityTokenProvider<OutboundSecurityToken>>(this.securityTokenProviders.values());
    }
}
