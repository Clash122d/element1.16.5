// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.OutputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

final class RunLengthDecodeFilter extends Filter
{
    private static final Log LOG;
    private static final int RUN_LENGTH_EOD = 128;
    
    @Override
    public DecodeResult decode(final InputStream encoded, final OutputStream decoded, final COSDictionary parameters, final int index) throws IOException {
        final byte[] buffer = new byte[128];
        int dupAmount;
        while ((dupAmount = encoded.read()) != -1 && dupAmount != 128) {
            if (dupAmount <= 127) {
                int compressedRead;
                for (int amountToCopy = dupAmount + 1; amountToCopy > 0; amountToCopy -= compressedRead) {
                    compressedRead = encoded.read(buffer, 0, amountToCopy);
                    if (compressedRead == -1) {
                        break;
                    }
                    decoded.write(buffer, 0, compressedRead);
                }
            }
            else {
                final int dupByte = encoded.read();
                if (dupByte == -1) {
                    break;
                }
                for (int i = 0; i < 257 - dupAmount; ++i) {
                    decoded.write(dupByte);
                }
            }
        }
        return new DecodeResult(parameters);
    }
    
    @Override
    protected void encode(final InputStream input, final OutputStream encoded, final COSDictionary parameters) throws IOException {
        RunLengthDecodeFilter.LOG.warn("RunLengthDecodeFilter.encode is not implemented yet, skipping this stream.");
    }
    
    static {
        LOG = LogFactory.getLog(RunLengthDecodeFilter.class);
    }
}
