// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import org.apache.pdfbox.io.IOUtils;
import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.OutputStream;
import java.io.InputStream;

final class CCITTFaxFilter extends Filter
{
    @Override
    public DecodeResult decode(final InputStream encoded, final OutputStream decoded, final COSDictionary parameters, final int index) throws IOException {
        final COSDictionary decodeParms = this.getDecodeParams(parameters, index);
        final int cols = decodeParms.getInt(COSName.COLUMNS, 1728);
        int rows = decodeParms.getInt(COSName.ROWS, 0);
        final int height = parameters.getInt(COSName.HEIGHT, COSName.H, 0);
        if (rows > 0 && height > 0) {
            rows = height;
        }
        else {
            rows = Math.max(rows, height);
        }
        final int k = decodeParms.getInt(COSName.K, 0);
        final boolean encodedByteAlign = decodeParms.getBoolean(COSName.ENCODED_BYTE_ALIGN, false);
        final int arraySize = (cols + 7) / 8 * rows;
        final byte[] decompressed = new byte[arraySize];
        long tiffOptions;
        int type;
        if (k == 0) {
            tiffOptions = (encodedByteAlign ? 8L : 0L);
            type = 2;
        }
        else if (k > 0) {
            tiffOptions = (encodedByteAlign ? 8L : 0L);
            tiffOptions |= 0x1L;
            type = 3;
        }
        else {
            tiffOptions = (encodedByteAlign ? 4L : 0L);
            type = 4;
        }
        final CCITTFaxDecoderStream s = new CCITTFaxDecoderStream(encoded, cols, type, 1, tiffOptions);
        this.readFromDecoderStream(s, decompressed);
        final boolean blackIsOne = decodeParms.getBoolean(COSName.BLACK_IS_1, false);
        if (!blackIsOne) {
            this.invertBitmap(decompressed);
        }
        decoded.write(decompressed);
        return new DecodeResult(parameters);
    }
    
    void readFromDecoderStream(final CCITTFaxDecoderStream decoderStream, final byte[] result) throws IOException {
        int pos = 0;
        int read;
        while ((read = decoderStream.read(result, pos, result.length - pos)) > -1) {
            pos += read;
            if (pos >= result.length) {
                break;
            }
        }
        decoderStream.close();
    }
    
    private void invertBitmap(final byte[] bufferData) {
        for (int i = 0, c = bufferData.length; i < c; ++i) {
            bufferData[i] = (byte)(~bufferData[i] & 0xFF);
        }
    }
    
    @Override
    protected void encode(final InputStream input, final OutputStream encoded, final COSDictionary parameters) throws IOException {
        final int cols = parameters.getInt(COSName.COLUMNS);
        final int rows = parameters.getInt(COSName.ROWS);
        final CCITTFaxEncoderStream ccittFaxEncoderStream = new CCITTFaxEncoderStream(encoded, cols, rows, 1);
        IOUtils.copy(input, ccittFaxEncoderStream);
        input.close();
    }
}
