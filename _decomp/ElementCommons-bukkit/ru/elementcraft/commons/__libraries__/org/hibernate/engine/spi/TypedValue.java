// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.io.IOException;
import java.io.ObjectInputStream;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ValueHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.io.Serializable;

public final class TypedValue implements Serializable
{
    private final Type type;
    private final Object value;
    private transient ValueHolder<Integer> hashcode;
    
    public TypedValue(final Type type, final Object value) {
        this.type = type;
        this.value = value;
        this.hashcode = hashCode(type, value);
    }
    
    public Object getValue() {
        return this.value;
    }
    
    public Type getType() {
        return this.type;
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return (this.value == null) ? "null" : this.value.toString();
    }
    
    @Pure
    @Override
    public int hashCode() {
        return this.hashcode.getValue();
    }
    
    @EnsuresNonNullIf(expression = { "#1" }, result = true)
    @Pure
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final TypedValue that = (TypedValue)other;
        return this.type.getReturnedClass() == that.type.getReturnedClass() && this.type.isEqual(that.value, this.value);
    }
    
    private void readObject(final ObjectInputStream ois) throws ClassNotFoundException, IOException {
        ois.defaultReadObject();
        this.hashcode = hashCode(this.type, this.value);
    }
    
    private static ValueHolder hashCode(final Type type, final Object value) {
        return new ValueHolder(() -> (value == null) ? 0 : type.getHashCode(value));
    }
}
