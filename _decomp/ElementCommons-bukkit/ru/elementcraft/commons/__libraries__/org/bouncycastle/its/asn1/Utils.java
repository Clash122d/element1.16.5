// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;

class Utils
{
    static byte[] octetStringFixed(final byte[] array, final int n) {
        if (array.length != n) {
            throw new IllegalArgumentException("octet string out of range");
        }
        return array;
    }
    
    static byte[] octetStringFixed(final byte[] array) {
        if (array.length < 1 || array.length > 32) {
            throw new IllegalArgumentException("octet string out of range");
        }
        return Arrays.clone(array);
    }
}
