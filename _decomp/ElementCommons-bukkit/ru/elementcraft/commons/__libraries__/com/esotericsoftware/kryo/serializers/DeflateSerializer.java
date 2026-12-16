// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import java.util.zip.InflaterInputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.InputChunked;
import java.util.zip.Inflater;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Deflater;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.OutputChunked;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;

public class DeflateSerializer extends Serializer
{
    private final Serializer serializer;
    private boolean noHeaders;
    private int compressionLevel;
    
    public DeflateSerializer(final Serializer serializer) {
        this.noHeaders = true;
        this.compressionLevel = 4;
        this.serializer = serializer;
    }
    
    @Override
    public void write(final Kryo kryo, final Output output, final Object object) {
        final OutputChunked outputChunked = new OutputChunked(output, 256);
        final Deflater deflater = new Deflater(this.compressionLevel, this.noHeaders);
        try {
            final DeflaterOutputStream deflaterStream = new DeflaterOutputStream(outputChunked, deflater);
            final Output deflaterOutput = new Output(deflaterStream, 256);
            this.serializer.write(kryo, deflaterOutput, object);
            deflaterOutput.flush();
            deflaterStream.finish();
        }
        catch (final IOException ex) {
            throw new KryoException(ex);
        }
        finally {
            deflater.end();
        }
        outputChunked.endChunk();
    }
    
    @Override
    public Object read(final Kryo kryo, final Input input, final Class type) {
        final Inflater inflater = new Inflater(this.noHeaders);
        try {
            final InflaterInputStream inflaterStream = new InflaterInputStream(new InputChunked(input, 256), inflater);
            return this.serializer.read(kryo, new Input(inflaterStream, 256), type);
        }
        finally {
            inflater.end();
        }
    }
    
    public void setNoHeaders(final boolean noHeaders) {
        this.noHeaders = noHeaders;
    }
    
    public void setCompressionLevel(final int compressionLevel) {
        this.compressionLevel = compressionLevel;
    }
    
    @Override
    public Object copy(final Kryo kryo, final Object original) {
        return this.serializer.copy(kryo, original);
    }
}
