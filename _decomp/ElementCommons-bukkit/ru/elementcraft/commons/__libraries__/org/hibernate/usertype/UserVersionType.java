// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Comparator;

public interface UserVersionType<T> extends UserType<T>, Comparator<T>
{
    T seed(final SharedSessionContractImplementor p0);
    
    T next(final T p0, final SharedSessionContractImplementor p1);
}
