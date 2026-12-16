// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;

public interface DynamicResultBuilder extends ResultBuilder, NativeQuery.ReturnableResultNode
{
    DynamicResultBuilder cacheKeyInstance();
}
