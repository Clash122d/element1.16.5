// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.name;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Annotations;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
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
        return '@' + Named.class.getName() + '(' + Annotations.memberValueString("value", this.value) + ')';
    }
    
    @Override
    public Class<? extends Annotation> annotationType() {
        return Named.class;
    }
}
