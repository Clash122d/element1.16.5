// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.annotationfactory;

import java.util.HashMap;
import java.util.Map;
import java.lang.annotation.Annotation;

public final class AnnotationDescriptor
{
    private final Class<? extends Annotation> type;
    private Map<String, Object> elements;
    
    public AnnotationDescriptor(final Class<? extends Annotation> annotationType) {
        this.type = annotationType;
    }
    
    public void setValue(final String elementName, final Object value) {
        if (this.elements == null) {
            this.elements = new HashMap<String, Object>(4);
        }
        this.elements.put(elementName, value);
    }
    
    public Object valueOf(final String elementName) {
        return (this.elements == null) ? null : this.elements.get(elementName);
    }
    
    public boolean containsElement(final String elementName) {
        return this.elements != null && this.elements.containsKey(elementName);
    }
    
    public int numberOfElements() {
        return (this.elements == null) ? 0 : this.elements.size();
    }
    
    public Class<? extends Annotation> type() {
        return this.type;
    }
}
