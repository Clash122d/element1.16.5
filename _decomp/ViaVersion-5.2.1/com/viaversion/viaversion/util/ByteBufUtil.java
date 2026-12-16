// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;

public final class ByteBufUtil
{
    public static ByteBuf copy(final ByteBufAllocator allocator, final ByteBuf from) {
        final int bytes = from.readableBytes();
        return allocator.buffer(bytes).writeBytes(from, bytes);
    }
}
