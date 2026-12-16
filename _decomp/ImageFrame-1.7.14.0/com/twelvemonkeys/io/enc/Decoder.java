// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io.enc;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.io.InputStream;

public interface Decoder
{
    int decode(final InputStream p0, final ByteBuffer p1) throws IOException;
}
