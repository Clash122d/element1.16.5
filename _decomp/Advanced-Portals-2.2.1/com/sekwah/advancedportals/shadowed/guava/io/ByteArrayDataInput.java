// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.io;

import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.CanIgnoreReturnValue;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import com.sekwah.advancedportals.shadowed.guava.annotations.J2ktIncompatible;
import java.io.DataInput;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public interface ByteArrayDataInput extends DataInput
{
    void readFully(final byte[] b);
    
    void readFully(final byte[] b, final int off, final int len);
    
    int skipBytes(final int n);
    
    @CanIgnoreReturnValue
    boolean readBoolean();
    
    @CanIgnoreReturnValue
    byte readByte();
    
    @CanIgnoreReturnValue
    int readUnsignedByte();
    
    @CanIgnoreReturnValue
    short readShort();
    
    @CanIgnoreReturnValue
    int readUnsignedShort();
    
    @CanIgnoreReturnValue
    char readChar();
    
    @CanIgnoreReturnValue
    int readInt();
    
    @CanIgnoreReturnValue
    long readLong();
    
    @CanIgnoreReturnValue
    float readFloat();
    
    @CanIgnoreReturnValue
    double readDouble();
    
    @CheckForNull
    @CanIgnoreReturnValue
    String readLine();
    
    @CanIgnoreReturnValue
    String readUTF();
}
