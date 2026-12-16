// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

public interface WriteSession$FlushHandler
{
    int flush(final WriteSession p0, final byte[] p1, final int p2, final int p3);
    
    int flush(final WriteSession p0, final byte[] p1, final int p2, final int p3, final byte[] p4, final int p5, final int p6);
    
    int flush(final WriteSession p0, final LinkedBuffer p1, final byte[] p2, final int p3, final int p4);
}
