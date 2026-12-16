// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members;

import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import java.lang.reflect.Field;

public final class RawField extends RawMember
{
    protected final Field _field;
    private final int _hashCode;
    
    public RawField(final ResolvedType context, final Field field) {
        super(context);
        this._field = field;
        this._hashCode = ((this._field == null) ? 0 : this._field.hashCode());
    }
    
    @Override
    public Field getRawMember() {
        return this._field;
    }
    
    public boolean isTransient() {
        return Modifier.isTransient(this.getModifiers());
    }
    
    public boolean isVolatile() {
        return Modifier.isVolatile(this.getModifiers());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null || o.getClass() != this.getClass()) {
            return false;
        }
        final RawField other = (RawField)o;
        return other._field == this._field;
    }
    
    @Override
    public int hashCode() {
        return this._hashCode;
    }
}
