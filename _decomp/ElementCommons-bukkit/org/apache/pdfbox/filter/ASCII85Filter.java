// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import java.io.IOException;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.OutputStream;
import java.io.InputStream;

final class ASCII85Filter extends Filter
{
    @Override
    public DecodeResult decode(final InputStream encoded, final OutputStream decoded, final COSDictionary parameters, final int index) throws IOException {
        ASCII85InputStream is = null;
        try {
            is = new ASCII85InputStream(encoded);
            IOUtils.copy(is, decoded);
            decoded.flush();
        }
        finally {
            IOUtils.closeQuietly(is);
        }
        return new DecodeResult(parameters);
    }
    
    @Override
    protected void encode(final InputStream input, final OutputStream encoded, final COSDictionary parameters) throws IOException {
        final ASCII85OutputStream os = new ASCII85OutputStream(encoded);
        IOUtils.copy(input, os);
        os.close();
        encoded.flush();
    }
}
