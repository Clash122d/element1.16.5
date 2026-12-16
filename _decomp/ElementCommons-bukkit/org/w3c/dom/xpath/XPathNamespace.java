// 
// Decompiled by Procyon v0.6.0
// 

package org.w3c.dom.xpath;

import org.w3c.dom.Element;
import org.w3c.dom.Node;

public interface XPathNamespace extends Node
{
    public static final short XPATH_NAMESPACE_NODE = 13;
    
    Element getOwnerElement();
}
