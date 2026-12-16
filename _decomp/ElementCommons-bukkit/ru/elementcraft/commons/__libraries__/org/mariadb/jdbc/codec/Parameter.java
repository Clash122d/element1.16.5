// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.codec;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableByte;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl.PacketWriter;
import java.lang.reflect.ParameterizedType;
import java.sql.SQLException;
import java.io.IOException;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class Parameter<T> implements ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameter
{
    public static final Parameter<?> NULL_PARAMETER;
    protected final Codec<T> codec;
    protected final T value;
    protected final Long length;
    
    public Parameter(final Codec<T> codec, final T value) {
        this.codec = codec;
        this.value = value;
        this.length = null;
    }
    
    public Parameter(final Codec<T> codec, final T value, final Long length) {
        this.codec = codec;
        this.value = value;
        this.length = length;
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context) throws IOException, SQLException {
        if (this.value == null) {
            encoder.writeAscii("null");
        }
        else {
            this.codec.encodeText(encoder, context, this.value, null, this.length);
        }
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context) throws IOException, SQLException {
        this.codec.encodeBinary(encoder, context, this.value, null, this.length);
    }
    
    @Override
    public void encodeLongData(final Writer encoder) throws IOException, SQLException {
        this.codec.encodeLongData(encoder, this.value, this.length);
    }
    
    @Override
    public byte[] encodeData() throws IOException, SQLException {
        return this.codec.encodeData(this.value, this.length);
    }
    
    @Override
    public boolean canEncodeLongData() {
        return this.codec.canEncodeLongData();
    }
    
    @Override
    public int getBinaryEncodeType() {
        return this.codec.getBinaryEncodeType();
    }
    
    @Override
    public boolean isNull() {
        return this.value == null;
    }
    
    @Override
    public String bestEffortStringValue(final Context context) {
        if (this.isNull()) {
            return "null";
        }
        if (this.codec.canEncodeLongData()) {
            final Type it = this.codec.getClass().getGenericInterfaces()[0];
            final ParameterizedType parameterizedType = (ParameterizedType)it;
            final Type typeParameter = parameterizedType.getActualTypeArguments()[0];
            return "<" + typeParameter + ">";
        }
        try {
            final PacketWriter writer = new PacketWriter(null, 0, 16777215, null, null);
            this.codec.encodeText(writer, context, this.value, null, this.length);
            return new String(writer.buf(), 4, writer.pos() - 4, StandardCharsets.UTF_8);
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    static {
        NULL_PARAMETER = new Parameter((Object)null) {
            @Override
            public int getBinaryEncodeType() {
                return DataType.VARCHAR.get();
            }
            
            @Override
            public boolean isNull() {
                return true;
            }
        };
    }
}
