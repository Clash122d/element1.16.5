// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import java.util.List;
import org.apache.xml.security.stax.securityToken.InboundSecurityToken;
import org.apache.xml.security.stax.securityToken.SecurityTokenProvider;

public interface InboundSecurityContext extends SecurityContext
{
    void registerSecurityTokenProvider(final String p0, final SecurityTokenProvider<? extends InboundSecurityToken> p1);
    
    SecurityTokenProvider<? extends InboundSecurityToken> getSecurityTokenProvider(final String p0);
    
    List<SecurityTokenProvider<? extends InboundSecurityToken>> getRegisteredSecurityTokenProviders();
}
