// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import org.bukkit.Location;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;

public class LocationSerializer extends JsonSerializer<Location>
{
    public final boolean asField;
    
    public LocationSerializer(final boolean asField) {
        this.asField = asField;
    }
    
    @Override
    public void serialize(final Location value, final JsonGenerator gen, final SerializerProvider serializers) throws IOException {
        final String builder = value.getWorld().getName() + ", " + value.getX() + " " + value.getY() + " " + value.getZ() + " " + value.getPitch() + " " + value.getYaw();
        if (this.asField) {
            gen.writeFieldName(builder);
        }
        else {
            gen.writeString(builder);
        }
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        visitor.expectStringFormat(typeHint);
    }
}
