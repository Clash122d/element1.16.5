// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.spi;

public interface Wrapped
{
    boolean isUnwrappableAs(final Class<?> p0);
    
     <T> T unwrap(final Class<T> p0);
}
