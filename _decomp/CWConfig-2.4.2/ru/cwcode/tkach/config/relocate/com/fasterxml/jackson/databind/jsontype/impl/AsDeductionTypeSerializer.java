// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsontype.impl;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.type.WritableTypeId;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsontype.TypeIdResolver;

public class AsDeductionTypeSerializer extends TypeSerializerBase
{
    private static final AsDeductionTypeSerializer INSTANCE;
    
    protected AsDeductionTypeSerializer() {
        super(null, null);
    }
    
    public static AsDeductionTypeSerializer instance() {
        return AsDeductionTypeSerializer.INSTANCE;
    }
    
    @Override
    public AsDeductionTypeSerializer forProperty(final BeanProperty prop) {
        return this;
    }
    
    @Override
    public JsonTypeInfo.As getTypeInclusion() {
        return JsonTypeInfo.As.EXISTING_PROPERTY;
    }
    
    @Override
    public WritableTypeId writeTypePrefix(final JsonGenerator g, final WritableTypeId idMetadata) throws IOException {
        if (!idMetadata.valueShape.isStructStart()) {
            return null;
        }
        if (g.canWriteTypeId()) {
            idMetadata.wrapperWritten = false;
            if (idMetadata.valueShape == JsonToken.START_OBJECT) {
                g.writeStartObject(idMetadata.forValue);
            }
            else if (idMetadata.valueShape == JsonToken.START_ARRAY) {
                g.writeStartArray(idMetadata.forValue);
            }
            return idMetadata;
        }
        return g.writeTypePrefix(idMetadata);
    }
    
    @Override
    public WritableTypeId writeTypeSuffix(final JsonGenerator g, final WritableTypeId idMetadata) throws IOException {
        return (idMetadata == null) ? null : g.writeTypeSuffix(idMetadata);
    }
    
    static {
        INSTANCE = new AsDeductionTypeSerializer();
    }
}
