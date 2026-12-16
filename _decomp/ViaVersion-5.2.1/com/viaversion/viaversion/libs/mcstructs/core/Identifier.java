// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.core;

import java.util.Objects;

public class Identifier
{
    public static final String VALID_KEY_CHARS = "[_\\-a-z0-9.]*";
    public static final String VALID_VALUE_CHARS = "[_\\-a-z0-9/.]*";
    private final String key;
    private final String value;
    
    public static Identifier of(final String value) {
        final int splitIndex = value.indexOf(58);
        final String key = (splitIndex <= 0) ? "minecraft" : value.substring(0, splitIndex);
        final String val = (splitIndex == -1) ? value : value.substring(splitIndex + 1);
        return of(key, val);
    }
    
    public static Identifier tryOf(final String value) {
        try {
            return of(value);
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    public static Identifier of(final String key, final String value) {
        return new Identifier(key, value);
    }
    
    private Identifier(final String key, final String value) {
        if (!key.matches("[_\\-a-z0-9.]*")) {
            throw new IllegalArgumentException("Key contains illegal chars");
        }
        if (!value.matches("[_\\-a-z0-9/.]*")) {
            throw new IllegalArgumentException("Value contains illegal chars");
        }
        this.key = key;
        this.value = value;
    }
    
    public String get() {
        return this.key + ":" + this.value;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public String getValue() {
        return this.value;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Identifier that = (Identifier)o;
        return Objects.equals(this.key, that.key) && Objects.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.key, this.value);
    }
    
    @Override
    public String toString() {
        return "Identifier{key='" + this.key + '\'' + ", value='" + this.value + '\'' + '}';
    }
}
