// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

@Deprecated(forRemoval = true)
public abstract class AbstractAttribute implements Attribute
{
    private final String attributeName;
    private final Type attributeType;
    
    protected AbstractAttribute(final String attributeName, final Type attributeType) {
        this.attributeName = attributeName;
        this.attributeType = attributeType;
    }
    
    @Override
    public String getName() {
        return this.attributeName;
    }
    
    @Override
    public Type getType() {
        return this.attributeType;
    }
}
