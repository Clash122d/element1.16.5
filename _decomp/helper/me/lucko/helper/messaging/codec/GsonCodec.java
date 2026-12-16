// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.codec;

import java.io.Reader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ByteArrayInputStream;
import java.io.Writer;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.io.ByteArrayOutputStream;
import me.lucko.helper.gson.GsonProvider;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;

public class GsonCodec<M> implements Codec<M>
{
    private final Gson gson;
    private final TypeToken<M> type;
    
    public GsonCodec(final Gson gson, final TypeToken<M> type) {
        this.gson = gson;
        this.type = type;
    }
    
    public GsonCodec(final TypeToken<M> type) {
        this(GsonProvider.standard(), type);
    }
    
    @Override
    public byte[] encode(final M message) {
        final ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
        try (final Writer writer = new OutputStreamWriter(byteOut, StandardCharsets.UTF_8)) {
            this.gson.toJson((Object)message, this.type.getType(), (Appendable)writer);
        }
        catch (final IOException e) {
            throw new EncodingException(e);
        }
        return byteOut.toByteArray();
    }
    
    @Override
    public M decode(final byte[] buf) {
        final ByteArrayInputStream byteIn = new ByteArrayInputStream(buf);
        try (final Reader reader = new InputStreamReader(byteIn, StandardCharsets.UTF_8)) {
            final Object fromJson = this.gson.fromJson(reader, this.type.getType());
            return (M)fromJson;
        }
        catch (final IOException e) {
            throw new EncodingException(e);
        }
    }
}
