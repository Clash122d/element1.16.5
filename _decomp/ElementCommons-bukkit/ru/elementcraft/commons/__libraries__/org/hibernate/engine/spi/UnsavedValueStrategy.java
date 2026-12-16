// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

public interface UnsavedValueStrategy
{
    Boolean isUnsaved(final Object p0);
    
    Object getDefaultValue(final Object p0);
}
