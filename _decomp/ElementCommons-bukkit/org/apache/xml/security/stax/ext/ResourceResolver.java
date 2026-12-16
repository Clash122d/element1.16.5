// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import org.apache.xml.security.exceptions.XMLSecurityException;
import java.io.InputStream;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;

public interface ResourceResolver
{
    boolean isSameDocumentReference();
    
    boolean matches(final XMLSecStartElement p0);
    
    InputStream getInputStreamFromExternalReference() throws XMLSecurityException;
}
