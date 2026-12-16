// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.tiff;

import org.apache.xmlgraphics.image.codec.util.PropertyUtil;

class TIFFFaxDecoder
{
    private int bitPointer;
    private int bytePointer;
    private byte[] data;
    private int w;
    private int fillOrder;
    private int changingElemSize;
    private int[] prevChangingElems;
    private int[] currChangingElems;
    private int lastChangingElement;
    private int compression;
    private int fillBits;
    private int oneD;
    static int[] table1;
    static int[] table2;
    static byte[] flipTable;
    static short[] white;
    static short[] additionalMakeup;
    static short[] initBlack;
    static short[] twoBitBlack;
    static short[] black;
    static byte[] twoDCodes;
    
    public TIFFFaxDecoder(final int fillOrder, final int w, final int h) {
        this.compression = 2;
        this.fillOrder = fillOrder;
        this.w = w;
        this.bitPointer = 0;
        this.bytePointer = 0;
        this.prevChangingElems = new int[w];
        this.currChangingElems = new int[w];
    }
    
    public void decode1D(final byte[] buffer, final byte[] compData, final int startX, final int height) {
        this.data = compData;
        int lineOffset = 0;
        final int scanlineStride = (this.w + 7) / 8;
        this.bitPointer = 0;
        this.bytePointer = 0;
        for (int i = 0; i < height; ++i) {
            this.decodeNextScanline(buffer, lineOffset, startX);
            lineOffset += scanlineStride;
        }
    }
    
    public void decodeNextScanline(final byte[] buffer, final int lineOffset, int bitOffset) {
        int bits = 0;
        int code = 0;
        int isT = 0;
        boolean isWhite = true;
        this.changingElemSize = 0;
        while (bitOffset < this.w) {
            while (isWhite) {
                int current = this.nextNBits(10);
                int entry = TIFFFaxDecoder.white[current];
                isT = (entry & 0x1);
                bits = (entry >>> 1 & 0xF);
                if (bits == 12) {
                    final int twoBits = this.nextLesserThan8Bits(2);
                    current = ((current << 2 & 0xC) | twoBits);
                    entry = TIFFFaxDecoder.additionalMakeup[current];
                    bits = (entry >>> 1 & 0x7);
                    code = (entry >>> 4 & 0xFFF);
                    bitOffset += code;
                    this.updatePointer(4 - bits);
                }
                else {
                    if (bits == 0) {
                        throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder0"));
                    }
                    if (bits == 15) {
                        throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder1"));
                    }
                    code = (entry >>> 5 & 0x7FF);
                    bitOffset += code;
                    this.updatePointer(10 - bits);
                    if (isT != 0) {
                        continue;
                    }
                    isWhite = false;
                    this.currChangingElems[this.changingElemSize++] = bitOffset;
                }
            }
            if (bitOffset == this.w) {
                if (this.compression == 2) {
                    this.advancePointer();
                    break;
                }
                break;
            }
            else {
                while (!isWhite) {
                    int current = this.nextLesserThan8Bits(4);
                    int entry = TIFFFaxDecoder.initBlack[current];
                    isT = (entry & 0x1);
                    bits = (entry >>> 1 & 0xF);
                    code = (entry >>> 5 & 0x7FF);
                    if (code == 100) {
                        current = this.nextNBits(9);
                        entry = TIFFFaxDecoder.black[current];
                        isT = (entry & 0x1);
                        bits = (entry >>> 1 & 0xF);
                        code = (entry >>> 5 & 0x7FF);
                        if (bits == 12) {
                            this.updatePointer(5);
                            current = this.nextLesserThan8Bits(4);
                            entry = TIFFFaxDecoder.additionalMakeup[current];
                            bits = (entry >>> 1 & 0x7);
                            code = (entry >>> 4 & 0xFFF);
                            this.setToBlack(buffer, lineOffset, bitOffset, code);
                            bitOffset += code;
                            this.updatePointer(4 - bits);
                        }
                        else {
                            if (bits == 15) {
                                throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder2"));
                            }
                            this.setToBlack(buffer, lineOffset, bitOffset, code);
                            bitOffset += code;
                            this.updatePointer(9 - bits);
                            if (isT != 0) {
                                continue;
                            }
                            isWhite = true;
                            this.currChangingElems[this.changingElemSize++] = bitOffset;
                        }
                    }
                    else if (code == 200) {
                        current = this.nextLesserThan8Bits(2);
                        entry = TIFFFaxDecoder.twoBitBlack[current];
                        code = (entry >>> 5 & 0x7FF);
                        bits = (entry >>> 1 & 0xF);
                        this.setToBlack(buffer, lineOffset, bitOffset, code);
                        bitOffset += code;
                        this.updatePointer(2 - bits);
                        isWhite = true;
                        this.currChangingElems[this.changingElemSize++] = bitOffset;
                    }
                    else {
                        this.setToBlack(buffer, lineOffset, bitOffset, code);
                        bitOffset += code;
                        this.updatePointer(4 - bits);
                        isWhite = true;
                        this.currChangingElems[this.changingElemSize++] = bitOffset;
                    }
                }
                if (bitOffset != this.w) {
                    continue;
                }
                if (this.compression == 2) {
                    this.advancePointer();
                    break;
                }
                break;
            }
        }
        this.currChangingElems[this.changingElemSize++] = bitOffset;
    }
    
