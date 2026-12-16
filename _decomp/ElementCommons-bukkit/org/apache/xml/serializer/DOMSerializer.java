// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.serializer;

import java.io.IOException;
import org.w3c.dom.Node;

public interface DOMSerializer
{
    void serialize(final Node p0) throws IOException;
}
