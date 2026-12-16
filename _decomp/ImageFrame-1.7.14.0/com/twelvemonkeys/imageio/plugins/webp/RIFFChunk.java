// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp;

abstract class RIFFChunk
{
    final int fourCC;
    final long length;
    final long offset;
    
    RIFFChunk(final int fourCC, final long length, final long offset) {
        this.fourCC = fourCC;
        this.length = length;
        this.offset = offset;
    }
    
    @Override
    public String toString() {
        return WebPImageReader.fourCC(this.fourCC).replace(' ', '_') + "Chunk@" + this.offset + "|" + this.length;
    }
}
