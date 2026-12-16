// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n.helper;

import org.w3c.dom.Attr;

public final class C14nHelper
{
    private C14nHelper() {
    }
    
    public static boolean namespaceIsRelative(final Attr namespace) {
        return !namespaceIsAbsolute(namespace);
    }
    
    public static boolean namespaceIsRelative(final String namespaceValue) {
        return !namespaceIsAbsolute(namespaceValue);
    }
    
    public static boolean namespaceIsAbsolute(final Attr namespace) {
        return namespaceIsAbsolute(namespace.getValue());
    }
    
    public static boolean namespaceIsAbsolute(final String namespaceValue) {
        return namespaceValue.length() == 0 || namespaceValue.indexOf(58) > 0;
    }
}
