// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

class BitTricks
{
    static boolean isAsciiOnly(final byte[] chars, int off, final int len) {
        for (int longRounds = len >>> 3, i = 0; i < longRounds; ++i) {
            final long batch = (long)chars[off] << 56 | (long)chars[off + 1] << 48 | (long)chars[off + 2] << 40 | (long)chars[off + 3] << 32 | (long)(chars[off + 4] << 24) | (long)(chars[off + 5] << 16) | (long)(chars[off + 6] << 8) | (long)chars[off + 7];
            if ((batch & 0x8080808080808080L) != 0x0L) {
                return false;
            }
            off += 8;
        }
        final int byteRounds = len & 0x7;
        if (byteRounds > 0) {
            for (int j = 0; j < byteRounds; ++j) {
                if ((chars[off + j] & 0x80) != 0x0) {
                    return false;
                }
            }
        }
        return true;
    }
}
