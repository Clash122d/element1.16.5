// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.codec;

import com.google.common.io.ByteStreams;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.ByteArrayOutputStream;

public class GZipCodec<M> implements Codec<M>
{
    private final Codec<M> delegate;
    
    public GZipCodec(final Codec<M> delegate) {
        this.delegate = delegate;
    }
    
    @Override
    public byte[] encode(final M message) throws EncodingException {
        final byte[] in = this.delegate.encode(message);
        final ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
        try (final GZIPOutputStream gzipOut = new GZIPOutputStream(byteOut)) {
            gzipOut.write(in);
        }
        catch (final IOException e) {
            throw new EncodingException(e);
        }
        return byteOut.toByteArray();
    }
    
    @Override
    public M decode(final byte[] buf) throws EncodingException {
        byte[] uncompressed;
        try (final GZIPInputStream gzipIn = new GZIPInputStream(new ByteArrayInputStream(buf))) {
            uncompressed = ByteStreams.toByteArray((InputStream)gzipIn);
        }
        catch (final IOException e) {
            throw new EncodingException(e);
        }
        return this.delegate.decode(uncompressed);
    }
}
