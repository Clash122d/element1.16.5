// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util;

import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;

public class ResolvedTypeKey
{
    private final Class<?> _erasedType;
    private final ResolvedType[] _typeParameters;
    private final int _hashCode;
    
    public ResolvedTypeKey(final Class<?> simpleType) {
        this(simpleType, null);
    }
    
    public ResolvedTypeKey(final Class<?> erasedType, ResolvedType[] tp) {
        if (tp != null && tp.length == 0) {
            tp = null;
        }
        this._erasedType = erasedType;
        this._typeParameters = tp;
        int h = erasedType.getName().hashCode();
        if (tp != null) {
            h += tp.length;
        }
        this._hashCode = h;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("[CacheKey: ");
        sb.append(this._erasedType.getName()).append('(');
        if (this._typeParameters != null) {
            for (int i = 0; i < this._typeParameters.length; ++i) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(this._typeParameters[i]);
            }
        }
        sb.append(")]");
        return sb.toString();
    }
    
    @Override
    public int hashCode() {
        return this._hashCode;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null || o.getClass() != this.getClass()) {
            return false;
        }
        final ResolvedTypeKey other = (ResolvedTypeKey)o;
        if (other._erasedType != this._erasedType) {
            return false;
        }
        final ResolvedType[] otherTP = other._typeParameters;
        if (this._typeParameters == null) {
            return otherTP == null;
        }
        if (otherTP == null || otherTP.length != this._typeParameters.length) {
            return false;
        }
        for (int i = 0, len = this._typeParameters.length; i < len; ++i) {
            if (!this._typeParameters[i].equals(otherTP[i])) {
                return false;
            }
        }
        return true;
    }
}
