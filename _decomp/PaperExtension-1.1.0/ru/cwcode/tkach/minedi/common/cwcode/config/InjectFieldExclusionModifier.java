// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.common.cwcode.config;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JacksonInject;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import java.util.List;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanDescription;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializationConfig;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ser.BeanSerializerModifier;

public class InjectFieldExclusionModifier extends BeanSerializerModifier
{
    public List<BeanPropertyWriter> changeProperties(final SerializationConfig config, final BeanDescription beanDesc, final List<BeanPropertyWriter> beanProperties) {
        return beanProperties.stream().filter(writer -> writer.getAnnotation((Class)JacksonInject.class) == null).collect((Collector<? super Object, ?, List<BeanPropertyWriter>>)Collectors.toList());
    }
}
