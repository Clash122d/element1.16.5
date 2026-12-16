// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.name;

import java.lang.annotation.Annotation;
import com.sekwah.advancedportals.shadowed.inject.internal.Annotations;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.io.Serializable;

class NamedImpl implements Named, Serializable
{
    private final String value;
    private static final long serialVersionUID = 0L;
    
    public NamedImpl(final String value) {
        this.value = Preconditions.checkNotNull(value, (Object)"name");
    }
    
    @Override
    public String value() {
        return this.value;
    }
    
    @Override
    public int hashCode() {
        return 127 * "value".hashCode() ^ this.value.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof Named)) {
            return false;
        }
        final Named other = (Named)o;
        return this.value.equals(other.value());
    }
    
    @Override
    public String toString() {
        final String name = Named.class.getName();
        final String memberValueString = Annotations.memberValueString("value", this.value);
        return new StringBuilder(3 + String.valueOf(name).length() + String.valueOf(memberValueString).length()).append("@").append(name).append("(").append(memberValueString).append(")").toString();
    }
    
    @Override
    public Class<? extends Annotation> annotationType() {
        return Named.class;
    }
}
