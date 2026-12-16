// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import java.util.Arrays;
import java.io.IOException;
import java.io.FilterOutputStream;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.OutputStream;

public final class Predictor
{
    private Predictor() {
    }
    
    static void decodePredictorRow(final int predictor, final int colors, final int bitsPerComponent, final int columns, final byte[] actline, final byte[] lastline) {
        if (predictor == 1) {
            return;
        }
        final int bitsPerPixel = colors * bitsPerComponent;
        final int bytesPerPixel = (bitsPerPixel + 7) / 8;
        final int rowlength = actline.length;
        switch (predictor) {
            case 2: {
                if (bitsPerComponent == 8) {
                    for (int p = bytesPerPixel; p < rowlength; ++p) {
                        final int sub = actline[p] & 0xFF;
                        final int left = actline[p - bytesPerPixel] & 0xFF;
                        actline[p] = (byte)(sub + left);
                    }
                    break;
                }
                if (bitsPerComponent == 16) {
                    for (int p = bytesPerPixel; p < rowlength; p += 2) {
                        final int sub = ((actline[p] & 0xFF) << 8) + (actline[p + 1] & 0xFF);
                        final int left = ((actline[p - bytesPerPixel] & 0xFF) << 8) + (actline[p - bytesPerPixel + 1] & 0xFF);
                        actline[p] = (byte)(sub + left >> 8 & 0xFF);
                        actline[p + 1] = (byte)(sub + left & 0xFF);
                    }
                    break;
                }
                if (bitsPerComponent == 1 && colors == 1) {
                    for (int p = 0; p < rowlength; ++p) {
                        for (int bit = 7; bit >= 0; --bit) {
                            final int sub2 = actline[p] >> bit & 0x1;
                            if (p != 0 || bit != 7) {
                                int left2;
                                if (bit == 7) {
                                    left2 = (actline[p - 1] & 0x1);
                                }
                                else {
                                    left2 = (actline[p] >> bit + 1 & 0x1);
                                }
                                if ((sub2 + left2 & 0x1) == 0x0) {
                                    actline[p] &= (byte)~(1 << bit);
                                }
                                else {
                                    actline[p] |= (byte)(1 << bit);
                                }
                            }
                        }
                    }
                    break;
                }
                for (int elements = columns * colors, p2 = colors; p2 < elements; ++p2) {
                    final int bytePosSub = p2 * bitsPerComponent / 8;
                    final int bitPosSub = 8 - p2 * bitsPerComponent % 8 - bitsPerComponent;
                    final int bytePosLeft = (p2 - colors) * bitsPerComponent / 8;
                    final int bitPosLeft = 8 - (p2 - colors) * bitsPerComponent % 8 - bitsPerComponent;
                    final int sub3 = getBitSeq(actline[bytePosSub], bitPosSub, bitsPerComponent);
                    final int left3 = getBitSeq(actline[bytePosLeft], bitPosLeft, bitsPerComponent);
                    actline[bytePosSub] = (byte)calcSetBitSeq(actline[bytePosSub], bitPosSub, bitsPerComponent, sub3 + left3);
                }
                break;
            }
            case 11: {
                for (int p2 = bytesPerPixel; p2 < rowlength; ++p2) {
                    final int sub2 = actline[p2];
                    final int left2 = actline[p2 - bytesPerPixel];
                    actline[p2] = (byte)(sub2 + left2);
                }
                break;
            }
            case 12: {
                for (int p2 = 0; p2 < rowlength; ++p2) {
                    final int up = actline[p2] & 0xFF;
                    final int prior = lastline[p2] & 0xFF;
                    actline[p2] = (byte)(up + prior & 0xFF);
                }
                break;
            }
            case 13: {
                for (int p2 = 0; p2 < rowlength; ++p2) {
                    final int avg = actline[p2] & 0xFF;
                    final int left2 = (p2 - bytesPerPixel >= 0) ? (actline[p2 - bytesPerPixel] & 0xFF) : 0;
                    final int up2 = lastline[p2] & 0xFF;
                    actline[p2] = (byte)(avg + (left2 + up2) / 2 & 0xFF);
                }
                break;
            }
            case 14: {
                for (int p2 = 0; p2 < rowlength; ++p2) {
                    final int paeth = actline[p2] & 0xFF;
                    final int a = (p2 - bytesPerPixel >= 0) ? (actline[p2 - bytesPerPixel] & 0xFF) : 0;
                    final int b = lastline[p2] & 0xFF;
                    final int c = (p2 - bytesPerPixel >= 0) ? (lastline[p2 - bytesPerPixel] & 0xFF) : 0;
                    final int value = a + b - c;
                    final int absa = Math.abs(value - a);
                    final int absb = Math.abs(value - b);
                    final int absc = Math.abs(value - c);
                    if (absa <= absb && absa <= absc) {
                        actline[p2] = (byte)(paeth + a & 0xFF);
                    }
                    else if (absb <= absc) {
                        actline[p2] = (byte)(paeth + b & 0xFF);
                    }
                    else {
                        actline[p2] = (byte)(paeth + c & 0xFF);
                    }
                }
                break;
            }
        }
    }
    
