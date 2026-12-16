// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.translation;

import java.text.MessageFormat;
import net.kyori.adventure.key.Key;
import java.util.Locale;

public interface Translator
{
    default Locale parseLocale(final String string) {
        final String[] segments = string.split("_", 3);
        final int length = segments.length;
        if (length == 1) {
            return new Locale(string);
        }
        if (length == 2) {
            return new Locale(segments[0], segments[1]);
        }
        if (length == 3) {
            return new Locale(segments[0], segments[1], segments[2]);
        }
        return null;
    }
    
    Key name();
    
    MessageFormat translate(final String key, final Locale locale);
}
