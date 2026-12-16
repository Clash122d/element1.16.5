// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

import org.apache.xml.security.stax.securityToken.InboundSecurityToken;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import java.util.List;
import org.apache.xml.security.stax.securityToken.SecurityToken;

public abstract class AbstractSecuredElementSecurityEvent extends AbstractElementSecurityEvent
{
    private boolean attachment;
    private boolean signed;
    private boolean encrypted;
    private SecurityToken securityToken;
    private List<XMLSecurityConstants.ContentType> protectionOrder;
    
    public AbstractSecuredElementSecurityEvent(final SecurityEventConstants.Event securityEventType, final SecurityToken securityToken, final List<XMLSecurityConstants.ContentType> protectionOrder) {
        this(securityEventType, securityToken, protectionOrder, false, false);
    }
    
    public AbstractSecuredElementSecurityEvent(final SecurityEventConstants.Event securityEventType, final SecurityToken securityToken, final List<XMLSecurityConstants.ContentType> protectionOrder, final boolean signed, final boolean encrypted) {
        super(securityEventType);
        this.securityToken = securityToken;
        this.protectionOrder = protectionOrder;
        this.signed = signed;
        this.encrypted = encrypted;
    }
    
    public SecurityToken getSecurityToken() {
        return this.securityToken;
    }
    
    public void setSecurityToken(final InboundSecurityToken securityToken) {
        this.securityToken = securityToken;
    }
    
    public boolean isSigned() {
        return this.signed;
    }
    
    public void setSigned(final boolean signed) {
        this.signed = signed;
    }
    
    public List<XMLSecurityConstants.ContentType> getProtectionOrder() {
        return this.protectionOrder;
    }
    
    public void setProtectionOrder(final List<XMLSecurityConstants.ContentType> protectionOrder) {
        this.protectionOrder = protectionOrder;
    }
    
    public boolean isEncrypted() {
        return this.encrypted;
    }
    
    public void setEncrypted(final boolean encrypted) {
        this.encrypted = encrypted;
    }
    
    public boolean isAttachment() {
        return this.attachment;
    }
    
    public void setAttachment(final boolean attachment) {
        this.attachment = attachment;
    }
}
