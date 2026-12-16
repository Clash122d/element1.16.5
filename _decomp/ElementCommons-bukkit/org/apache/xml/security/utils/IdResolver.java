// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import org.w3c.dom.Document;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;

@Deprecated
public final class IdResolver
{
    private IdResolver() {
    }
    
    public static void registerElementById(final Element element, final Attr id) {
        element.setIdAttributeNode(id, true);
    }
    
    public static Element getElementById(final Document doc, final String id) {
        return doc.getElementById(id);
    }
}
