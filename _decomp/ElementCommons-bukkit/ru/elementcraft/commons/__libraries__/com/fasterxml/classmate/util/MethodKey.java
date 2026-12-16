// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util;

import java.io.Serializable;

public class MethodKey implements Serializable
{
    private static final Class<?>[] NO_CLASSES;
    private final String _name;
    private final Class<?>[] _argumentTypes;
    private final int _hashCode;
    
    public MethodKey(final String name) {
        this._name = name;
        this._argumentTypes = MethodKey.NO_CLASSES;
        this._hashCode = name.hashCode();
    }
    
    public MethodKey(final String name, final Class<?>[] argTypes) {
        this._name = name;
        this._argumentTypes = argTypes;
        this._hashCode = name.hashCode() + argTypes.length;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null || o.getClass() != this.getClass()) {
            return false;
        }
        final MethodKey other = (MethodKey)o;
        final Class<?>[] otherArgs = other._argumentTypes;
        final int len = this._argumentTypes.length;
        if (otherArgs.length != len) {
            return false;
        }
        for (int i = 0; i < len; ++i) {
            if (otherArgs[i] != this._argumentTypes[i]) {
                return false;
            }
        }
        return this._name.equals(other._name);
    }
    
    @Override
    public int hashCode() {
        return this._hashCode;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(this._name);
        sb.append('(');
        for (int i = 0, len = this._argumentTypes.length; i < len; ++i) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(this._argumentTypes[i].getName());
        }
        sb.append(')');
        return sb.toString();
    }
    
    static {
        NO_CLASSES = new Class[0];
    }
}
