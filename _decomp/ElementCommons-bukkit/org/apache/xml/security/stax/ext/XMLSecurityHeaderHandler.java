// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.util.Deque;

public interface XMLSecurityHeaderHandler
{
    void handle(final InputProcessorChain p0, final XMLSecurityProperties p1, final Deque<XMLSecEvent> p2, final Integer p3) throws XMLSecurityException;
}
