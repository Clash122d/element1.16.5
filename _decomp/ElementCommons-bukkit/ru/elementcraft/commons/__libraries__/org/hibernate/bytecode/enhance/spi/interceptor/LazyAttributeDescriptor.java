// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

public class LazyAttributeDescriptor
{
    private final int attributeIndex;
    private final int lazyIndex;
    private final String name;
    private final Type type;
    private final String fetchGroupName;
    
    public static LazyAttributeDescriptor from(final Property property, final int attributeIndex, final int lazyIndex) {
        String fetchGroupName = property.getLazyGroup();
        if (fetchGroupName == null) {
            fetchGroupName = ((property.getType() instanceof CollectionType) ? property.getName() : "DEFAULT");
        }
        return new LazyAttributeDescriptor(attributeIndex, lazyIndex, property.getName(), property.getType(), fetchGroupName);
    }
    
    private LazyAttributeDescriptor(final int attributeIndex, final int lazyIndex, final String name, final Type type, final String fetchGroupName) {
        assert attributeIndex >= lazyIndex;
        this.attributeIndex = attributeIndex;
        this.lazyIndex = lazyIndex;
        this.name = name;
        this.type = type;
        this.fetchGroupName = fetchGroupName;
    }
    
    public int getAttributeIndex() {
        return this.attributeIndex;
    }
    
    public int getLazyIndex() {
        return this.lazyIndex;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Type getType() {
        return this.type;
    }
    
    public String getFetchGroupName() {
        return this.fetchGroupName;
    }
}
