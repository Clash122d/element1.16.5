// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.rasterizer;

import java.util.MissingResourceException;
import java.util.Locale;
import org.apache.batik.i18n.LocalizableSupport;

public class Messages
{
    protected static final String RESOURCES = "org.apache.batik.apps.rasterizer.resources.Messages";
    protected static LocalizableSupport localizableSupport;
    
    protected Messages() {
    }
    
    public static void setLocale(final Locale l) {
        Messages.localizableSupport.setLocale(l);
    }
    
    public static Locale getLocale() {
        return Messages.localizableSupport.getLocale();
    }
    
    public static String formatMessage(final String key, final Object[] args) throws MissingResourceException {
        return Messages.localizableSupport.formatMessage(key, args);
    }
    
    public static String get(final String key) throws MissingResourceException {
        return formatMessage(key, null);
    }
    
    public static String get(final String key, final String def) {
        String value = def;
        try {
            value = get(key);
        }
        catch (final MissingResourceException ex) {}
        return value;
    }
    
    static {
        Messages.localizableSupport = new LocalizableSupport("org.apache.batik.apps.rasterizer.resources.Messages", Messages.class.getClassLoader());
    }
}
