// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members;

import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util.MethodKey;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import java.lang.reflect.Constructor;

public final class RawConstructor extends RawMember
{
    protected final Constructor<?> _constructor;
    protected final int _hashCode;
    
    public RawConstructor(final ResolvedType context, final Constructor<?> constructor) {
        super(context);
        this._constructor = constructor;
        this._hashCode = ((this._constructor == null) ? 0 : this._constructor.hashCode());
    }
    
    public MethodKey createKey() {
        final String name = "<init>";
        final Class<?>[] argTypes = this._constructor.getParameterTypes();
        return new MethodKey(name, argTypes);
    }
    
    @Override
    public Constructor<?> getRawMember() {
        return this._constructor;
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
        final RawConstructor other = (RawConstructor)o;
        return other._constructor == this._constructor;
    }
}
