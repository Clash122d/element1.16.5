// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.common.cwcode.config;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.InjectableValues;

public class DiInjectableValues extends InjectableValues
{
    DiApplication diApplication;
    
    public DiInjectableValues(final DiApplication diApplication) {
        this.diApplication = diApplication;
    }
    
    public Object findInjectableValue(final Object o, final DeserializationContext deserializationContext, final BeanProperty beanProperty, final Object o1) {
        return this.diApplication.get((Class<Object>)beanProperty.getType().getRawClass()).orElseThrow(() -> new RuntimeException("Unable to find InjectableValue for " + beanProperty.getName() + " in " + o1.getClass().getName()));
    }
}
