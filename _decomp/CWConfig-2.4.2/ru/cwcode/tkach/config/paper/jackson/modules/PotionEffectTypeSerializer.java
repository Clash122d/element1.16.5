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
import org.bukkit.potion.PotionEffectType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;

public class PotionEffectTypeSerializer extends JsonSerializer<PotionEffectType>
{
    public final boolean asField;
    
    public PotionEffectTypeSerializer(final boolean asField) {
        this.asField = asField;
    }
    
    @Override
    public void serialize(final PotionEffectType value, final JsonGenerator gen, final SerializerProvider serializers) throws IOException {
        final String name = value.getName();
        if (this.asField) {
            gen.writeFieldName(name);
        }
        else {
            gen.writeString(name);
        }
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        visitor.expectStringFormat(typeHint);
    }
}
