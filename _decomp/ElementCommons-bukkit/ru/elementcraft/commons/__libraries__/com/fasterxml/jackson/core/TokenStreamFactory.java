// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core;

import java.io.FileOutputStream;
import java.io.FileInputStream;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.DataOutputAsStream;
import java.io.Writer;
import java.io.OutputStream;
import java.io.DataOutput;
import java.net.URL;
import java.io.Reader;
import java.io.InputStream;
import java.io.File;
import java.io.DataInput;
import java.io.IOException;
import java.io.Serializable;

public abstract class TokenStreamFactory implements Versioned, Serializable
{
    private static final long serialVersionUID = 2L;
    
    public abstract boolean requiresPropertyOrdering();
    
    public abstract boolean canHandleBinaryNatively();
    
    public abstract boolean canParseAsync();
    
    public abstract Class<? extends FormatFeature> getFormatReadFeatureType();
    
    public abstract Class<? extends FormatFeature> getFormatWriteFeatureType();
    
    public abstract boolean canUseSchema(final FormatSchema p0);
    
    public abstract String getFormatName();
    
    public abstract boolean isEnabled(final JsonFactory.Feature p0);
    
    public abstract boolean isEnabled(final StreamReadFeature p0);
    
    public abstract boolean isEnabled(final StreamWriteFeature p0);
    
    public abstract boolean isEnabled(final JsonParser.Feature p0);
    
    public abstract boolean isEnabled(final JsonGenerator.Feature p0);
    
    public abstract int getFactoryFeatures();
    
    public abstract int getParserFeatures();
    
    public abstract int getGeneratorFeatures();
    
    public abstract int getFormatParserFeatures();
    
    public abstract int getFormatGeneratorFeatures();
    
    public abstract StreamReadConstraints streamReadConstraints();
    
    public abstract StreamWriteConstraints streamWriteConstraints();
    
    public abstract JsonParser createParser(final byte[] p0) throws IOException;
    
    public abstract JsonParser createParser(final byte[] p0, final int p1, final int p2) throws IOException;
    
    public abstract JsonParser createParser(final char[] p0) throws IOException;
    
    public abstract JsonParser createParser(final char[] p0, final int p1, final int p2) throws IOException;
    
    public abstract JsonParser createParser(final DataInput p0) throws IOException;
    
    public abstract JsonParser createParser(final File p0) throws IOException;
    
    public abstract JsonParser createParser(final InputStream p0) throws IOException;
    
    public abstract JsonParser createParser(final Reader p0) throws IOException;
    
    public abstract JsonParser createParser(final String p0) throws IOException;
    
    public abstract JsonParser createParser(final URL p0) throws IOException;
    
    public abstract JsonParser createNonBlockingByteArrayParser() throws IOException;
    
    public abstract JsonParser createNonBlockingByteBufferParser() throws IOException;
    
    public abstract JsonGenerator createGenerator(final DataOutput p0, final JsonEncoding p1) throws IOException;
    
    public abstract JsonGenerator createGenerator(final DataOutput p0) throws IOException;
    
    public abstract JsonGenerator createGenerator(final File p0, final JsonEncoding p1) throws IOException;
    
    public abstract JsonGenerator createGenerator(final OutputStream p0) throws IOException;
    
    public abstract JsonGenerator createGenerator(final OutputStream p0, final JsonEncoding p1) throws IOException;
    
    public abstract JsonGenerator createGenerator(final Writer p0) throws IOException;
    
    protected OutputStream _createDataOutputWrapper(final DataOutput out) {
        return new DataOutputAsStream(out);
    }
    
    protected InputStream _optimizedStreamFromURL(final URL url) throws IOException {
        if ("file".equals(url.getProtocol())) {
            final String host = url.getHost();
            if (host == null || host.length() == 0) {
                final String path = url.getPath();
                if (path.indexOf(37) < 0) {
                    return new FileInputStream(url.getPath());
                }
            }
        }
        return url.openStream();
    }
    
    protected InputStream _fileInputStream(final File f) throws IOException {
        return new FileInputStream(f);
    }
    
    protected OutputStream _fileOutputStream(final File f) throws IOException {
        return new FileOutputStream(f);
    }
    
    protected void _checkRangeBoundsForByteArray(final byte[] data, final int offset, final int len) throws IllegalArgumentException {
        if (data == null) {
            this._reportRangeError("Invalid `byte[]` argument: `null`");
        }
        final int dataLen = data.length;
        final int end = offset + len;
        final int anyNegs = offset | len | end | dataLen - end;
        if (anyNegs < 0) {
            this._reportRangeError(String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `byte[]` of length %d", offset, len, dataLen));
        }
    }
    
    protected void _checkRangeBoundsForCharArray(final char[] data, final int offset, final int len) throws IOException {
        if (data == null) {
            this._reportRangeError("Invalid `char[]` argument: `null`");
        }
        final int dataLen = data.length;
        final int end = offset + len;
        final int anyNegs = offset | len | end | dataLen - end;
        if (anyNegs < 0) {
            this._reportRangeError(String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `char[]` of length %d", offset, len, dataLen));
        }
    }
    
    protected <T> T _reportRangeError(final String msg) throws IllegalArgumentException {
        throw new IllegalArgumentException(msg);
    }
}
