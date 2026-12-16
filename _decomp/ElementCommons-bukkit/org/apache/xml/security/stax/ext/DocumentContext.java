// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import java.util.Map;
import java.util.List;

public interface DocumentContext
{
    String getEncoding();
    
    String getBaseURI();
    
    void setIsInEncryptedContent(final int p0, final Object p1);
    
    void unsetIsInEncryptedContent(final Object p0);
    
    boolean isInEncryptedContent();
    
    void setIsInSignedContent(final int p0, final Object p1);
    
    void unsetIsInSignedContent(final Object p0);
    
    boolean isInSignedContent();
    
    List<XMLSecurityConstants.ContentType> getProtectionOrder();
    
    Map<Integer, XMLSecurityConstants.ContentType> getContentTypeMap();
}
