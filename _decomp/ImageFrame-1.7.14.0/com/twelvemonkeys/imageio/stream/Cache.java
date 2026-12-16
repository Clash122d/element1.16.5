// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.nio.channels.SeekableByteChannel;

interface Cache extends SeekableByteChannel
{
    void flushBefore(final long p0);
}
