// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import java.io.IOException;
import java.io.OutputStream;

final class CCITTFaxEncoderStream extends OutputStream
{
    private int currentBufferLength;
    private final byte[] inputBuffer;
    private final int inputBufferLength;
    private final int columns;
    private final int rows;
    private int[] changesCurrentRow;
    private int[] changesReferenceRow;
    private int currentRow;
    private int changesCurrentRowLength;
    private int changesReferenceRowLength;
    private byte outputBuffer;
    private byte outputBufferBitLength;
    private final int fillOrder;
    private final OutputStream stream;
    private static final Code[] WHITE_TERMINATING_CODES;
    private static final Code[] WHITE_NONTERMINATING_CODES;
    private static final Code[] BLACK_TERMINATING_CODES;
    private static final Code[] BLACK_NONTERMINATING_CODES;
    
    CCITTFaxEncoderStream(final OutputStream stream, final int columns, final int rows, final int fillOrder) {
        this.currentBufferLength = 0;
        this.currentRow = 0;
        this.changesCurrentRowLength = 0;
        this.changesReferenceRowLength = 0;
        this.outputBuffer = 0;
        this.outputBufferBitLength = 0;
        this.stream = stream;
        this.columns = columns;
        this.rows = rows;
        this.fillOrder = fillOrder;
        this.changesReferenceRow = new int[columns];
        this.changesCurrentRow = new int[columns];
        this.inputBufferLength = (columns + 7) / 8;
        this.inputBuffer = new byte[this.inputBufferLength];
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.inputBuffer[this.currentBufferLength] = (byte)b;
        ++this.currentBufferLength;
        if (this.currentBufferLength == this.inputBufferLength) {
            this.encodeRow();
            this.currentBufferLength = 0;
        }
    }
    
    @Override
    public void flush() throws IOException {
        this.stream.flush();
    }
    
    @Override
    public void close() throws IOException {
        this.stream.close();
    }
    
    private void encodeRow() throws IOException {
        ++this.currentRow;
        final int[] tmp = this.changesReferenceRow;
        this.changesReferenceRow = this.changesCurrentRow;
        this.changesCurrentRow = tmp;
        this.changesReferenceRowLength = this.changesCurrentRowLength;
        this.changesCurrentRowLength = 0;
        int index = 0;
        boolean white = true;
        while (index < this.columns) {
            final int byteIndex = index / 8;
            final int bit = index % 8;
            if ((this.inputBuffer[byteIndex] >> 7 - bit & 0x1) == 0x1 == white) {
                this.changesCurrentRow[this.changesCurrentRowLength] = index;
                ++this.changesCurrentRowLength;
                white = !white;
            }
            ++index;
        }
        this.encodeRowType6();
        if (this.currentRow == this.rows) {
            this.writeEOL();
            this.writeEOL();
            this.fill();
        }
    }
    
    private void encodeRowType6() throws IOException {
        this.encode2D();
    }
    
    private int[] getNextChanges(final int pos, final boolean white) {
        final int[] result = { this.columns, this.columns };
        int i = 0;
        while (i < this.changesCurrentRowLength) {
            if (pos < this.changesCurrentRow[i] || (pos == 0 && white)) {
                result[0] = this.changesCurrentRow[i];
                if (i + 1 < this.changesCurrentRowLength) {
                    result[1] = this.changesCurrentRow[i + 1];
                    break;
                }
                break;
            }
            else {
                ++i;
            }
        }
        return result;
    }
    
    private void writeRun(final int runLength, final boolean white) throws IOException {
        int nonterm = runLength / 64;
        final Code[] codes = white ? CCITTFaxEncoderStream.WHITE_NONTERMINATING_CODES : CCITTFaxEncoderStream.BLACK_NONTERMINATING_CODES;
        while (nonterm > 0) {
            if (nonterm >= codes.length) {
                this.write(codes[codes.length - 1].code, codes[codes.length - 1].length);
                nonterm -= codes.length;
            }
            else {
                this.write(codes[nonterm - 1].code, codes[nonterm - 1].length);
                nonterm = 0;
            }
        }
        final Code c = white ? CCITTFaxEncoderStream.WHITE_TERMINATING_CODES[runLength % 64] : CCITTFaxEncoderStream.BLACK_TERMINATING_CODES[runLength % 64];
        this.write(c.code, c.length);
    }
    
