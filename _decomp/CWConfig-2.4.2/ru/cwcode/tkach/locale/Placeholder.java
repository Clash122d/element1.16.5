// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale;

import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.locale.platform.MiniLocale;

public final class Placeholder
{
    private Placeholder() {
        throw new RuntimeException();
    }
    
    public static Placeholders add(final String key, final String value) {
        return MiniLocale.getInstance().emptyPlaceholders().add(key, value);
    }
    
    public static Placeholders unparsed(final String key, final String value) {
        return MiniLocale.getInstance().emptyPlaceholders().unparsed(key, value);
    }
    
    public static Placeholders add(final String key, final double value) {
        return MiniLocale.getInstance().emptyPlaceholders().add(key, value);
    }
    
    public static Placeholders add(final String key, final int value) {
        return MiniLocale.getInstance().emptyPlaceholders().add(key, value);
    }
    
    public static Placeholders add(final String key, final float value) {
        return MiniLocale.getInstance().emptyPlaceholders().add(key, value);
    }
    
    public static Placeholders add(final String key, final long value) {
        return MiniLocale.getInstance().emptyPlaceholders().add(key, value);
    }
    
    public static Placeholders add(final String key, final boolean value) {
        return MiniLocale.getInstance().emptyPlaceholders().add(key, value);
    }
    
    public static Placeholders add(final Object tag) {
        return MiniLocale.getInstance().emptyPlaceholders().add(tag);
    }
    
    public static Placeholders add(final String key, final Component value) {
        return MiniLocale.getInstance().emptyPlaceholders().add(key, value);
    }
    
    public static Placeholders add(final String key, final Message message) {
        return MiniLocale.getInstance().emptyPlaceholders().add(key, message.serialize());
    }
    
    public static Placeholders add(final String key, final Object value) {
        return MiniLocale.getInstance().emptyPlaceholders().add(key, value);
    }
}