    public void decode2D(final byte[] buffer, final byte[] compData, final int startX, final int height, final long tiffT4Options) {
        this.data = compData;
        this.compression = 3;
        this.bitPointer = 0;
        this.bytePointer = 0;
        final int scanlineStride = (this.w + 7) / 8;
        final int[] b = new int[2];
        int currIndex = 0;
        this.oneD = (int)(tiffT4Options & 0x1L);
        this.fillBits = (int)((tiffT4Options & 0x4L) >> 2);
        if (this.readEOL() != 1) {
            throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder3"));
        }
        int lineOffset = 0;
        this.decodeNextScanline(buffer, lineOffset, startX);
        lineOffset += scanlineStride;
        for (int lines = 1; lines < height; ++lines) {
            if (this.readEOL() == 0) {
                final int[] temp = this.prevChangingElems;
                this.prevChangingElems = this.currChangingElems;
                this.currChangingElems = temp;
                currIndex = 0;
                int a0 = -1;
                boolean isWhite = true;
                int bitOffset = startX;
                this.lastChangingElement = 0;
                while (bitOffset < this.w) {
                    this.getNextChangingElement(a0, isWhite, b);
                    final int b2 = b[0];
                    final int b3 = b[1];
                    int entry = this.nextLesserThan8Bits(7);
                    entry = (TIFFFaxDecoder.twoDCodes[entry] & 0xFF);
                    final int code = (entry & 0x78) >>> 3;
                    final int bits = entry & 0x7;
                    if (code == 0) {
                        if (!isWhite) {
                            this.setToBlack(buffer, lineOffset, bitOffset, b3 - bitOffset);
                        }
                        a0 = (bitOffset = b3);
                        this.updatePointer(7 - bits);
                    }
                    else if (code == 1) {
                        this.updatePointer(7 - bits);
                        if (isWhite) {
                            int number = this.decodeWhiteCodeWord();
                            bitOffset += number;
                            this.currChangingElems[currIndex++] = bitOffset;
                            number = this.decodeBlackCodeWord();
                            this.setToBlack(buffer, lineOffset, bitOffset, number);
                            bitOffset += number;
                            this.currChangingElems[currIndex++] = bitOffset;
                        }
                        else {
                            int number = this.decodeBlackCodeWord();
                            this.setToBlack(buffer, lineOffset, bitOffset, number);
                            bitOffset += number;
                            this.currChangingElems[currIndex++] = bitOffset;
                            number = this.decodeWhiteCodeWord();
                            bitOffset += number;
                            this.currChangingElems[currIndex++] = bitOffset;
                        }
                        a0 = bitOffset;
                    }
                    else {
                        if (code > 8) {
                            throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder4"));
                        }
                        final int a2 = b2 + (code - 5);
                        this.currChangingElems[currIndex++] = a2;
                        if (!isWhite) {
                            this.setToBlack(buffer, lineOffset, bitOffset, a2 - bitOffset);
                        }
                        a0 = (bitOffset = a2);
                        isWhite = !isWhite;
                        this.updatePointer(7 - bits);
                    }
                }
                this.currChangingElems[currIndex++] = bitOffset;
                this.changingElemSize = currIndex;
            }
            else {
                this.decodeNextScanline(buffer, lineOffset, startX);
            }
            lineOffset += scanlineStride;
        }
    }
    
