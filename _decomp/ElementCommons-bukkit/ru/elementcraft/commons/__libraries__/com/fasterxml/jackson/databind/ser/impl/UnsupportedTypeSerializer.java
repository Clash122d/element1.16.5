// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.impl;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.std.StdSerializer;

public class UnsupportedTypeSerializer extends StdSerializer<Object>
{
    private static final long serialVersionUID = 1L;
    protected final JavaType _type;
    protected final String _message;
    
    public UnsupportedTypeSerializer(final JavaType t, final String msg) {
        super(Object.class);
        this._type = t;
        this._message = msg;
    }
    
    @Override
    public void serialize(final Object value, final JsonGenerator g, final SerializerProvider ctxt) throws IOException {
        ctxt.reportBadDefinition(this._type, this._message);
    }
}
