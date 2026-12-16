// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

public interface PluralAttributeKeySource extends ForeignKeyContributingSource, RelationalValueSourceContainer
{
    String getReferencedPropertyName();
    
    boolean isCascadeDeleteEnabled();
}
