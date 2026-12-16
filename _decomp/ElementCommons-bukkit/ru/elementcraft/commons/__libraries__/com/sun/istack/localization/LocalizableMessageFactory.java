// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.sun.istack.localization;

import java.util.ResourceBundle;
import java.util.Locale;

public class LocalizableMessageFactory
{
    private final String _bundlename;
    private final ResourceBundleSupplier _rbSupplier;
    
    @Deprecated
    public LocalizableMessageFactory(final String bundlename) {
        this._bundlename = bundlename;
        this._rbSupplier = null;
    }
    
    public LocalizableMessageFactory(final String bundlename, final ResourceBundleSupplier rbSupplier) {
        this._bundlename = bundlename;
        this._rbSupplier = rbSupplier;
    }
    
    public Localizable getMessage(final String key, final Object... args) {
        return new LocalizableMessage(this._bundlename, this._rbSupplier, key, args);
    }
    
    public interface ResourceBundleSupplier
    {
        ResourceBundle getResourceBundle(final Locale p0);
    }
}
