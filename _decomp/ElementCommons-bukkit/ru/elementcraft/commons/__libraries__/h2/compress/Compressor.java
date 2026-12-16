// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.compress;

public interface Compressor
{
    public static final int NO = 0;
    public static final int LZF = 1;
    public static final int DEFLATE = 2;
    
    int getAlgorithm();
    
    int compress(final byte[] p0, final int p1, final int p2, final byte[] p3, final int p4);
    
    void expand(final byte[] p0, final int p1, final int p2, final byte[] p3, final int p4, final int p5);
    
    void setOptions(final String p0);
}
