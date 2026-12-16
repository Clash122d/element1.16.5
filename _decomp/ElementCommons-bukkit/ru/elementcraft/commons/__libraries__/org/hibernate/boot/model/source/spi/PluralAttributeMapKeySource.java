// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

public interface PluralAttributeMapKeySource extends PluralAttributeIndexSource
{
    Nature getMapKeyNature();
    
    @Deprecated(since = "6.4")
    boolean isReferencedEntityAttribute();
    
    public enum Nature
    {
        BASIC, 
        EMBEDDED, 
        MANY_TO_MANY, 
        ANY;
    }
}
