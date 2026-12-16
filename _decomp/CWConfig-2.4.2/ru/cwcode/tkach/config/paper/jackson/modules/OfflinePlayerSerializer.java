// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import org.bukkit.OfflinePlayer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;

public class OfflinePlayerSerializer extends JsonSerializer<OfflinePlayer>
{
    public final boolean asField;
    
    public OfflinePlayerSerializer(final boolean asField) {
        this.asField = asField;
    }
    
    @Override
    public void serialize(final OfflinePlayer value, final JsonGenerator gen, final SerializerProvider serializers) throws IOException {
        final String string = value.getUniqueId().toString();
        if (this.asField) {
            gen.writeFieldName(string);
        }
        else {
            gen.writeString(string);
        }
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        visitor.expectStringFormat(typeHint).format(JsonValueFormat.UUID);
    }
}
