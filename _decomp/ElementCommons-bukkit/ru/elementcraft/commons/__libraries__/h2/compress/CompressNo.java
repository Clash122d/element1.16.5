// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.compress;

public class CompressNo implements Compressor
{
    @Override
    public int getAlgorithm() {
        return 0;
    }
    
    @Override
    public void setOptions(final String s) {
    }
    
    @Override
    public int compress(final byte[] array, final int n, final int n2, final byte[] array2, final int n3) {
        System.arraycopy(array, n, array2, n3, n2);
        return n3 + n2;
    }
    
    @Override
    public void expand(final byte[] array, final int n, final int n2, final byte[] array2, final int n3, final int n4) {
        System.arraycopy(array, n, array2, n3, n4);
    }
}
