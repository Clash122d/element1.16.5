// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.i18n;

import java.util.ResourceBundle;
import java.util.Locale;

public interface ExtendedLocalizable extends Localizable
{
    void setLocaleGroup(final LocaleGroup p0);
    
    LocaleGroup getLocaleGroup();
    
    void setDefaultLocale(final Locale p0);
    
    Locale getDefaultLocale();
    
    ResourceBundle getResourceBundle();
}
