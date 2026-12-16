// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;

@Deprecated(forRemoval = true)
public interface NonIdentifierAttribute extends Attribute
{
    boolean isLazy();
    
    boolean isInsertable();
    
    boolean isUpdateable();
    
    boolean isNullable();
    
    @Deprecated
    boolean isDirtyCheckable(final boolean p0);
    
    boolean isDirtyCheckable();
    
    boolean isVersionable();
    
    CascadeStyle getCascadeStyle();
    
    FetchMode getFetchMode();
}
