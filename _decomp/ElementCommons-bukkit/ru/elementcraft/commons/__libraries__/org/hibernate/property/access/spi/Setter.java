// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import java.lang.reflect.Method;
import java.io.Serializable;

public interface Setter extends Serializable
{
    void set(final Object p0, final Object p1);
    
    String getMethodName();
    
    Method getMethod();
}
