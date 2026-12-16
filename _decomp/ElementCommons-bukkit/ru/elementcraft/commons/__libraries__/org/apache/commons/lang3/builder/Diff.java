// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.builder;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ObjectUtils;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.reflect.TypeUtils;
import java.util.Objects;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.tuple.Pair;

public abstract class Diff<T> extends Pair<T, T>
{
    private static final long serialVersionUID = 1L;
    private final Type type;
    private final String fieldName;
    
    protected Diff(final String fieldName) {
        this.fieldName = Objects.requireNonNull(fieldName);
        this.type = ObjectUtils.defaultIfNull(TypeUtils.getTypeArguments(this.getClass(), Diff.class).get(Diff.class.getTypeParameters()[0]), Object.class);
    }
    
    Diff(final String fieldName, final Type type) {
        this.fieldName = Objects.requireNonNull(fieldName);
        this.type = Objects.requireNonNull(type);
    }
    
    public final String getFieldName() {
        return this.fieldName;
    }
    
    @Deprecated
    public final Type getType() {
        return this.type;
    }
    
    @Override
    public final T setValue(final T value) {
        throw new UnsupportedOperationException("Cannot alter Diff object.");
    }
    
    @Override
    public final String toString() {
        return String.format("[%s: %s, %s]", this.fieldName, this.getLeft(), this.getRight());
    }
}
