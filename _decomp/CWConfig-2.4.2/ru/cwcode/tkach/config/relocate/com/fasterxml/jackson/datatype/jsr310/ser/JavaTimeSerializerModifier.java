// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser;

import java.time.Month;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanDescription;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializationConfig;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ser.BeanSerializerModifier;

public class JavaTimeSerializerModifier extends BeanSerializerModifier
{
    private static final long serialVersionUID = 1L;
    private final boolean _oneBaseMonths;
    
    public JavaTimeSerializerModifier(final boolean oneBaseMonths) {
        this._oneBaseMonths = oneBaseMonths;
    }
    
    @Override
    public JsonSerializer<?> modifyEnumSerializer(final SerializationConfig config, final JavaType valueType, final BeanDescription beanDesc, final JsonSerializer<?> serializer) {
        if (this._oneBaseMonths && valueType.hasRawClass(Month.class)) {
            return new OneBasedMonthSerializer(serializer);
        }
        return serializer;
    }
}
