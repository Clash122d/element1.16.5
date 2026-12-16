// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import java.util.List;
import org.apache.xml.security.stax.securityToken.OutboundSecurityToken;
import org.apache.xml.security.stax.securityToken.SecurityTokenProvider;

public interface OutboundSecurityContext extends SecurityContext
{
    void registerSecurityTokenProvider(final String p0, final SecurityTokenProvider<OutboundSecurityToken> p1);
    
    SecurityTokenProvider<OutboundSecurityToken> getSecurityTokenProvider(final String p0);
    
    List<SecurityTokenProvider<OutboundSecurityToken>> getRegisteredSecurityTokenProviders();
}
