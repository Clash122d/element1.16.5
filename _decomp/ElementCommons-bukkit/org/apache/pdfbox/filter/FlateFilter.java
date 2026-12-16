// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import java.util.zip.DataFormatException;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.OutputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

final class FlateFilter extends Filter
{
    private static final Log LOG;
    private static final int BUFFER_SIZE = 16384;
    
    @Override
    public DecodeResult decode(final InputStream encoded, final OutputStream decoded, final COSDictionary parameters, final int index) throws IOException {
        final COSDictionary decodeParams = this.getDecodeParams(parameters, index);
        try {
            this.decompress(encoded, Predictor.wrapPredictor(decoded, decodeParams));
        }
        catch (final DataFormatException e) {
            FlateFilter.LOG.error("FlateFilter: stop reading corrupt stream due to a DataFormatException");
            throw new IOException(e);
        }
        return new DecodeResult(parameters);
    }
    
    private void decompress(final InputStream in, final OutputStream out) throws IOException, DataFormatException {
        final byte[] buf = new byte[2048];
        in.read();
        in.read();
        int read = in.read(buf);
        if (read > 0) {
            final Inflater inflater = new Inflater(true);
            inflater.setInput(buf, 0, read);
            final byte[] res = new byte[1024];
            boolean dataWritten = false;
            try {
                while (true) {
                    int resRead = 0;
                    try {
                        resRead = inflater.inflate(res);
                    }
                    catch (final DataFormatException exception) {
                        if (dataWritten) {
                            FlateFilter.LOG.warn("FlateFilter: premature end of stream due to a DataFormatException");
                            break;
                        }
                        throw exception;
                    }
                    if (resRead != 0) {
                        out.write(res, 0, resRead);
                        dataWritten = true;
                    }
                    else {
                        if (inflater.finished() || inflater.needsDictionary()) {
                            break;
                        }
                        if (in.available() == 0) {
                            break;
                        }
                        read = in.read(buf);
                        inflater.setInput(buf, 0, read);
                    }
                }
            }
            finally {
                inflater.end();
            }
        }
        out.flush();
    }
    
    @Override
    protected void encode(final InputStream input, final OutputStream encoded, final COSDictionary parameters) throws IOException {
        final int compressionLevel = Filter.getCompressionLevel();
        final Deflater deflater = new Deflater(compressionLevel);
        final DeflaterOutputStream out = new DeflaterOutputStream(encoded, deflater);
        final int mayRead = input.available();
        if (mayRead > 0) {
            final byte[] buffer = new byte[Math.min(mayRead, 16384)];
            int amountRead;
            while ((amountRead = input.read(buffer, 0, Math.min(mayRead, 16384))) != -1) {
                out.write(buffer, 0, amountRead);
            }
        }
        out.close();
        encoded.flush();
        deflater.end();
    }
    
    static {
        LOG = LogFactory.getLog(FlateFilter.class);
    }
}