    public synchronized void decodeT6(final byte[] buffer, final byte[] compData, final int startX, final int height, final long tiffT6Options) {
        this.data = compData;
        this.compression = 4;
        this.bitPointer = 0;
        this.bytePointer = 0;
        final int scanlineStride = (this.w + 7) / 8;
        final int[] b = new int[2];
        int[] cce = this.currChangingElems;
        this.changingElemSize = 0;
        cce[this.changingElemSize++] = this.w;
        cce[this.changingElemSize++] = this.w;
        int lineOffset = 0;
        for (int lines = 0; lines < height; ++lines) {
            int a0 = -1;
            boolean isWhite = true;
            final int[] temp = this.prevChangingElems;
            this.prevChangingElems = this.currChangingElems;
            final int[] currChangingElems = temp;
            this.currChangingElems = currChangingElems;
            cce = currChangingElems;
            int currIndex = 0;
            int bitOffset = startX;
            this.lastChangingElement = 0;
            while (bitOffset < this.w) {
                this.getNextChangingElement(a0, isWhite, b);
                final int b2 = b[0];
                final int b3 = b[1];
                int entry = this.nextLesserThan8Bits(7);
                entry = (TIFFFaxDecoder.twoDCodes[entry] & 0xFF);
                final int code = (entry & 0x78) >>> 3;
                final int bits = entry & 0x7;
                if (code == 0) {
                    if (!isWhite) {
                        this.setToBlack(buffer, lineOffset, bitOffset, b3 - bitOffset);
                    }
                    a0 = (bitOffset = b3);
                    this.updatePointer(7 - bits);
                }
                else if (code == 1) {
                    this.updatePointer(7 - bits);
                    if (isWhite) {
                        int number = this.decodeWhiteCodeWord();
                        bitOffset += number;
                        cce[currIndex++] = bitOffset;
                        number = this.decodeBlackCodeWord();
                        this.setToBlack(buffer, lineOffset, bitOffset, number);
                        bitOffset += number;
                        cce[currIndex++] = bitOffset;
                    }
                    else {
                        int number = this.decodeBlackCodeWord();
                        this.setToBlack(buffer, lineOffset, bitOffset, number);
                        bitOffset += number;
                        cce[currIndex++] = bitOffset;
                        number = this.decodeWhiteCodeWord();
                        bitOffset += number;
                        cce[currIndex++] = bitOffset;
                    }
                    a0 = bitOffset;
                }
                else if (code <= 8) {
                    final int a2 = b2 + (code - 5);
                    cce[currIndex++] = a2;
                    if (!isWhite) {
                        this.setToBlack(buffer, lineOffset, bitOffset, a2 - bitOffset);
                    }
                    a0 = (bitOffset = a2);
                    isWhite = !isWhite;
                    this.updatePointer(7 - bits);
                }
                else {
                    if (code != 11) {
                        throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder5"));
                    }
                    if (this.nextLesserThan8Bits(3) != 7) {
                        throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder5"));
                    }
                    int zeros = 0;
                    boolean exit = false;
                    while (!exit) {
                        while (this.nextLesserThan8Bits(1) != 1) {
                            ++zeros;
                        }
                        if (zeros > 5) {
                            zeros -= 6;
                            if (!isWhite && zeros > 0) {
                                cce[currIndex++] = bitOffset;
                            }
                            bitOffset += zeros;
                            if (zeros > 0) {
                                isWhite = true;
                            }
                            if (this.nextLesserThan8Bits(1) == 0) {
                                if (!isWhite) {
                                    cce[currIndex++] = bitOffset;
                                }
                                isWhite = true;
                            }
                            else {
                                if (isWhite) {
                                    cce[currIndex++] = bitOffset;
                                }
                                isWhite = false;
                            }
                            exit = true;
                        }
                        if (zeros == 5) {
                            if (!isWhite) {
                                cce[currIndex++] = bitOffset;
                            }
                            bitOffset += zeros;
                            isWhite = true;
                        }
                        else {
                            bitOffset += zeros;
                            this.setToBlack(buffer, lineOffset, cce[currIndex++] = bitOffset, 1);
                            ++bitOffset;
                            isWhite = false;
                        }
                    }
                }
            }
            cce[currIndex++] = bitOffset;
            this.changingElemSize = currIndex;
            lineOffset += scanlineStride;
        }
    }
    
