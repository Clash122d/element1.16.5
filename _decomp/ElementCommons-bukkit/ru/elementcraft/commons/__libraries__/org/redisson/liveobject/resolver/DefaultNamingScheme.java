// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver;

import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBufUtil;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class DefaultNamingScheme extends AbstractNamingScheme implements NamingScheme
{
    public DefaultNamingScheme(final Codec codec) {
        super(codec);
    }
    
    @Override
    public String getNamePattern(final Class<?> entityClass) {
        return "redisson_live_object:{*}:" + entityClass.getName();
    }
    
    @Override
    public String getName(final Class<?> entityClass, final Object idValue) {
        try {
            final String encode = bytesToHex(this.codec.getMapKeyEncoder().encode(idValue));
            return "redisson_live_object:{" + encode + "}:" + entityClass.getName();
        }
        catch (final IOException ex) {
            throw new IllegalArgumentException("Unable create name for '" + entityClass + "' with id:" + idValue, ex);
        }
    }
    
    @Override
    public String getFieldReferenceName(final Class<?> entityClass, final Object idValue, final Class<?> fieldClass, final String fieldName) {
        try {
            final String encode = bytesToHex(this.codec.getMapKeyEncoder().encode(idValue));
            return "redisson_live_object_field:{" + encode + "}:" + entityClass.getName() + ":" + fieldName;
        }
        catch (final IOException ex) {
            throw new IllegalArgumentException("Unable create name for '" + entityClass + "' and field:'" + fieldName + "' with id:" + idValue, ex);
        }
    }
    
    @Override
    public Object resolveId(final String name) {
        final String decode = name.substring(name.indexOf("{") + 1, name.indexOf("}"));
        final ByteBuf b = Unpooled.wrappedBuffer(ByteBufUtil.decodeHexDump((CharSequence)decode));
        try {
            return this.codec.getMapKeyDecoder().decode(b, new State());
        }
        catch (final IOException ex) {
            throw new IllegalStateException("Unable to decode [" + decode + "] into object", ex);
        }
        finally {
            b.release();
        }
    }
    
    private static String bytesToHex(final ByteBuf bytes) {
        try {
            return ByteBufUtil.hexDump(bytes);
        }
        finally {
            bytes.release();
        }
    }
    
    @Override
    public String getIndexName(final Class<?> entityClass, final String fieldName) {
        return "redisson_live_object_index:{" + entityClass.getName() + "}:" + fieldName;
    }
}
