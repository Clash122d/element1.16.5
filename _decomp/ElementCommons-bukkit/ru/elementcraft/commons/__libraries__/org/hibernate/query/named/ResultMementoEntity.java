// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.named;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilderEntityValued;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultSetMappingResolutionContext;
import java.util.function.Consumer;

public interface ResultMementoEntity extends ResultMemento
{
    ResultBuilderEntityValued resolve(final Consumer<String> p0, final ResultSetMappingResolutionContext p1);
}
