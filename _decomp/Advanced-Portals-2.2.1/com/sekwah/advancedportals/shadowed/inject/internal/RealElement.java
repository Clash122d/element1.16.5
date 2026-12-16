// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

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
        final String name = Element.class.getName();
        final String setName = this.setName;
        final int uniqueId = this.uniqueId;
        final String value = String.valueOf(this.type);
        final String keyType = this.keyType;
        return new StringBuilder(49 + String.valueOf(name).length() + String.valueOf(setName).length() + String.valueOf(value).length() + String.valueOf(keyType).length()).append("@").append(name).append("(setName=").append(setName).append(",uniqueId=").append(uniqueId).append(", type=").append(value).append(", keyType=").append(keyType).append(")").toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof Element && ((Element)o).setName().equals(this.setName()) && ((Element)o).uniqueId() == this.uniqueId() && ((Element)o).type() == this.type() && ((Element)o).keyType().equals(this.keyType());
    }
    
    @Override
    public int hashCode() {
        return (127 * "setName".hashCode() ^ this.setName.hashCode()) + (127 * "uniqueId".hashCode() ^ this.uniqueId) + (127 * "type".hashCode() ^ this.type.hashCode()) + (127 * "keyType".hashCode() ^ this.keyType.hashCode());
    }
    
    static {
        nextUniqueId = new AtomicInteger(1);
    }
}
