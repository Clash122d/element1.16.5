// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.encryption;

import java.io.IOException;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Element;

public interface Serializer
{
    byte[] serializeToByteArray(final Element p0) throws Exception;
    
    byte[] serializeToByteArray(final NodeList p0) throws Exception;
    
    Node deserialize(final byte[] p0, final Node p1) throws XMLEncryptionException, IOException;
}
