// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.lossless;

import java.awt.image.Raster;

final class HuffmanInfo
{
    public final Raster huffmanMetaCodes;
    public final int metaCodeBits;
    public final HuffmanCodeGroup[] huffmanGroups;
    
    public HuffmanInfo(final Raster huffmanMetaCodes, final int metaCodeBits, final HuffmanCodeGroup[] huffmanGroups) {
        this.huffmanMetaCodes = huffmanMetaCodes;
        this.metaCodeBits = metaCodeBits;
        this.huffmanGroups = huffmanGroups;
    }
}
