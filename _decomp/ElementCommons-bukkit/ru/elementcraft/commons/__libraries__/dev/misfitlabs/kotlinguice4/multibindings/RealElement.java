// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Annotations;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import java.lang.annotation.Annotation;
import java.util.concurrent.atomic.AtomicInteger;

class RealElement implements Element
{
    private static final AtomicInteger nextUniqueId;
    private final int uniqueId;
    private final String setName;
    private final Type type;
    private final String keyType;
    
    RealElement(final String setName, final Type type, final String keyType) {
        this(setName, type, keyType, RealElement.nextUniqueId.incrementAndGet());
    }
    
    RealElement(final String setName, final Type type, final String keyType, final int uniqueId) {
        this.uniqueId = uniqueId;
        this.setName = setName;
        this.type = type;
        this.keyType = keyType;
    }
    
    @Override
    public String setName() {
        return this.setName;
    }
    
    @Override
    public int uniqueId() {
        return this.uniqueId;
    }
    
    @Override
    public Type type() {
        return this.type;
    }
    
    @Override
    public String keyType() {
        return this.keyType;
    }
    
    @Override
    public Class<? extends Annotation> annotationType() {
        return Element.class;
    }
    
    @Override
    public String toString() {
        return "@" + Element.class.getName() + "(setName=" + this.setName + ",uniqueId=" + this.uniqueId + ", type=" + this.type + ", keyType=" + this.keyType + ")";
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof Element && ((Element)o).setName().equals(this.setName()) && ((Element)o).uniqueId() == this.uniqueId() && ((Element)o).type() == this.type() && ((Element)o).keyType().equals(this.keyType());
    }
    
    @Override
    public int hashCode() {
        return (127 * "setName".hashCode() ^ this.setName.hashCode()) + (127 * "uniqueId".hashCode() ^ this.uniqueId) + (127 * "type".hashCode() ^ this.type.hashCode()) + (127 * "keyType".hashCode() ^ this.keyType.hashCode());
    }
    
    static String nameOf(final Key<?> key) {
        final Annotation annotation = key.getAnnotation();
        final Class<? extends Annotation> annotationType = key.getAnnotationType();
        if (annotation != null && !Annotations.isMarker(annotationType)) {
            return key.getAnnotation().toString();
        }
        if (key.getAnnotationType() != null) {
            return "@" + key.getAnnotationType().getName();
        }
        return "";
    }
    
    static {
        nextUniqueId = new AtomicInteger(1);
    }
}