    static int calculateRowLength(final int colors, final int bitsPerComponent, final int columns) {
        final int bitsPerPixel = colors * bitsPerComponent;
        return (columns * bitsPerPixel + 7) / 8;
    }
    
    static int getBitSeq(final int by, final int startBit, final int bitSize) {
        final int mask = (1 << bitSize) - 1;
        return by >>> startBit & mask;
    }
    
    static int calcSetBitSeq(final int by, final int startBit, final int bitSize, final int val) {
        int mask = (1 << bitSize) - 1;
        final int truncatedVal = val & mask;
        mask = ~(mask << startBit);
        return (by & mask) | truncatedVal << startBit;
    }
    
    static OutputStream wrapPredictor(final OutputStream out, final COSDictionary decodeParams) {
        final int predictor = decodeParams.getInt(COSName.PREDICTOR);
        if (predictor > 1) {
            final int colors = Math.min(decodeParams.getInt(COSName.COLORS, 1), 32);
            final int bitsPerPixel = decodeParams.getInt(COSName.BITS_PER_COMPONENT, 8);
            final int columns = decodeParams.getInt(COSName.COLUMNS, 1);
            return new PredictorOutputStream(out, predictor, colors, bitsPerPixel, columns);
        }
        return out;
    }
    
    private static final class PredictorOutputStream extends FilterOutputStream
    {
        private int predictor;
        private final int colors;
        private final int bitsPerComponent;
        private final int columns;
        private final int rowLength;
        private final boolean predictorPerRow;
        private byte[] currentRow;
        private byte[] lastRow;
        private int currentRowData;
        private boolean predictorRead;
        
        PredictorOutputStream(final OutputStream out, final int predictor, final int colors, final int bitsPerComponent, final int columns) {
            super(out);
            this.currentRowData = 0;
            this.predictorRead = false;
            this.predictor = predictor;
            this.colors = colors;
            this.bitsPerComponent = bitsPerComponent;
            this.columns = columns;
            this.rowLength = Predictor.calculateRowLength(colors, bitsPerComponent, columns);
            this.predictorPerRow = (predictor >= 10);
            this.currentRow = new byte[this.rowLength];
            this.lastRow = new byte[this.rowLength];
        }
        
        @Override
        public void write(final byte[] bytes) throws IOException {
            this.write(bytes, 0, bytes.length);
        }
        
        @Override
        public void write(final byte[] bytes, final int off, final int len) throws IOException {
            int currentOffset = off;
            final int maxOffset = currentOffset + len;
            while (currentOffset < maxOffset) {
                if (this.predictorPerRow && this.currentRowData == 0 && !this.predictorRead) {
                    this.predictor = bytes[currentOffset] + 10;
                    ++currentOffset;
                    this.predictorRead = true;
                }
                else {
                    final int toRead = Math.min(this.rowLength - this.currentRowData, maxOffset - currentOffset);
                    System.arraycopy(bytes, currentOffset, this.currentRow, this.currentRowData, toRead);
                    this.currentRowData += toRead;
                    currentOffset += toRead;
                    if (this.currentRowData != this.currentRow.length) {
                        continue;
                    }
                    this.decodeAndWriteRow();
                }
            }
        }
        
        private void decodeAndWriteRow() throws IOException {
            Predictor.decodePredictorRow(this.predictor, this.colors, this.bitsPerComponent, this.columns, this.currentRow, this.lastRow);
            this.out.write(this.currentRow);
            this.flipRows();
        }
        
        private void flipRows() {
            final byte[] temp = this.lastRow;
            this.lastRow = this.currentRow;
            this.currentRow = temp;
            this.currentRowData = 0;
            this.predictorRead = false;
        }
        
        @Override
        public void flush() throws IOException {
            if (this.currentRowData > 0) {
                Arrays.fill(this.currentRow, this.currentRowData, this.rowLength, (byte)0);
                this.decodeAndWriteRow();
            }
            super.flush();
        }
        
        @Override
        public void write(final int i) throws IOException {
            throw new UnsupportedOperationException("Not supported");
        }
    }
}
