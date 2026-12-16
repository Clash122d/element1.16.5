// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.sun.istack.localization;

import java.util.ResourceBundle;
import java.util.Locale;

public interface Localizable
{
    public static final String NOT_LOCALIZABLE = "\u0000";
    
    String getKey();
    
    Object[] getArguments();
    
    String getResourceBundleName();
    
    ResourceBundle getResourceBundle(final Locale p0);
}
