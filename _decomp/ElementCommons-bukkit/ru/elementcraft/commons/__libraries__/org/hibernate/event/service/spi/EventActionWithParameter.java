// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
@FunctionalInterface
public interface EventActionWithParameter<T, U, X>
{
    void applyEventToListener(final T p0, final U p1, final X p2);
}
