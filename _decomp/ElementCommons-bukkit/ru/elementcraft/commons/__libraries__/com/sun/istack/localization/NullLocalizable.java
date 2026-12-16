// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.sun.istack.localization;

import java.util.ResourceBundle;
import java.util.Locale;

public final class NullLocalizable implements Localizable
{
    private final String msg;
    
    public NullLocalizable(final String msg) {
        if (msg == null) {
            throw new IllegalArgumentException();
        }
        this.msg = msg;
    }
    
    @Override
    public String getKey() {
        return "\u0000";
    }
    
    @Override
    public Object[] getArguments() {
        return new Object[] { this.msg };
    }
    
    @Override
    public String getResourceBundleName() {
        return "";
    }
    
    @Override
    public ResourceBundle getResourceBundle(final Locale locale) {
        return null;
    }
}
