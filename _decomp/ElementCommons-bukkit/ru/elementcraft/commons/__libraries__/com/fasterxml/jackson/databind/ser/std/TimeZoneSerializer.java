// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.std;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.type.WritableTypeId;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import java.util.TimeZone;

public class TimeZoneSerializer extends StdScalarSerializer<TimeZone>
{
    public TimeZoneSerializer() {
        super(TimeZone.class);
    }
    
    @Override
    public void serialize(final TimeZone value, final JsonGenerator g, final SerializerProvider provider) throws IOException {
        g.writeString(value.getID());
    }
    
    @Override
    public void serializeWithType(final TimeZone value, final JsonGenerator g, final SerializerProvider provider, final TypeSerializer typeSer) throws IOException {
        final WritableTypeId typeIdDef = typeSer.writeTypePrefix(g, typeSer.typeId(value, TimeZone.class, JsonToken.VALUE_STRING));
        this.serialize(value, g, provider);
        typeSer.writeTypeSuffix(g, typeIdDef);
    }
}
