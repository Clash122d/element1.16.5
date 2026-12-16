// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.sun.istack.localization;

import java.util.ResourceBundle;
import java.util.Locale;
import java.util.Arrays;

public final class LocalizableMessage implements Localizable
{
    private final String _bundlename;
    private final LocalizableMessageFactory.ResourceBundleSupplier _rbSupplier;
    private final String _key;
    private final Object[] _args;
    
    @Deprecated
    public LocalizableMessage(final String bundlename, final String key, final Object... args) {
        this(bundlename, null, key, args);
    }
    
    public LocalizableMessage(final String bundlename, final LocalizableMessageFactory.ResourceBundleSupplier rbSupplier, final String key, Object... args) {
        this._bundlename = bundlename;
        this._rbSupplier = rbSupplier;
        this._key = key;
        if (args == null) {
            args = new Object[0];
        }
        this._args = args;
    }
    
    @Override
    public String getKey() {
        return this._key;
    }
    
    @Override
    public Object[] getArguments() {
        return Arrays.copyOf(this._args, this._args.length);
    }
    
    @Override
    public String getResourceBundleName() {
        return this._bundlename;
    }
    
    @Override
    public ResourceBundle getResourceBundle(final Locale locale) {
        if (this._rbSupplier == null) {
            return null;
        }
        return this._rbSupplier.getResourceBundle(locale);
    }
}
