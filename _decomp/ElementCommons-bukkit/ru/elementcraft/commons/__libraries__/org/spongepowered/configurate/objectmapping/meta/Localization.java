// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

final class Localization
{
    private Localization() {
    }
    
    static String key(final ResourceBundle bundle, final String key) {
        try {
            return bundle.getString(key);
        }
        catch (final MissingResourceException ex) {
            return key;
        }
    }
}
