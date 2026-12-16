// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.securityToken;

import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;

public class X509SubjectNameSecurityToken extends X509SecurityToken
{
    private String subjectName;
    
    protected X509SubjectNameSecurityToken(final SecurityTokenConstants.TokenType tokenType, final InboundSecurityContext inboundSecurityContext, final String id) {
        super(tokenType, inboundSecurityContext, id, SecurityTokenConstants.KeyIdentifier_X509SubjectName, false);
    }
    
    public String getSubjectName() {
        return this.subjectName;
    }
    
    public void setSubjectName(final String subjectName) {
        this.subjectName = subjectName;
    }
}
