// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.meta;

public class MetaKey<T>
{
    private final String key;
    private final Class<T> type;
    private final T defaultValue;
    
    private MetaKey(final String key, final Class<T> type, final T defaultValue) {
        this.key = key;
        this.type = type;
        this.defaultValue = defaultValue;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public Class<T> getType() {
        return this.type;
    }
    
    public T getDefaultValue() {
        return this.defaultValue;
    }
    
    public static <T> MetaKey<T> of(final String key, final Class<T> type) {
        return new MetaKey<T>(key, type, null);
    }
    
    public static <T> MetaKey<T> of(final String key, final Class<T> type, final T defaultValue) {
        return new MetaKey<T>(key, type, defaultValue);
    }
}
