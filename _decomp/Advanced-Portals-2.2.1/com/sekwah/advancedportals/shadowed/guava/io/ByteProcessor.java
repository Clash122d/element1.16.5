// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.io;

import com.sekwah.advancedportals.shadowed.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import com.sekwah.advancedportals.shadowed.guava.annotations.J2ktIncompatible;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.DoNotMock;

@DoNotMock("Implement it normally")
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public interface ByteProcessor<T>
{
    @CanIgnoreReturnValue
    boolean processBytes(final byte[] buf, final int off, final int len) throws IOException;
    
    @ParametricNullness
    T getResult();
}
