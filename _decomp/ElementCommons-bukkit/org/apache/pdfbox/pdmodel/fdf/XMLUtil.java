// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import org.w3c.dom.Element;
import java.io.IOException;
import org.w3c.dom.Document;
import java.io.InputStream;

@Deprecated
final class XMLUtil
{
    private XMLUtil() {
    }
    
    public static Document parse(final InputStream is) throws IOException {
        return org.apache.pdfbox.util.XMLUtil.parse(is);
    }
    
    public static String getNodeValue(final Element node) {
        return org.apache.pdfbox.util.XMLUtil.getNodeValue(node);
    }
}
