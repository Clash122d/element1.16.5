// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

public class AttributeRole extends AbstractAttributeKey
{
    public static final char DELIMITER = '.';
    
    public AttributeRole(final String base) {
        super(base);
    }
    
    @Override
    protected char getDelimiter() {
        return '.';
    }
    
    @Override
    public AttributeRole append(final String property) {
        return new AttributeRole(this, property);
    }
    
    @Override
    public AttributeRole getParent() {
        return (AttributeRole)super.getParent();
    }
    
    private AttributeRole(final AttributeRole parent, final String property) {
        super(parent, property);
    }
}