    private void setToBlack(final byte[] buffer, final int lineOffset, final int bitOffset, final int numBits) {
        int bitNum = 8 * lineOffset + bitOffset;
        final int lastBit = bitNum + numBits;
        int byteNum = bitNum >> 3;
        final int shift = bitNum & 0x7;
        if (shift > 0) {
            int maskVal = 1 << 7 - shift;
            byte val = buffer[byteNum];
            while (maskVal > 0 && bitNum < lastBit) {
                val |= (byte)maskVal;
                maskVal >>= 1;
                ++bitNum;
            }
            buffer[byteNum] = val;
        }
        byteNum = bitNum >> 3;
        while (bitNum < lastBit - 7) {
            buffer[byteNum++] = -1;
            bitNum += 8;
        }
        while (bitNum < lastBit) {
            final int n;
            byteNum = (n = bitNum >> 3);
            buffer[n] |= (byte)(1 << 7 - (bitNum & 0x7));
            ++bitNum;
        }
    }
    
    private int decodeWhiteCodeWord() {
        int code = -1;
        int runLength = 0;
        boolean isWhite = true;
        while (isWhite) {
            int current = this.nextNBits(10);
            int entry = TIFFFaxDecoder.white[current];
            final int isT = entry & 0x1;
            int bits = entry >>> 1 & 0xF;
            if (bits == 12) {
                final int twoBits = this.nextLesserThan8Bits(2);
                current = ((current << 2 & 0xC) | twoBits);
                entry = TIFFFaxDecoder.additionalMakeup[current];
                bits = (entry >>> 1 & 0x7);
                code = (entry >>> 4 & 0xFFF);
                runLength += code;
                this.updatePointer(4 - bits);
            }
            else {
                if (bits == 0) {
                    throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder0"));
                }
                if (bits == 15) {
                    throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder1"));
                }
                code = (entry >>> 5 & 0x7FF);
                runLength += code;
                this.updatePointer(10 - bits);
                if (isT != 0) {
                    continue;
                }
                isWhite = false;
            }
        }
        return runLength;
    }
    
    private int decodeBlackCodeWord() {
        int code = -1;
        int runLength = 0;
        boolean isWhite = false;
        while (!isWhite) {
            int current = this.nextLesserThan8Bits(4);
            int entry = TIFFFaxDecoder.initBlack[current];
            int bits = entry >>> 1 & 0xF;
            code = (entry >>> 5 & 0x7FF);
            if (code == 100) {
                current = this.nextNBits(9);
                entry = TIFFFaxDecoder.black[current];
                final int isT = entry & 0x1;
                bits = (entry >>> 1 & 0xF);
                code = (entry >>> 5 & 0x7FF);
                if (bits == 12) {
                    this.updatePointer(5);
                    current = this.nextLesserThan8Bits(4);
                    entry = TIFFFaxDecoder.additionalMakeup[current];
                    bits = (entry >>> 1 & 0x7);
                    code = (entry >>> 4 & 0xFFF);
                    runLength += code;
                    this.updatePointer(4 - bits);
                }
                else {
                    if (bits == 15) {
                        throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder2"));
                    }
                    runLength += code;
                    this.updatePointer(9 - bits);
                    if (isT != 0) {
                        continue;
                    }
                    isWhite = true;
                }
            }
            else if (code == 200) {
                current = this.nextLesserThan8Bits(2);
                entry = TIFFFaxDecoder.twoBitBlack[current];
                code = (entry >>> 5 & 0x7FF);
                runLength += code;
                bits = (entry >>> 1 & 0xF);
                this.updatePointer(2 - bits);
                isWhite = true;
            }
            else {
                runLength += code;
                this.updatePointer(4 - bits);
                isWhite = true;
            }
        }
        return runLength;
    }
    
    private int readEOL() {
        if (this.fillBits == 0) {
            if (this.nextNBits(12) != 1) {
                throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder6"));
            }
        }
        else if (this.fillBits == 1) {
            final int bitsLeft = 8 - this.bitPointer;
            if (this.nextNBits(bitsLeft) != 0) {
                throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder8"));
            }
            if (bitsLeft < 4 && this.nextNBits(8) != 0) {
                throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder8"));
            }
            int n;
            while ((n = this.nextNBits(8)) != 1) {
                if (n != 0) {
                    throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder8"));
                }
            }
        }
        if (this.oneD == 0) {
            return 1;
        }
        return this.nextLesserThan8Bits(1);
    }
    
