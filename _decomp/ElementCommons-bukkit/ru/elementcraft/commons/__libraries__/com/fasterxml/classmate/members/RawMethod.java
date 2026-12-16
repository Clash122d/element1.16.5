// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members;

import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util.MethodKey;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import java.lang.reflect.Method;

public final class RawMethod extends RawMember
{
    protected final Method _method;
    protected final int _hashCode;
    
    public RawMethod(final ResolvedType context, final Method method) {
        super(context);
        this._method = method;
        this._hashCode = ((this._method == null) ? 0 : this._method.hashCode());
    }
    
    @Override
    public Method getRawMember() {
        return this._method;
    }
    
    public boolean isAbstract() {
        return Modifier.isAbstract(this.getModifiers());
    }
    
    public boolean isStrict() {
        return Modifier.isStrict(this.getModifiers());
    }
    
    public boolean isNative() {
        return Modifier.isNative(this.getModifiers());
    }
    
    public boolean isSynchronized() {
        return Modifier.isSynchronized(this.getModifiers());
    }
    
    public MethodKey createKey() {
        final String name = this._method.getName();
        final Class<?>[] argTypes = this._method.getParameterTypes();
        return new MethodKey(name, argTypes);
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
        final RawMethod other = (RawMethod)o;
        return other._method == this._method;
    }
}
