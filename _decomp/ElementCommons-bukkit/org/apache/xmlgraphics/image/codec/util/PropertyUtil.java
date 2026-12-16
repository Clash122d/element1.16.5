// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.util;

import java.util.MissingResourceException;
import org.apache.xmlgraphics.util.i18n.LocalizableSupport;

public final class PropertyUtil
{
    private static final String RESOURCES = "org.apache.xmlgraphics.image.codec.Messages";
    private static final LocalizableSupport LOCALIZABLESUPPORT;
    
    private PropertyUtil() {
    }
    
    public static String getString(final String key) {
        try {
            return PropertyUtil.LOCALIZABLESUPPORT.formatMessage(key, null);
        }
        catch (final MissingResourceException e) {
            return key;
        }
    }
    
    static {
        LOCALIZABLESUPPORT = new LocalizableSupport("org.apache.xmlgraphics.image.codec.Messages", PropertyUtil.class.getClassLoader());
    }
}
