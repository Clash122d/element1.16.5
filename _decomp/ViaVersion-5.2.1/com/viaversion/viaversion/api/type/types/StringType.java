// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types;

import com.viaversion.viaversion.api.type.OptionalType;
import java.nio.charset.StandardCharsets;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

public class StringType extends Type<String>
{
    private static final int MAX_CHAR_UTF_8_LENGTH;
    private final int maxLength;
    
    public StringType() {
        this(32767);
    }
    
    public StringType(final int maxLength) {
        super(String.class);
        this.maxLength = maxLength;
    }
    
    @Override
    public String read(final ByteBuf buffer) {
        final int len = Types.VAR_INT.readPrimitive(buffer);
        Preconditions.checkArgument(len <= this.maxLength * StringType.MAX_CHAR_UTF_8_LENGTH, "Cannot receive string longer than Short.MAX_VALUE * " + StringType.MAX_CHAR_UTF_8_LENGTH + " bytes (got %s bytes)", new Object[] { len });
        final String string = buffer.toString(buffer.readerIndex(), len, StandardCharsets.UTF_8);
        buffer.skipBytes(len);
        Preconditions.checkArgument(string.length() <= this.maxLength, "Cannot receive string longer than Short.MAX_VALUE characters (got %s bytes)", new Object[] { string.length() });
        return string;
    }
    
    @Override
    public void write(final ByteBuf buffer, final String object) {
        if (object.length() > this.maxLength) {
            throw new IllegalArgumentException("Cannot send string longer than Short.MAX_VALUE characters (got " + object.length() + " characters)");
        }
        final byte[] b = object.getBytes(StandardCharsets.UTF_8);
        Types.VAR_INT.writePrimitive(buffer, b.length);
        buffer.writeBytes(b);
    }
    
    static {
        MAX_CHAR_UTF_8_LENGTH = Character.toString('\uffff').getBytes(StandardCharsets.UTF_8).length;
    }
    
    public static final class OptionalStringType extends OptionalType<String>
    {
        public OptionalStringType() {
            super(Types.STRING);
        }
    }
}
