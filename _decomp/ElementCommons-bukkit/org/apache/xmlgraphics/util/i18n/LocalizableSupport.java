// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.i18n;

import java.text.MessageFormat;
import java.util.ResourceBundle;
import java.util.Locale;

public class LocalizableSupport implements Localizable
{
    protected LocaleGroup localeGroup;
    protected String bundleName;
    protected ClassLoader classLoader;
    protected Locale locale;
    protected Locale usedLocale;
    protected ResourceBundle resourceBundle;
    
    public LocalizableSupport(final String s) {
        this(s, null);
    }
    
    public LocalizableSupport(final String s, final ClassLoader cl) {
        this.localeGroup = LocaleGroup.DEFAULT;
        this.bundleName = s;
        this.classLoader = cl;
    }
    
    @Override
    public void setLocale(final Locale l) {
        if (this.locale != l) {
            this.locale = l;
            this.resourceBundle = null;
        }
    }
    
    @Override
    public Locale getLocale() {
        return this.locale;
    }
    
    public void setLocaleGroup(final LocaleGroup lg) {
        this.localeGroup = lg;
    }
    
    public LocaleGroup getLocaleGroup() {
        return this.localeGroup;
    }
    
    public void setDefaultLocale(final Locale l) {
        this.localeGroup.setLocale(l);
    }
    
    public Locale getDefaultLocale() {
        return this.localeGroup.getLocale();
    }
    
    @Override
    public String formatMessage(final String key, final Object[] args) {
        this.getResourceBundle();
        return MessageFormat.format(this.resourceBundle.getString(key), args);
    }
    
    public ResourceBundle getResourceBundle() {
        if (this.resourceBundle == null) {
            if (this.locale == null) {
                final Locale l;
                if ((l = this.localeGroup.getLocale()) == null) {
                    this.usedLocale = Locale.getDefault();
                }
                else {
                    this.usedLocale = l;
                }
            }
            else {
                this.usedLocale = this.locale;
            }
            if (this.classLoader == null) {
                this.resourceBundle = ResourceBundle.getBundle(this.bundleName, this.usedLocale);
            }
            else {
                this.resourceBundle = ResourceBundle.getBundle(this.bundleName, this.usedLocale, this.classLoader);
            }
        }
        else if (this.locale == null) {
            Locale l;
            if ((l = this.localeGroup.getLocale()) == null) {
                if (this.usedLocale != (l = Locale.getDefault())) {
                    this.usedLocale = l;
                    if (this.classLoader == null) {
                        this.resourceBundle = ResourceBundle.getBundle(this.bundleName, this.usedLocale);
                    }
                    else {
                        this.resourceBundle = ResourceBundle.getBundle(this.bundleName, this.usedLocale, this.classLoader);
                    }
                }
            }
            else if (this.usedLocale != l) {
                this.usedLocale = l;
                if (this.classLoader == null) {
                    this.resourceBundle = ResourceBundle.getBundle(this.bundleName, this.usedLocale);
                }
                else {
                    this.resourceBundle = ResourceBundle.getBundle(this.bundleName, this.usedLocale, this.classLoader);
                }
            }
        }
        return this.resourceBundle;
    }
}
