// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;

public class StructAttributeValues implements ValueAccess
{
    private final Object[] attributeValues;
    private final int size;
    private Object discriminator;
    
    public StructAttributeValues(final int size, final Object[] rawJdbcValues) {
        this.size = size;
        if (rawJdbcValues == null || size != rawJdbcValues.length) {
            this.attributeValues = new Object[size];
        }
        else {
            this.attributeValues = rawJdbcValues;
        }
    }
    
    @Override
    public Object[] getValues() {
        return this.attributeValues;
    }
    
    public void setAttributeValue(final int index, final Object value) {
        if (index == this.size) {
            this.discriminator = value;
        }
        else {
            this.attributeValues[index] = value;
        }
    }
    
    public Object getDiscriminator() {
        return this.discriminator;
    }
}
