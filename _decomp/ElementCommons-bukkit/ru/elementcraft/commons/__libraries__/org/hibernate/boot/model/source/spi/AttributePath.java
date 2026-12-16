// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

public class AttributePath extends AbstractAttributeKey
{
    public static final char DELIMITER = '.';
    
    public AttributePath() {
    }
    
    @Override
    protected char getDelimiter() {
        return '.';
    }
    
    @Override
    public AttributePath append(final String property) {
        return new AttributePath(this, property);
    }
    
    @Override
    public AttributePath getParent() {
        return (AttributePath)super.getParent();
    }
    
    public AttributePath(final AttributePath parent, final String property) {
        super(parent, property);
    }
    
    public static AttributePath parse(final String path) {
        if (path == null) {
            return null;
        }
        AttributePath attributePath = new AttributePath();
        for (final String part : path.split("\\.")) {
            attributePath = attributePath.append(part);
        }
        return attributePath;
    }
}
