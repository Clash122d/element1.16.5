// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.util;

import java.nio.charset.StandardCharsets;

public final class HexBin
{
    private static final int BASELENGTH = 255;
    private static final int LOOKUPLENGTH = 16;
    private static final byte[] hexNumberTable;
    private static final byte[] lookUpHexAlphabet;
    
    static boolean isHex(final byte octect) {
        return HexBin.hexNumberTable[octect] != -1;
    }
    
    public static String bytesToString(final byte[] binaryData) {
        if (binaryData == null) {
            return null;
        }
        return new String(encode(binaryData), StandardCharsets.ISO_8859_1);
    }
    
    public static byte[] stringToBytes(final String hexEncoded) {
        return decode(hexEncoded.getBytes(StandardCharsets.ISO_8859_1));
    }
    
    public static byte[] encode(final byte[] binaryData) {
        if (binaryData == null) {
            return null;
        }
        final int lengthData = binaryData.length;
        final int lengthEncode = lengthData * 2;
        final byte[] encodedData = new byte[lengthEncode];
        for (int i = 0; i < lengthData; ++i) {
            encodedData[i * 2] = HexBin.lookUpHexAlphabet[binaryData[i] >> 4 & 0xF];
            encodedData[i * 2 + 1] = HexBin.lookUpHexAlphabet[binaryData[i] & 0xF];
        }
        return encodedData;
    }
    
    public static byte[] decode(final byte[] binaryData) {
        if (binaryData == null) {
            return null;
        }
        final int lengthData = binaryData.length;
        if (lengthData % 2 != 0) {
            return null;
        }
        final int lengthDecode = lengthData / 2;
        final byte[] decodedData = new byte[lengthDecode];
        for (int i = 0; i < lengthDecode; ++i) {
            if (!isHex(binaryData[i * 2]) || !isHex(binaryData[i * 2 + 1])) {
                return null;
            }
            decodedData[i] = (byte)(HexBin.hexNumberTable[binaryData[i * 2]] << 4 | HexBin.hexNumberTable[binaryData[i * 2 + 1]]);
        }
        return decodedData;
    }
    
    public static String decode(final String binaryData) {
        if (binaryData == null) {
            return null;
        }
        final byte[] decoded = decode(binaryData.getBytes(StandardCharsets.ISO_8859_1));
        return (decoded == null) ? null : new String(decoded, StandardCharsets.UTF_8);
    }
    
    public static String encode(final String binaryData) {
        if (binaryData == null) {
            return null;
        }
        final byte[] encoded = encode(binaryData.getBytes(StandardCharsets.UTF_8));
        return (encoded == null) ? null : new String(encoded, StandardCharsets.ISO_8859_1);
    }
    
    static {
        hexNumberTable = new byte[255];
        lookUpHexAlphabet = new byte[16];
        for (int i = 0; i < 255; ++i) {
            HexBin.hexNumberTable[i] = -1;
        }
        for (int i = 57; i >= 48; --i) {
            HexBin.hexNumberTable[i] = (byte)(i - 48);
        }
        for (int i = 70; i >= 65; --i) {
            HexBin.hexNumberTable[i] = (byte)(i - 65 + 10);
        }
        for (int i = 102; i >= 97; --i) {
            HexBin.hexNumberTable[i] = (byte)(i - 97 + 10);
        }
        for (int i = 0; i < 10; ++i) {
            HexBin.lookUpHexAlphabet[i] = (byte)(48 + i);
        }
        for (int i = 10; i <= 15; ++i) {
            HexBin.lookUpHexAlphabet[i] = (byte)(65 + i - 10);
        }
    }
}
