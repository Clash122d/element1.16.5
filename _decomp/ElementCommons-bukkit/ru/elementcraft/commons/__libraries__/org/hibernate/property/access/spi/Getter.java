// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import java.lang.reflect.Method;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Map;
import java.io.Serializable;

public interface Getter extends Serializable
{
    Object get(final Object p0);
    
    Object getForInsert(final Object p0, final Map p1, final SharedSessionContractImplementor p2);
    
    Class<?> getReturnTypeClass();
    
    Type getReturnType();
    
    Member getMember();
    
    String getMethodName();
    
    Method getMethod();
}
