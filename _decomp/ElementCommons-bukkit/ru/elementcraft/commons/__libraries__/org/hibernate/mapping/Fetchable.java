// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;

public interface Fetchable
{
    FetchMode getFetchMode();
    
    void setFetchMode(final FetchMode p0);
    
    boolean isLazy();
    
    void setLazy(final boolean p0);
}
