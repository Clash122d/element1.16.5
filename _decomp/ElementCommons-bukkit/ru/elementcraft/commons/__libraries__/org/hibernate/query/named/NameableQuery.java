// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.named;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface NameableQuery
{
    NamedQueryMemento toMemento(final String p0);
}
