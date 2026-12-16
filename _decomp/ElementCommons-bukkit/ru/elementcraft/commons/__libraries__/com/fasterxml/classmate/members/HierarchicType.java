// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members;

import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;

public final class HierarchicType
{
    protected final boolean _isMixin;
    protected final ResolvedType _type;
    protected final int _priority;
    
    public HierarchicType(final ResolvedType type, final boolean mixin, final int priority) {
        this._type = type;
        this._isMixin = mixin;
        this._priority = priority;
    }
    
    public ResolvedType getType() {
        return this._type;
    }
    
    public Class<?> getErasedType() {
        return this._type.getErasedType();
    }
    
    public boolean isMixin() {
        return this._isMixin;
    }
    
    public int getPriority() {
        return this._priority;
    }
    
    @Override
    public String toString() {
        return this._type.toString();
    }
    
    @Override
    public int hashCode() {
        return this._type.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null || o.getClass() != this.getClass()) {
            return false;
        }
        final HierarchicType other = (HierarchicType)o;
        return this._type.equals(other._type);
    }
}
