// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io.enc;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.io.OutputStream;

public interface Encoder
{
    void encode(final OutputStream p0, final ByteBuffer p1) throws IOException;
}
