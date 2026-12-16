// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;

public interface DynamicFetchBuilder extends FetchBuilder, NativeQuery.ReturnProperty
{
    DynamicFetchBuilder cacheKeyInstance();
    
    List<String> getColumnAliases();
}
