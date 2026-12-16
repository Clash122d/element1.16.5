// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp;

final class VP8xChunk extends RIFFChunk
{
    int width;
    int height;
    boolean isLossless;
    boolean containsICCP;
    boolean containsALPH;
    boolean containsEXIF;
    boolean containsXMP_;
    boolean containsANIM;
    
    VP8xChunk(final int n, final long n2, final long n3) {
        super(n, n2, n3);
    }
    
    @Override
    public String toString() {
        return super.toString() + "[width=" + this.width + ", height=" + this.height + ", lossless=" + (this.isLossless ? "RGB" : "") + (this.containsALPH ? "A" : (this.isLossless ? "" : "false")) + ", flags=" + (this.containsICCP ? "I" : "") + (this.containsALPH ? "L" : "") + (this.containsEXIF ? "E" : "") + (this.containsXMP_ ? "X" : "") + (this.containsANIM ? "A" : "") + ']';
    }
}
