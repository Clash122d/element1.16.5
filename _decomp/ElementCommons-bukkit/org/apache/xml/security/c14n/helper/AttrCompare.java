// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n.helper;

import java.io.Serializable;
import org.w3c.dom.Attr;
import java.util.Comparator;

public class AttrCompare implements Comparator<Attr>, Serializable
{
    private static final long serialVersionUID = -7113259629930576230L;
    private static final int ATTR0_BEFORE_ATTR1 = -1;
    private static final int ATTR1_BEFORE_ATTR0 = 1;
    private static final String XMLNS = "http://www.w3.org/2000/xmlns/";
    
    @Override
    public int compare(final Attr attr0, final Attr attr1) {
        final String namespaceURI0 = attr0.getNamespaceURI();
        final String namespaceURI2 = attr1.getNamespaceURI();
        final boolean isNamespaceAttr0 = "http://www.w3.org/2000/xmlns/".equals(namespaceURI0);
        final boolean isNamespaceAttr2 = "http://www.w3.org/2000/xmlns/".equals(namespaceURI2);
        if (isNamespaceAttr0) {
            if (isNamespaceAttr2) {
                String localname0 = attr0.getLocalName();
                String localname2 = attr1.getLocalName();
                if ("xmlns".equals(localname0)) {
                    localname0 = "";
                }
                if ("xmlns".equals(localname2)) {
                    localname2 = "";
                }
                return localname0.compareTo(localname2);
            }
            return -1;
        }
        else {
            if (isNamespaceAttr2) {
                return 1;
            }
            if (namespaceURI0 == null) {
                if (namespaceURI2 == null) {
                    final String name0 = attr0.getName();
                    final String name2 = attr1.getName();
                    return name0.compareTo(name2);
                }
                return -1;
            }
            else {
                if (namespaceURI2 == null) {
                    return 1;
                }
                final int a = namespaceURI0.compareTo(namespaceURI2);
                if (a != 0) {
                    return a;
                }
                return attr0.getLocalName().compareTo(attr1.getLocalName());
            }
        }
    }
}
