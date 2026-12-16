// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util;

import java.io.Serializable;

public class ClassKey implements Comparable<ClassKey>, Serializable
{
    private final String _className;
    private final Class<?> _class;
    private final int _hashCode;
    
    public ClassKey(final Class<?> clz) {
        this._class = clz;
        this._className = clz.getName();
        this._hashCode = this._className.hashCode();
    }
    
    @Override
    public int compareTo(final ClassKey other) {
        return this._className.compareTo(other._className);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (o.getClass() != this.getClass()) {
            return false;
        }
        final ClassKey other = (ClassKey)o;
        return other._class == this._class;
    }
    
    @Override
    public int hashCode() {
        return this._hashCode;
    }
    
    @Override
    public String toString() {
        return this._className;
    }
}