    private void getNextChangingElement(final int a0, final boolean isWhite, final int[] ret) {
        final int[] pce = this.prevChangingElems;
        final int ces = this.changingElemSize;
        int start = (this.lastChangingElement > 0) ? (this.lastChangingElement - 1) : 0;
        if (isWhite) {
            start &= 0xFFFFFFFE;
        }
        else {
            start |= 0x1;
        }
        int i;
        for (i = start; i < ces; i += 2) {
            final int temp = pce[i];
            if (temp > a0) {
                this.lastChangingElement = i;
                ret[0] = temp;
                break;
            }
        }
        if (i + 1 < ces) {
            ret[1] = pce[i + 1];
        }
    }
    
    private int nextNBits(final int bitsToGet) {
        final int l = this.data.length - 1;
        final int bp = this.bytePointer;
        byte b;
        byte next;
        byte next2next;
        if (this.fillOrder == 1) {
            b = this.data[bp];
            if (bp == l) {
                next = 0;
                next2next = 0;
            }
            else if (bp + 1 == l) {
                next = this.data[bp + 1];
                next2next = 0;
            }
            else {
                next = this.data[bp + 1];
                next2next = this.data[bp + 2];
            }
        }
        else {
            if (this.fillOrder != 2) {
                throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder7"));
            }
            b = TIFFFaxDecoder.flipTable[this.data[bp] & 0xFF];
            if (bp == l) {
                next = 0;
                next2next = 0;
            }
            else if (bp + 1 == l) {
                next = TIFFFaxDecoder.flipTable[this.data[bp + 1] & 0xFF];
                next2next = 0;
            }
            else {
                next = TIFFFaxDecoder.flipTable[this.data[bp + 1] & 0xFF];
                next2next = TIFFFaxDecoder.flipTable[this.data[bp + 2] & 0xFF];
            }
        }
        final int bitsLeft = 8 - this.bitPointer;
        int bitsFromNextByte = bitsToGet - bitsLeft;
        int bitsFromNext2NextByte = 0;
        if (bitsFromNextByte > 8) {
            bitsFromNext2NextByte = bitsFromNextByte - 8;
            bitsFromNextByte = 8;
        }
        ++this.bytePointer;
        final int i1 = (b & TIFFFaxDecoder.table1[bitsLeft]) << bitsToGet - bitsLeft;
        int i2 = (next & TIFFFaxDecoder.table2[bitsFromNextByte]) >>> 8 - bitsFromNextByte;
        int i3 = 0;
        if (bitsFromNext2NextByte != 0) {
            i2 <<= bitsFromNext2NextByte;
            i3 = (next2next & TIFFFaxDecoder.table2[bitsFromNext2NextByte]) >>> 8 - bitsFromNext2NextByte;
            i2 |= i3;
            ++this.bytePointer;
            this.bitPointer = bitsFromNext2NextByte;
        }
        else if (bitsFromNextByte == 8) {
            this.bitPointer = 0;
            ++this.bytePointer;
        }
        else {
            this.bitPointer = bitsFromNextByte;
        }
        final int j = i1 | i2;
        return j;
    }
    
    private int nextLesserThan8Bits(final int bitsToGet) {
        final int l = this.data.length - 1;
        final int bp = this.bytePointer;
        byte b;
        byte next;
        if (this.fillOrder == 1) {
            b = this.data[bp];
            if (bp == l) {
                next = 0;
            }
            else {
                next = this.data[bp + 1];
            }
        }
        else {
            if (this.fillOrder != 2) {
                throw new RuntimeException(PropertyUtil.getString("TIFFFaxDecoder7"));
            }
            b = TIFFFaxDecoder.flipTable[this.data[bp] & 0xFF];
            if (bp == l) {
                next = 0;
            }
            else {
                next = TIFFFaxDecoder.flipTable[this.data[bp + 1] & 0xFF];
            }
        }
        final int bitsLeft = 8 - this.bitPointer;
        final int bitsFromNextByte = bitsToGet - bitsLeft;
        final int shift = bitsLeft - bitsToGet;
        int i1;
        if (shift >= 0) {
            i1 = (b & TIFFFaxDecoder.table1[bitsLeft]) >>> shift;
            this.bitPointer += bitsToGet;
            if (this.bitPointer == 8) {
                this.bitPointer = 0;
                ++this.bytePointer;
            }
        }
        else {
            i1 = (b & TIFFFaxDecoder.table1[bitsLeft]) << -shift;
            final int i2 = (next & TIFFFaxDecoder.table2[bitsFromNextByte]) >>> 8 - bitsFromNextByte;
            i1 |= i2;
            ++this.bytePointer;
            this.bitPointer = bitsFromNextByte;
        }
        return i1;
    }
    