    private void encode2D() throws IOException {
        boolean white = true;
        int index = 0;
        while (index < this.columns) {
            final int[] nextChanges = this.getNextChanges(index, white);
            final int[] nextRefs = this.getNextRefChanges(index, white);
            final int difference = nextChanges[0] - nextRefs[0];
            if (nextChanges[0] > nextRefs[1]) {
                this.write(1, 4);
                index = nextRefs[1];
            }
            else if (difference > 3 || difference < -3) {
                this.write(1, 3);
                this.writeRun(nextChanges[0] - index, white);
                this.writeRun(nextChanges[1] - nextChanges[0], !white);
                index = nextChanges[1];
            }
            else {
                switch (difference) {
                    case 0: {
                        this.write(1, 1);
                        break;
                    }
                    case 1: {
                        this.write(3, 3);
                        break;
                    }
                    case 2: {
                        this.write(3, 6);
                        break;
                    }
                    case 3: {
                        this.write(3, 7);
                        break;
                    }
                    case -1: {
                        this.write(2, 3);
                        break;
                    }
                    case -2: {
                        this.write(2, 6);
                        break;
                    }
                    case -3: {
                        this.write(2, 7);
                        break;
                    }
                }
                white = !white;
                index = nextRefs[0] + difference;
            }
        }
    }
    
    private int[] getNextRefChanges(final int a0, final boolean white) {
        final int[] result = { this.columns, this.columns };
        int i = white ? 0 : 1;
        while (i < this.changesReferenceRowLength) {
            if (this.changesReferenceRow[i] > a0 || (a0 == 0 && i == 0)) {
                result[0] = this.changesReferenceRow[i];
                if (i + 1 < this.changesReferenceRowLength) {
                    result[1] = this.changesReferenceRow[i + 1];
                    break;
                }
                break;
            }
            else {
                i += 2;
            }
        }
        return result;
    }
    
    private void write(final int code, final int codeLength) throws IOException {
        for (int i = 0; i < codeLength; ++i) {
            final boolean codeBit = (code >> codeLength - i - 1 & 0x1) == 0x1;
            if (this.fillOrder == 1) {
                this.outputBuffer |= (byte)(codeBit ? (1 << 7 - this.outputBufferBitLength % 8) : 0);
            }
            else {
                this.outputBuffer |= (byte)(codeBit ? (1 << this.outputBufferBitLength % 8) : 0);
            }
            ++this.outputBufferBitLength;
            if (this.outputBufferBitLength == 8) {
                this.stream.write(this.outputBuffer);
                this.clearOutputBuffer();
            }
        }
    }
    
    private void writeEOL() throws IOException {
        this.write(1, 12);
    }
    
    private void fill() throws IOException {
        if (this.outputBufferBitLength != 0) {
            this.stream.write(this.outputBuffer);
        }
        this.clearOutputBuffer();
    }
    
    private void clearOutputBuffer() {
        this.outputBuffer = 0;
        this.outputBufferBitLength = 0;
    }
    
    static {
        WHITE_TERMINATING_CODES = new Code[64];
        WHITE_NONTERMINATING_CODES = new Code[40];
        for (int i = 0; i < CCITTFaxDecoderStream.WHITE_CODES.length; ++i) {
            final int bitLength = i + 4;
            for (int j = 0; j < CCITTFaxDecoderStream.WHITE_CODES[i].length; ++j) {
                final int value = CCITTFaxDecoderStream.WHITE_RUN_LENGTHS[i][j];
                final int code = CCITTFaxDecoderStream.WHITE_CODES[i][j];
                if (value < 64) {
                    CCITTFaxEncoderStream.WHITE_TERMINATING_CODES[value] = new Code(code, bitLength);
                }
                else {
                    CCITTFaxEncoderStream.WHITE_NONTERMINATING_CODES[value / 64 - 1] = new Code(code, bitLength);
                }
            }
        }
        BLACK_TERMINATING_CODES = new Code[64];
        BLACK_NONTERMINATING_CODES = new Code[40];
        for (int i = 0; i < CCITTFaxDecoderStream.BLACK_CODES.length; ++i) {
            final int bitLength = i + 2;
            for (int j = 0; j < CCITTFaxDecoderStream.BLACK_CODES[i].length; ++j) {
                final int value = CCITTFaxDecoderStream.BLACK_RUN_LENGTHS[i][j];
                final int code = CCITTFaxDecoderStream.BLACK_CODES[i][j];
                if (value < 64) {
                    CCITTFaxEncoderStream.BLACK_TERMINATING_CODES[value] = new Code(code, bitLength);
                }
                else {
                    CCITTFaxEncoderStream.BLACK_NONTERMINATING_CODES[value / 64 - 1] = new Code(code, bitLength);
                }
            }
        }
    }
    
    private static class Code
    {
        final int code;
        final int length;
        
        private Code(final int code, final int length) {
            this.code = code;
            this.length = length;
        }
    }
}
