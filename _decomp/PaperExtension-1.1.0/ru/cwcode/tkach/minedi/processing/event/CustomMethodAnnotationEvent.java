// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.processing.event;

import ru.cwcode.tkach.minedi.utils.Utils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

public class CustomMethodAnnotationEvent extends BeanEvent
{
    final Method method;
    final Annotation annotation;
    
    public CustomMethodAnnotationEvent(final Object bean, final Method method, final Annotation annotation) {
        super(bean);
        this.method = method;
        this.annotation = annotation;
    }
    
    @Override
    public String toString() {
        return "CustomMethodAnnotationEvent{method=" + this.method.toGenericString() + ", annotation=" + this.annotation.toString() + ", bean=" + Utils.getClassNameWithHash(this.getBean());
    }
    
    public Method getMethod() {
        return this.method;
    }
    
    public Annotation getAnnotation() {
        return this.annotation;
    }
}
