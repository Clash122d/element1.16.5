// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.std;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.type.LogicalType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.util.TokenBuffer;

@JacksonStdImpl
public class TokenBufferDeserializer extends StdScalarDeserializer<TokenBuffer>
{
    private static final long serialVersionUID = 1L;
    
    public TokenBufferDeserializer() {
        super(TokenBuffer.class);
    }
    
    @Override
    public LogicalType logicalType() {
        return LogicalType.Untyped;
    }
    
    @Override
    public TokenBuffer deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        return ctxt.bufferForInputBuffering(p).deserialize(p, ctxt);
    }
}
