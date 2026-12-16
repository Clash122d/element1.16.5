// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.lossless;

import javax.imageio.IIOException;
import java.io.IOException;
import java.util.Arrays;
import java.util.ArrayList;
import com.twelvemonkeys.imageio.plugins.webp.LSBBitReader;
import java.util.List;

final class HuffmanTable
{
    private static final int LEVEL1_BITS = 8;
    private static final int[] L_CODE_ORDER;
    private final int[] level1;
    private final List<int[]> level2;
    
    public HuffmanTable(final LSBBitReader lsbBitReader, final int n) throws IOException {
        this.level1 = new int[256];
        this.level2 = new ArrayList<int[]>();
        if (lsbBitReader.readBit() == 1) {
            final int n2 = lsbBitReader.readBit() + 1;
            final short val = (short)lsbBitReader.readBits((lsbBitReader.readBit() == 1) ? 8 : 1);
            if (n2 == 2) {
                final short n3 = (short)lsbBitReader.readBits(8);
                for (int i = 0; i < 256; i += 2) {
                    this.level1[i] = (0x10000 | val);
                    this.level1[i + 1] = (0x10000 | n3);
                }
            }
            else {
                Arrays.fill(this.level1, val);
            }
        }
        else {
            final int n4 = (int)(lsbBitReader.readBits(4) + 4L);
            final short[] array = new short[HuffmanTable.L_CODE_ORDER.length];
            int n5 = 0;
            for (int j = 0; j < n4; ++j) {
                if ((array[HuffmanTable.L_CODE_ORDER[j]] = (short)lsbBitReader.readBits(3)) > 0) {
                    ++n5;
                }
            }
            this.buildFromLengths(readCodeLengths(lsbBitReader, array, n, n5));
        }
    }
    
    private HuffmanTable(final short[] array, final int n) {
        this.level1 = new int[256];
        this.level2 = new ArrayList<int[]>();
        this.buildFromLengths(array, n);
    }
    
    private void buildFromLengths(final short[] array) {
        int n = 0;
        for (int length = array.length, i = 0; i < length; ++i) {
            if (array[i] != 0) {
                ++n;
            }
        }
        this.buildFromLengths(array, n);
    }
    
    private void buildFromLengths(final short[] array, final int n) {
        final int[] a = new int[n];
        int n2 = 0;
        for (int i = 0; i < array.length; ++i) {
            if (array[i] != 0) {
                a[n2++] = (array[i] << 16 | i);
            }
        }
        if (n == 1) {
            Arrays.fill(this.level1, a[0] & 0xFFFF);
        }
        Arrays.sort(a);
        int nextCode = 0;
        int n3 = -1;
        int[] array2 = null;
        for (int j = 0; j < a.length; ++j) {
            final int n4 = a[j];
            final int n5 = n4 >>> 16;
            if (n5 <= 8) {
                for (int k = nextCode; k < this.level1.length; k += 1 << n5) {
                    this.level1[k] = n4;
                }
            }
            else {
                if ((nextCode & 0xFF) != n3) {
                    int n6 = n5;
                    for (int n7 = j, n8 = 1 << n5 - 8; n7 < a.length && n8 > 0; ++n7, --n8) {
                        while (a[n7] >>> 16 != n6) {
                            ++n6;
                            n8 <<= 1;
                        }
                    }
                    final int n9 = n6 - 8;
                    array2 = new int[1 << n9];
                    n3 = (nextCode & 0xFF);
                    this.level2.add(array2);
                    this.level1[n3] = (8 + n9 << 16 | this.level2.size() - 1);
                }
                for (int l = nextCode >>> 8; l < array2.length; l += 1 << n5 - 8) {
                    array2[l] = (n5 - 8 << 16 | (n4 & 0xFFFF));
                }
            }
            nextCode = this.nextCode(nextCode, n5);
        }
    }
    
    private int nextCode(final int n, final int n2) {
        final int highestOneBit = Integer.highestOneBit(~n & (1 << n2) - 1);
        return (n & highestOneBit - 1) | highestOneBit;
    }
    
    private static short[] readCodeLengths(final LSBBitReader lsbBitReader, final short[] array, final int i, final int n) throws IOException {
        final HuffmanTable huffmanTable = new HuffmanTable(array, n);
        int n2;
        if (lsbBitReader.readBit() == 1) {
            n2 = (int)(2L + lsbBitReader.readBits((int)(2L + 2L * lsbBitReader.readBits(3))));
        }
        else {
            n2 = i;
        }
        final short[] a = new short[i];
        short n3 = 8;
        for (int n4 = 0; n4 < i && n2 > 0; ++n4, --n2) {
            final short symbol = huffmanTable.readSymbol(lsbBitReader);
            if (symbol < 16) {
                if ((a[n4] = symbol) != 0) {
                    n3 = symbol;
                }
            }
            else {
                short val = 0;
                int n5 = 0;
                int n6 = 0;
                switch (symbol) {
                    case 16: {
                        val = n3;
                        n5 = 2;
                        n6 = 3;
                        break;
                    }
                    case 17: {
                        n5 = 3;
                        n6 = 3;
                        break;
                    }
                    case 18: {
                        n5 = 7;
                        n6 = 11;
                        break;
                    }
                    default: {
                        throw new IIOException("Huffman: Unreachable: Decoded Code Length > 18.");
                    }
                }
                final int j = (int)(lsbBitReader.readBits(n5) + n6);
                if (n4 + j > i) {
                    throw new IIOException(String.format("Huffman: Code length repeat count overflows alphabet: Start index: %d, count: %d, alphabet size: %d", n4, j, i));
                }
                Arrays.fill(a, n4, n4 + j, val);
                n4 += j - 1;
            }
        }
        return a;
    }
    
    public short readSymbol(final LSBBitReader lsbBitReader) throws IOException {
        int n = this.level1[(int)lsbBitReader.peekBits(8)];
        int n2 = n >>> 16;
        if (n2 > 8) {
            lsbBitReader.readBits(8);
            n = this.level2.get(n & 0xFFFF)[(int)lsbBitReader.peekBits(n2 - 8)];
            n2 = n >>> 16;
        }
        lsbBitReader.readBits(n2);
        return (short)(n & 0xFFFF);
    }
    
    static {
        L_CODE_ORDER = new int[] { 17, 18, 0, 1, 2, 3, 4, 5, 16, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15 };
    }
}
