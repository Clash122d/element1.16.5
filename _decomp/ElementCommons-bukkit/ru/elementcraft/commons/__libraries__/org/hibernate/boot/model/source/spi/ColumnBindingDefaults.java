// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

public interface ColumnBindingDefaults
{
    boolean areValuesIncludedInInsertByDefault();
    
    boolean areValuesIncludedInUpdateByDefault();
    
    boolean areValuesNullableByDefault();
}
