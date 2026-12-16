// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.kyori;

import java.util.Objects;
import java.util.function.IntPredicate;

final class KeyImpl implements Key
{
    private static final IntPredicate NAMESPACE_PREDICATE;
    private static final IntPredicate VALUE_PREDICATE;
    private final String namespace;
    private final String value;
    
    KeyImpl(final String namespace, final String value) {
        if (!namespaceValid(namespace)) {
            throw new ParseException("Non [a-z0-9_.-] character in namespace of location: " + asString(namespace, value));
        }
        if (!valueValid(value)) {
            throw new ParseException("Non [a-z0-9/._-] character in path of location: " + asString(namespace, value));
        }
        this.namespace = namespace;
        this.value = value;
    }
    
    static boolean namespaceValid(final String namespace) {
        return namespace.chars().allMatch(KeyImpl.NAMESPACE_PREDICATE);
    }
    
    static boolean valueValid(final String value) {
        return value.chars().allMatch(KeyImpl.VALUE_PREDICATE);
    }
    
    @Override
    public String namespace() {
        return this.namespace;
    }
    
    @Override
    public String value() {
        return this.value;
    }
    
    @Override
    public String asString() {
        return asString(this.namespace, this.value);
    }
    
    private static String asString(final String namespace, final String value) {
        return namespace + ':' + value;
    }
    
    @Override
    public String toString() {
        return this.asString();
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Key)) {
            return false;
        }
        final Key that = (Key)other;
        return Objects.equals(this.namespace, that.namespace()) && Objects.equals(this.value, that.value());
    }
    
    @Override
    public int hashCode() {
        int result = this.namespace.hashCode();
        result = 31 * result + this.value.hashCode();
        return result;
    }
    
    @Override
    public int compareTo(final Key that) {
        final int value = this.value.compareTo(that.value());
        if (value != 0) {
            return clampCompare(value);
        }
        return clampCompare(this.namespace.compareTo(that.namespace()));
    }
    
    private static int clampCompare(final int value) {
        if (value < 0) {
            return -1;
        }
        if (value > 0) {
            return 1;
        }
        return value;
    }
    
    static {
        NAMESPACE_PREDICATE = (value -> value == 95 || value == 45 || (value >= 97 && value <= 122) || (value >= 48 && value <= 57) || value == 46);
        VALUE_PREDICATE = (value -> value == 95 || value == 45 || (value >= 97 && value <= 122) || (value >= 48 && value <= 57) || value == 47 || value == 46);
    }
}
