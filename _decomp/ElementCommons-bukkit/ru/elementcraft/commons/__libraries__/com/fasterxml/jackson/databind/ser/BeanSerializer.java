// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonSerializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.NameTransformer;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;

public class BeanSerializer extends BeanSerializerBase
{
    private static final long serialVersionUID = 29L;
    
    public BeanSerializer(final JavaType type, final BeanSerializerBuilder builder, final BeanPropertyWriter[] properties, final BeanPropertyWriter[] filteredProperties) {
        super(type, builder, properties, filteredProperties);
    }
    
    protected BeanSerializer(final BeanSerializerBase src) {
        super(src);
    }
    
    protected BeanSerializer(final BeanSerializerBase src, final ObjectIdWriter objectIdWriter) {
        super(src, objectIdWriter);
    }
    
    protected BeanSerializer(final BeanSerializerBase src, final ObjectIdWriter objectIdWriter, final Object filterId) {
        super(src, objectIdWriter, filterId);
    }
    
    protected BeanSerializer(final BeanSerializerBase src, final Set<String> toIgnore, final Set<String> toInclude) {
        super(src, toIgnore, toInclude);
    }
    
    protected BeanSerializer(final BeanSerializerBase src, final BeanPropertyWriter[] properties, final BeanPropertyWriter[] filteredProperties) {
        super(src, properties, filteredProperties);
    }
    
    @Deprecated
    public static BeanSerializer createDummy(final JavaType forType) {
        return new BeanSerializer(forType, null, BeanSerializer.NO_PROPS, null);
    }
    
    public static BeanSerializer createDummy(final JavaType forType, final BeanSerializerBuilder builder) {
        return new BeanSerializer(forType, builder, BeanSerializer.NO_PROPS, null);
    }
    
    @Override
    public JsonSerializer<Object> unwrappingSerializer(final NameTransformer unwrapper) {
        return new UnwrappingBeanSerializer(this, unwrapper);
    }
    
    @Override
    public BeanSerializerBase withObjectIdWriter(final ObjectIdWriter objectIdWriter) {
        return new BeanSerializer(this, objectIdWriter, this._propertyFilterId);
    }
    
    @Override
    public BeanSerializerBase withFilterId(final Object filterId) {
        return new BeanSerializer(this, this._objectIdWriter, filterId);
    }
    
    @Override
    protected BeanSerializerBase withByNameInclusion(final Set<String> toIgnore, final Set<String> toInclude) {
        return new BeanSerializer(this, toIgnore, toInclude);
    }
    
    @Override
    protected BeanSerializerBase withProperties(final BeanPropertyWriter[] properties, final BeanPropertyWriter[] filteredProperties) {
        return new BeanSerializer(this, properties, filteredProperties);
    }
    
    @Override
    public JsonSerializer<?> withIgnoredProperties(final Set<String> toIgnore) {
        return new BeanSerializer(this, toIgnore, null);
    }
    
    @Override
    protected BeanSerializerBase asArraySerializer() {
        if (this._objectIdWriter == null && this._anyGetterWriter == null && this._propertyFilterId == null) {
            return new BeanAsArraySerializer(this);
        }
        return this;
    }
    
    @Override
    public void serialize(final Object bean, final JsonGenerator gen, final SerializerProvider provider) throws IOException {
        if (this._objectIdWriter != null) {
            gen.assignCurrentValue(bean);
            this._serializeWithObjectId(bean, gen, provider, true);
            return;
        }
        gen.writeStartObject(bean);
        if (this._propertyFilterId != null) {
            this.serializeFieldsFiltered(bean, gen, provider);
        }
        else {
            this.serializeFields(bean, gen, provider);
        }
        gen.writeEndObject();
    }
    
    @Override
    public String toString() {
        return "BeanSerializer for " + this.handledType().getName();
    }
}
