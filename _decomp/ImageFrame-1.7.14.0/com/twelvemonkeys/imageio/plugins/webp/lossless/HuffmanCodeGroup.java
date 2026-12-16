// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.lossless;

import java.io.IOException;
import com.twelvemonkeys.imageio.plugins.webp.LSBBitReader;

final class HuffmanCodeGroup
{
    public final HuffmanTable mainCode;
    public final HuffmanTable redCode;
    public final HuffmanTable blueCode;
    public final HuffmanTable alphaCode;
    public final HuffmanTable distanceCode;
    
    public HuffmanCodeGroup(final LSBBitReader lsbBitReader, final int n) throws IOException {
        this.mainCode = new HuffmanTable(lsbBitReader, 280 + ((n > 0) ? (1 << n) : 0));
        this.redCode = new HuffmanTable(lsbBitReader, 256);
        this.blueCode = new HuffmanTable(lsbBitReader, 256);
        this.alphaCode = new HuffmanTable(lsbBitReader, 256);
        this.distanceCode = new HuffmanTable(lsbBitReader, 40);
    }
}
