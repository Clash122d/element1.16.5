// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface BasicPluralType<C, E> extends BasicType<C>
{
    BasicType<E> getElementType();
}
