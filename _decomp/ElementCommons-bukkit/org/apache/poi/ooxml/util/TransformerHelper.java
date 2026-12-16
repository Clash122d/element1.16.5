// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ooxml.util;

import org.apache.poi.util.XMLHelper;
import javax.xml.transform.TransformerFactory;
import org.apache.poi.util.Removal;

@Removal(version = "6.0.0")
@Deprecated
public final class TransformerHelper
{
    private TransformerHelper() {
    }
    
    public static TransformerFactory getFactory() {
        return XMLHelper.getTransformerFactory();
    }
}
