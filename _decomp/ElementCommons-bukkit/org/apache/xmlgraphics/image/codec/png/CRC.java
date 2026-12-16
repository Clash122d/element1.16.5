// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.png;

final class CRC
{
    private static int[] crcTable;
    
    private CRC() {
    }
    
    public static int updateCRC(final int crc, final byte[] data, final int off, final int len) {
        int c = crc;
        for (int n = 0; n < len; ++n) {
            c = (CRC.crcTable[(c ^ data[off + n]) & 0xFF] ^ c >>> 8);
        }
        return c;
    }
    
    static {
        CRC.crcTable = new int[256];
        for (int n = 0; n < 256; ++n) {
            int c = n;
            for (int k = 0; k < 8; ++k) {
                if ((c & 0x1) == 0x1) {
                    c = (0xEDB88320 ^ c >>> 1);
                }
                else {
                    c >>>= 1;
                }
                CRC.crcTable[n] = c;
            }
        }
    }
}
