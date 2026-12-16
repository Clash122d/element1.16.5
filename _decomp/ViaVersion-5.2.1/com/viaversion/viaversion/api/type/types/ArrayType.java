// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types;

import java.util.List;
import java.util.ArrayList;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import java.lang.reflect.Array;
import com.viaversion.viaversion.api.type.Type;

public class ArrayType<T> extends Type<T[]>
{
    private final Type<T> elementType;
    private final int maxLength;
    
    public ArrayType(final Type<T> type) {
        this(type, -1);
    }
    
    public ArrayType(final Type<T> type, final int maxLength) {
        super(type.getTypeName() + " Array", (Class)getArrayClass(type.getOutputClass()));
        this.elementType = type;
        this.maxLength = maxLength;
    }
    
    public static Class<?> getArrayClass(final Class<?> componentType) {
        return Array.newInstance(componentType, 0).getClass();
    }
    
    @Override
    public T[] read(final ByteBuf buffer) {
        final int amount = Types.VAR_INT.readPrimitive(buffer);
        if (this.maxLength != -1 && amount > this.maxLength) {
            throw new IllegalArgumentException("Array length " + amount + " is longer than maximum " + this.maxLength);
        }
        return (amount < 32767) ? this.readArray(buffer, amount) : this.readList(buffer, amount);
    }
    
    private T[] readArray(final ByteBuf buffer, final int length) {
        final T[] array = this.createArray(length);
        for (int i = 0; i < length; ++i) {
            array[i] = this.elementType.read(buffer);
        }
        return array;
    }
    
    private T[] readList(final ByteBuf buffer, final int length) {
        final List<T> list = new ArrayList<T>();
        for (int i = 0; i < length; ++i) {
            list.add(this.elementType.read(buffer));
        }
        return list.toArray(this.createArray(0));
    }
    
    private T[] createArray(final int length) {
        return (T[])Array.newInstance(this.elementType.getOutputClass(), length);
    }
    
    @Override
    public void write(final ByteBuf buffer, final T[] object) {
        if (this.maxLength != -1 && object.length > this.maxLength) {
            throw new IllegalArgumentException("Array length " + object.length + " is longer than maximum " + this.maxLength);
        }
        Types.VAR_INT.writePrimitive(buffer, object.length);
        for (final T o : object) {
            this.elementType.write(buffer, o);
        }
    }
}
