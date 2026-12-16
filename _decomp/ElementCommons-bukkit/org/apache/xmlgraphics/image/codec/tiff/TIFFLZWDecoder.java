// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.tiff;

import org.apache.xmlgraphics.image.codec.util.PropertyUtil;

public class TIFFLZWDecoder
{
    byte[][] stringTable;
    byte[] data;
    byte[] uncompData;
    int tableIndex;
    int bitsToGet;
    int bytePointer;
    int dstIndex;
    int w;
    int predictor;
    int samplesPerPixel;
    int nextData;
    int nextBits;
    int[] andTable;
    
    public TIFFLZWDecoder(final int w, final int predictor, final int samplesPerPixel) {
        this.bitsToGet = 9;
        this.andTable = new int[] { 511, 1023, 2047, 4095 };
        this.w = w;
        this.predictor = predictor;
        this.samplesPerPixel = samplesPerPixel;
    }
    
    public byte[] decode(final byte[] data, final byte[] uncompData, final int h) {
        if (data[0] == 0 && data[1] == 1) {
            throw new UnsupportedOperationException(PropertyUtil.getString("TIFFLZWDecoder0"));
        }
        this.initializeStringTable();
        this.data = data;
        this.uncompData = uncompData;
        this.bytePointer = 0;
        this.dstIndex = 0;
        this.nextData = 0;
        this.nextBits = 0;
        int oldCode = 0;
        int code;
        while ((code = this.getNextCode()) != 257 && this.dstIndex != uncompData.length) {
            if (code == 256) {
                this.initializeStringTable();
                code = this.getNextCode();
                if (code == 257) {
                    break;
                }
                this.writeString(this.stringTable[code]);
                oldCode = code;
            }
            else if (code < this.tableIndex) {
                final byte[] string = this.stringTable[code];
                this.writeString(string);
                this.addStringToTable(this.stringTable[oldCode], string[0]);
                oldCode = code;
            }
            else {
                byte[] string = this.stringTable[oldCode];
                string = this.composeString(string, string[0]);
                this.writeString(string);
                this.addStringToTable(string);
                oldCode = code;
            }
        }
        if (this.predictor == 2) {
            for (int j = 0; j < h; ++j) {
                int count = this.samplesPerPixel * (j * this.w + 1);
                for (int i = this.samplesPerPixel; i < this.w * this.samplesPerPixel; ++i) {
                    final int n = count;
                    uncompData[n] += uncompData[count - this.samplesPerPixel];
                    ++count;
                }
            }
        }
        return uncompData;
    }
    
    public void initializeStringTable() {
        this.stringTable = new byte[4096][];
        for (int i = 0; i < 256; ++i) {
            (this.stringTable[i] = new byte[1])[0] = (byte)i;
        }
        this.tableIndex = 258;
        this.bitsToGet = 9;
    }
    
    public void writeString(final byte[] string) {
        for (final byte aString : string) {
            this.uncompData[this.dstIndex++] = aString;
        }
    }
    
    public void addStringToTable(final byte[] oldString, final byte newString) {
        final int length = oldString.length;
        final byte[] string = new byte[length + 1];
        System.arraycopy(oldString, 0, string, 0, length);
        string[length] = newString;
        this.stringTable[this.tableIndex++] = string;
        if (this.tableIndex == 511) {
            this.bitsToGet = 10;
        }
        else if (this.tableIndex == 1023) {
            this.bitsToGet = 11;
        }
        else if (this.tableIndex == 2047) {
            this.bitsToGet = 12;
        }
    }
    
    public void addStringToTable(final byte[] string) {
        this.stringTable[this.tableIndex++] = string;
        if (this.tableIndex == 511) {
            this.bitsToGet = 10;
        }
        else if (this.tableIndex == 1023) {
            this.bitsToGet = 11;
        }
        else if (this.tableIndex == 2047) {
            this.bitsToGet = 12;
        }
    }
    
    public byte[] composeString(final byte[] oldString, final byte newString) {
        final int length = oldString.length;
        final byte[] string = new byte[length + 1];
        System.arraycopy(oldString, 0, string, 0, length);
        string[length] = newString;
        return string;
    }
    
    public int getNextCode() {
        try {
            this.nextData = (this.nextData << 8 | (this.data[this.bytePointer++] & 0xFF));
            this.nextBits += 8;
            if (this.nextBits < this.bitsToGet) {
                this.nextData = (this.nextData << 8 | (this.data[this.bytePointer++] & 0xFF));
                this.nextBits += 8;
            }
            final int code = this.nextData >> this.nextBits - this.bitsToGet & this.andTable[this.bitsToGet - 9];
            this.nextBits -= this.bitsToGet;
            return code;
        }
        catch (final ArrayIndexOutOfBoundsException e) {
            return 257;
        }
    }
}
