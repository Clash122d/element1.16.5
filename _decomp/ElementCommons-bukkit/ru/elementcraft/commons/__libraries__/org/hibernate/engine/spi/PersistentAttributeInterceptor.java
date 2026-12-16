// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.util.Collections;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;

@Incubating
public interface PersistentAttributeInterceptor extends LazyPropertyInitializer.InterceptorImplementor
{
    boolean readBoolean(final Object p0, final String p1, final boolean p2);
    
    boolean writeBoolean(final Object p0, final String p1, final boolean p2, final boolean p3);
    
    byte readByte(final Object p0, final String p1, final byte p2);
    
    byte writeByte(final Object p0, final String p1, final byte p2, final byte p3);
    
    char readChar(final Object p0, final String p1, final char p2);
    
    char writeChar(final Object p0, final String p1, final char p2, final char p3);
    
    short readShort(final Object p0, final String p1, final short p2);
    
    short writeShort(final Object p0, final String p1, final short p2, final short p3);
    
    int readInt(final Object p0, final String p1, final int p2);
    
    int writeInt(final Object p0, final String p1, final int p2, final int p3);
    
    float readFloat(final Object p0, final String p1, final float p2);
    
    float writeFloat(final Object p0, final String p1, final float p2, final float p3);
    
    double readDouble(final Object p0, final String p1, final double p2);
    
    double writeDouble(final Object p0, final String p1, final double p2, final double p3);
    
    long readLong(final Object p0, final String p1, final long p2);
    
    long writeLong(final Object p0, final String p1, final long p2, final long p3);
    
    Object readObject(final Object p0, final String p1, final Object p2);
    
    Object writeObject(final Object p0, final String p1, final Object p2, final Object p3);
    
    @Deprecated
    default Set<String> getInitializedLazyAttributeNames() {
        return Collections.emptySet();
    }
    
    @Deprecated
    default void attributeInitialized(final String name) {
    }
    
    @Deprecated
    default boolean isAttributeLoaded(final String fieldName) {
        return false;
    }
}
