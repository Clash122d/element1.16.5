// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature.reference;

import org.w3c.dom.Node;
import java.util.Iterator;

public interface ReferenceNodeSetData extends ReferenceData
{
    Iterator<Node> iterator();
}
