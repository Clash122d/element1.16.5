// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser;

import java.time.Month;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanDescription;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;

public class JavaTimeDeserializerModifier extends BeanDeserializerModifier
{
    private static final long serialVersionUID = 1L;
    private final boolean _oneBaseMonths;
    
    public JavaTimeDeserializerModifier(final boolean oneBaseMonths) {
        this._oneBaseMonths = oneBaseMonths;
    }
    
    @Override
    public JsonDeserializer<?> modifyEnumDeserializer(final DeserializationConfig config, final JavaType type, final BeanDescription beanDesc, final JsonDeserializer<?> defaultDeserializer) {
        if (this._oneBaseMonths && type.hasRawClass(Month.class)) {
            return new OneBasedMonthDeserializer(defaultDeserializer);
        }
        return defaultDeserializer;
    }
}
