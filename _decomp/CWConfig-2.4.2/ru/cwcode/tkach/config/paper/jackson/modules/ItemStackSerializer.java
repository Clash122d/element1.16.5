// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import ru.cwcode.tkach.config.annotation.Fancy;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import java.io.IOException;
import ru.cwcode.cwutils.items.ItemStackUtils;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ser.ContextualSerializer;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;

public class ItemStackSerializer extends JsonSerializer<ItemStack> implements ContextualSerializer
{
    boolean fancy;
    
    @Override
    public void serialize(final ItemStack value, final JsonGenerator gen, final SerializerProvider serializers) throws IOException {
        if (this.fancy) {
            gen.writeString(ItemStackUtils.toSNBT(value));
        }
        else {
            gen.writeBinary(value.serializeAsBytes());
        }
    }
    
    @Override
    public JsonSerializer<?> createContextual(final SerializerProvider prov, final BeanProperty property) {
        final Fancy annotation;
        this.fancy = (property == null || (annotation = property.getAnnotation(Fancy.class)) == null || annotation.value());
        return this;
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        if (this.fancy) {
            visitor.expectStringFormat(typeHint);
        }
        else {
            visitor.expectAnyFormat(typeHint);
        }
    }
}
