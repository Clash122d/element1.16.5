// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.named;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultSetMappingResolutionContext;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface NamedResultSetMappingMemento
{
    String getName();
    
    void resolve(final ResultSetMapping p0, final Consumer<String> p1, final ResultSetMappingResolutionContext p2);
}
