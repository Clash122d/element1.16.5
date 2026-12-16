// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.binder;

public interface ConstantBindingBuilder
{
    void to(final String value);
    
    void to(final int value);
    
    void to(final long value);
    
    void to(final boolean value);
    
    void to(final double value);
    
    void to(final float value);
    
    void to(final short value);
    
    void to(final char value);
    
    void to(final byte value);
    
    void to(final Class<?> value);
    
     <E extends Enum<E>> void to(final E value);
}
