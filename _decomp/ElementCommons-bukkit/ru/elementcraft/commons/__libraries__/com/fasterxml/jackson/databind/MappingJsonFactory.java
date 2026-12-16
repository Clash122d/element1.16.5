// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.format.MatchStrength;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.format.InputAccessor;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.ObjectCodec;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonFactory;

public class MappingJsonFactory extends JsonFactory
{
    private static final long serialVersionUID = -1L;
    
    public MappingJsonFactory() {
        this((ObjectMapper)null);
    }
    
    public MappingJsonFactory(final ObjectMapper mapper) {
        super(mapper);
        if (mapper == null) {
            this.setCodec(new ObjectMapper(this));
        }
    }
    
    public MappingJsonFactory(final JsonFactory src, final ObjectMapper mapper) {
        super(src, mapper);
        if (mapper == null) {
            this.setCodec(new ObjectMapper(this));
        }
    }
    
    @Override
    public final ObjectMapper getCodec() {
        return (ObjectMapper)this._objectCodec;
    }
    
    @Override
    public JsonFactory copy() {
        this._checkInvalidCopy(MappingJsonFactory.class);
        return new MappingJsonFactory(this, null);
    }
    
    @Override
    public String getFormatName() {
        return "JSON";
    }
    
    @Override
    public MatchStrength hasFormat(final InputAccessor acc) throws IOException {
        if (this.getClass() == MappingJsonFactory.class) {
            return this.hasJSONFormat(acc);
        }
        return null;
    }
}
