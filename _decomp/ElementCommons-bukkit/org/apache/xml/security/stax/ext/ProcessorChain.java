// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.stream.XMLStreamException;

public interface ProcessorChain
{
    void reset();
    
    void doFinal() throws XMLStreamException, XMLSecurityException;
}
