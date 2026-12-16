// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.util.Hex;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.OutputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

final class ASCIIHexFilter extends Filter
{
    private static final Log LOG;
    private static final int[] REVERSE_HEX;
    
    @Override
    public DecodeResult decode(final InputStream encoded, final OutputStream decoded, final COSDictionary parameters, final int index) throws IOException {
        int firstByte;
        while ((firstByte = encoded.read()) != -1) {
            while (this.isWhitespace(firstByte)) {
                firstByte = encoded.read();
            }
            if (firstByte == -1) {
                break;
            }
            if (this.isEOD(firstByte)) {
                break;
            }
            if (ASCIIHexFilter.REVERSE_HEX[firstByte] == -1) {
                ASCIIHexFilter.LOG.error("Invalid hex, int: " + firstByte + " char: " + (char)firstByte);
            }
            int value = ASCIIHexFilter.REVERSE_HEX[firstByte] * 16;
            final int secondByte = encoded.read();
            if (secondByte == -1 || this.isEOD(secondByte)) {
                decoded.write(value);
                break;
            }
            if (secondByte >= 0) {
                if (ASCIIHexFilter.REVERSE_HEX[secondByte] == -1) {
                    ASCIIHexFilter.LOG.error("Invalid hex, int: " + secondByte + " char: " + (char)secondByte);
                }
                value += ASCIIHexFilter.REVERSE_HEX[secondByte];
            }
            decoded.write(value);
        }
        decoded.flush();
        return new DecodeResult(parameters);
    }
    
    private boolean isWhitespace(final int c) {
        return c == 0 || c == 9 || c == 10 || c == 12 || c == 13 || c == 32;
    }
    
    private boolean isEOD(final int c) {
        return c == 62;
    }
    
    public void encode(final InputStream input, final OutputStream encoded, final COSDictionary parameters) throws IOException {
        int byteRead;
        while ((byteRead = input.read()) != -1) {
            Hex.writeHexByte((byte)byteRead, encoded);
        }
        encoded.flush();
    }
    
    static {
        LOG = LogFactory.getLog(ASCIIHexFilter.class);
        REVERSE_HEX = new int[] { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 };
    }
}
