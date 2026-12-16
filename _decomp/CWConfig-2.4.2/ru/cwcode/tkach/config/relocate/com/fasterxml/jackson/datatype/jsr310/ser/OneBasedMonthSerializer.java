// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser;

import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializationFeature;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import java.time.Month;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;

public class OneBasedMonthSerializer extends JsonSerializer<Month>
{
    private final JsonSerializer<Object> _defaultSerializer;
    
    public OneBasedMonthSerializer(final JsonSerializer<?> defaultSerializer) {
        this._defaultSerializer = (JsonSerializer<Object>)defaultSerializer;
    }
    
    @Override
    public void serialize(final Month value, final JsonGenerator gen, final SerializerProvider ctxt) throws IOException {
        if (ctxt.isEnabled(SerializationFeature.WRITE_ENUMS_USING_INDEX)) {
            gen.writeNumber(value.ordinal() + 1);
            return;
        }
        this._defaultSerializer.serialize(value, gen, ctxt);
    }
}