    private void updatePointer(final int bitsToMoveBack) {
        final int i = this.bitPointer - bitsToMoveBack;
        if (i < 0) {
            --this.bytePointer;
            this.bitPointer = 8 + i;
        }
        else {
            this.bitPointer = i;
        }
    }
    
    private boolean advancePointer() {
        if (this.bitPointer != 0) {
            ++this.bytePointer;
            this.bitPointer = 0;
        }
        return true;
    }
    
    static {
        TIFFFaxDecoder.table1 = new int[] { 0, 1, 3, 7, 15, 31, 63, 127, 255 };
        TIFFFaxDecoder.table2 = new int[] { 0, 128, 192, 224, 240, 248, 252, 254, 255 };
        TIFFFaxDecoder.flipTable = new byte[] { 0, -128, 64, -64, 32, -96, 96, -32, 16, -112, 80, -48, 48, -80, 112, -16, 8, -120, 72, -56, 40, -88, 104, -24, 24, -104, 88, -40, 56, -72, 120, -8, 4, -124, 68, -60, 36, -92, 100, -28, 20, -108, 84, -44, 52, -76, 116, -12, 12, -116, 76, -52, 44, -84, 108, -20, 28, -100, 92, -36, 60, -68, 124, -4, 2, -126, 66, -62, 34, -94, 98, -30, 18, -110, 82, -46, 50, -78, 114, -14, 10, -118, 74, -54, 42, -86, 106, -22, 26, -102, 90, -38, 58, -70, 122, -6, 6, -122, 70, -58, 38, -90, 102, -26, 22, -106, 86, -42, 54, -74, 118, -10, 14, -114, 78, -50, 46, -82, 110, -18, 30, -98, 94, -34, 62, -66, 126, -2, 1, -127, 65, -63, 33, -95, 97, -31, 17, -111, 81, -47, 49, -79, 113, -15, 9, -119, 73, -55, 41, -87, 105, -23, 25, -103, 89, -39, 57, -71, 121, -7, 5, -123, 69, -59, 37, -91, 101, -27, 21, -107, 85, -43, 53, -75, 117, -11, 13, -115, 77, -51, 45, -83, 109, -19, 29, -99, 93, -35, 61, -67, 125, -3, 3, -125, 67, -61, 35, -93, 99, -29, 19, -109, 83, -45, 51, -77, 115, -13, 11, -117, 75, -53, 43, -85, 107, -21, 27, -101, 91, -37, 59, -69, 123, -5, 7, -121, 71, -57, 39, -89, 103, -25, 23, -105, 87, -41, 55, -73, 119, -9, 15, -113, 79, -49, 47, -81, 111, -17, 31, -97, 95, -33, 63, -65, 127, -1 };
        TIFFFaxDecoder.white = new short[] { 6430, 6400, 6400, 6400, 3225, 3225, 3225, 3225, 944, 944, 944, 944, 976, 976, 976, 976, 1456, 1456, 1456, 1456, 1488, 1488, 1488, 1488, 718, 718, 718, 718, 718, 718, 718, 718, 750, 750, 750, 750, 750, 750, 750, 750, 1520, 1520, 1520, 1520, 1552, 1552, 1552, 1552, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 654, 654, 654, 654, 654, 654, 654, 654, 1072, 1072, 1072, 1072, 1104, 1104, 1104, 1104, 1136, 1136, 1136, 1136, 1168, 1168, 1168, 1168, 1200, 1200, 1200, 1200, 1232, 1232, 1232, 1232, 622, 622, 622, 622, 622, 622, 622, 622, 1008, 1008, 1008, 1008, 1040, 1040, 1040, 1040, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 1712, 1712, 1712, 1712, 1744, 1744, 1744, 1744, 846, 846, 846, 846, 846, 846, 846, 846, 1264, 1264, 1264, 1264, 1296, 1296, 1296, 1296, 1328, 1328, 1328, 1328, 1360, 1360, 1360, 1360, 1392, 1392, 1392, 1392, 1424, 1424, 1424, 1424, 686, 686, 686, 686, 686, 686, 686, 686, 910, 910, 910, 910, 910, 910, 910, 910, 1968, 1968, 1968, 1968, 2000, 2000, 2000, 2000, 2032, 2032, 2032, 2032, 16, 16, 16, 16, 10257, 10257, 10257, 10257, 12305, 12305, 12305, 12305, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 878, 878, 878, 878, 878, 878, 878, 878, 1904, 1904, 1904, 1904, 1936, 1936, 1936, 1936, -18413, -18413, -16365, -16365, -14317, -14317, -10221, -10221, 590, 590, 590, 590, 590, 590, 590, 590, 782, 782, 782, 782, 782, 782, 782, 782, 1584, 1584, 1584, 1584, 1616, 1616, 1616, 1616, 1648, 1648, 1648, 1648, 1680, 1680, 1680, 1680, 814, 814, 814, 814, 814, 814, 814, 814, 1776, 1776, 1776, 1776, 1808, 1808, 1808, 1808, 1840, 1840, 1840, 1840, 1872, 1872, 1872, 1872, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, 14353, 14353, 14353, 14353, 16401, 16401, 16401, 16401, 22547, 22547, 24595, 24595, 20497, 20497, 20497, 20497, 18449, 18449, 18449, 18449, 26643, 26643, 28691, 28691, 30739, 30739, -32749, -32749, -30701, -30701, -28653, -28653, -26605, -26605, -24557, -24557, -22509, -22509, -20461, -20461, 8207, 8207, 8207, 8207, 8207, 8207, 8207, 8207, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232 };
        TIFFFaxDecoder.additionalMakeup = new short[] { 28679, 28679, 31752, -32759, -31735, -30711, -29687, -28663, 29703, 29703, 30727, 30727, -27639, -26615, -25591, -24567 };
        TIFFFaxDecoder.initBlack = new short[] { 3226, 6412, 200, 168, 38, 38, 134, 134, 100, 100, 100, 100, 68, 68, 68, 68 };
        TIFFFaxDecoder.twoBitBlack = new short[] { 292, 260, 226, 226 };
        TIFFFaxDecoder.black = new short[] { 62, 62, 30, 30, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 588, 588, 588, 588, 588, 588, 588, 588, 1680, 1680, 20499, 22547, 24595, 26643, 1776, 1776, 1808, 1808, -24557, -22509, -20461, -18413, 1904, 1904, 1936, 1936, -16365, -14317, 782, 782, 782, 782, 814, 814, 814, 814, -12269, -10221, 10257, 10257, 12305, 12305, 14353, 14353, 16403, 18451, 1712, 1712, 1744, 1744, 28691, 30739, -32749, -30701, -28653, -26605, 2061, 2061, 2061, 2061, 2061, 2061, 2061, 2061, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 750, 750, 750, 750, 1616, 1616, 1648, 1648, 1424, 1424, 1456, 1456, 1488, 1488, 1520, 1520, 1840, 1840, 1872, 1872, 1968, 1968, 8209, 8209, 524, 524, 524, 524, 524, 524, 524, 524, 556, 556, 556, 556, 556, 556, 556, 556, 1552, 1552, 1584, 1584, 2000, 2000, 2032, 2032, 976, 976, 1008, 1008, 1040, 1040, 1072, 1072, 1296, 1296, 1328, 1328, 718, 718, 718, 718, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 4113, 4113, 6161, 6161, 848, 848, 880, 880, 912, 912, 944, 944, 622, 622, 622, 622, 654, 654, 654, 654, 1104, 1104, 1136, 1136, 1168, 1168, 1200, 1200, 1232, 1232, 1264, 1264, 686, 686, 686, 686, 1360, 1360, 1392, 1392, 12, 12, 12, 12, 12, 12, 12, 12, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390 };
        TIFFFaxDecoder.twoDCodes = new byte[] { 80, 88, 23, 71, 30, 30, 62, 62, 4, 4, 4, 4, 4, 4, 4, 4, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41 };
    }
}
